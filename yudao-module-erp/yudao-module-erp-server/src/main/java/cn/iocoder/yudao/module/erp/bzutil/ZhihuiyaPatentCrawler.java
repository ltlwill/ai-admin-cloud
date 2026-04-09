package cn.iocoder.yudao.module.erp.bzutil;

import com.google.gson.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.jsoup.Connection;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.DriverManager;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class ZhihuiyaPatentCrawler {
    private static final String BASE_URL = "https://account.zhihuiya.com";
    private static final String USERNAME = "ip@xinghanlaser.com";
    private static final String PASSWORD = "Xhjg2023&";
    private static final String KEYWORD = "激光半导体";


    public static void patentSpider() {
        ZhihuiyaPatentCrawler crawler = new ZhihuiyaPatentCrawler();
        crawler.run();
    }
    // 配置参数
    private static final String SEARCH_KEYWORD = "激光";
    private static final String DATABASE_NAME = "patents.db";
    private static final int MAX_PAGES = 5;
    private static final String LOG_DIR = "logs";

    private CloseableHttpClient httpClient;
    private boolean isLoggedIn = false;
    private Gson gson = new Gson();


    public ZhihuiyaPatentCrawler() {
        // 初始化HTTP客户端
        this.httpClient = HttpClients.createDefault();
        // 确保日志目录存在
        File logDir = new File(LOG_DIR);
        if (!logDir.exists()) {
            logDir.mkdirs();
        }
    }

    public void run() {
        LocalDateTime startTime = LocalDateTime.now();
        String status = "失败";
        int patentCount = 0;
        String errorMessage = null;

        log.info("===== 开始执行专利爬虫任务 =====");

        try {
            // 初始化数据库

            // 登录
            if (!login()) {
                throw new Exception("登录失败");
            }

            // 搜索专利
            List<Patent> patents = searchPatents(SEARCH_KEYWORD);

            // 保存到数据库
           // patentCount = saveToDatabase(patents);

            status = "成功";
        } catch (Exception e) {
            errorMessage = e.getMessage();
            log.info("任务执行出错: " + errorMessage);
            e.printStackTrace();
        } finally {
            // 记录执行结果
            LocalDateTime endTime = LocalDateTime.now();

            // 关闭HTTP客户端
            try {
                httpClient.close();
            } catch (IOException e) {
                log.info("关闭HTTP客户端出错: " + e.getMessage());
            }

            log.info("===== 任务执行结束，状态: " + status + " =====");
            log.info("执行时间: " + java.time.Duration.between(startTime, endTime).toString());
        }
    }

    // 登录方法
    private boolean login() {
        try {
            log.info("开始登录智慧芽");

            // 获取登录页面，可能需要获取csrf token
            HttpGet getLoginPage = new HttpGet("https://account.zhihuiya.com/login");
            CloseableHttpResponse response = httpClient.execute(getLoginPage);
            EntityUtils.consume(response.getEntity());
            response.close();

            // 准备登录数据
            HttpPost loginPost = new HttpPost("https://account.zhihuiya.com/api/login");
            loginPost.setHeader("Content-Type", "application/json;charset=UTF-8");
            loginPost.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");
            loginPost.setHeader("Referer", "https://account.zhihuiya.com/login");

            // 构建登录JSON数据
            Map<String, Object> loginData = new HashMap<>();
            loginData.put("username", USERNAME);
            loginData.put("password", PASSWORD);
            loginData.put("remember", true);

            String json = gson.toJson(loginData);
            loginPost.setEntity(new StringEntity(json, "UTF-8"));

            // 执行登录请求
            response = httpClient.execute(loginPost);
            String result = EntityUtils.toString(response.getEntity(), "UTF-8");
            response.close();

            // 解析登录结果
            JsonObject jsonResult = JsonParser.parseString(result).getAsJsonObject();
            if (jsonResult.has("success") && jsonResult.get("success").getAsBoolean()) {
                log.info("登录成功");
                isLoggedIn = true;
                return true;
            } else {
                String message = jsonResult.has("message") ? jsonResult.get("message").getAsString() : "未知错误";
                log.info("登录失败: " + message);
                return false;
            }
        } catch (Exception e) {
            log.info("登录过程出错: " + e.getMessage());
            return false;
        }
    }

    // 搜索专利
    private List<Patent> searchPatents(String keyword) {
        if (!isLoggedIn) {
            log.info("尚未登录，无法搜索专利");
            return new ArrayList<>();
        }

        List<Patent> patents = new ArrayList<>();

        try {
            log.info("开始搜索 " + keyword + " 相关专利");

            for (int page = 1; page <= MAX_PAGES; page++) {
                log.info("正在获取第 " + page + " 页专利");

                // 构建搜索URL
                String searchUrl = BASE_URL + "/api/patent/search?keyword=" +
                        java.net.URLEncoder.encode(keyword, "UTF-8") +
                        "&page=" + page + "&size=20&sort=publicationDate&order=desc";

                HttpGet searchGet = new HttpGet(searchUrl);
                searchGet.setHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36");

                CloseableHttpResponse response = httpClient.execute(searchGet);
                String result = EntityUtils.toString(response.getEntity(), "UTF-8");
                response.close();

                // 解析搜索结果
                JsonObject jsonResult = JsonParser.parseString(result).getAsJsonObject();
                if (jsonResult.has("data") && jsonResult.get("data").isJsonObject()) {
                    JsonObject data = jsonResult.get("data").getAsJsonObject();
                    if (data.has("list") && data.get("list").isJsonArray()) {
                        JsonArray list = data.get("list").getAsJsonArray();

                        for (JsonElement element : list) {
                            JsonObject item = element.getAsJsonObject();

                            Patent patent = new Patent();
                            patent.setPatentNumber(getJsonString(item, "patentNumber"));
                            patent.setTitle(getJsonString(item, "title"));
                            patent.setApplicant(getJsonString(item, "applicant"));
                            patent.setInventor(getJsonString(item, "inventor"));
                            patent.setPublicationDate(getJsonString(item, "publicationDate"));
                            patent.setLegalStatus(getJsonString(item, "legalStatus"));
                            patent.setAbstract(getJsonString(item, "abstract"));

                            String detailUrl = getJsonString(item, "detailUrl");
                            patent.setUrl(detailUrl.startsWith("http") ? detailUrl : BASE_URL + detailUrl);

                            patents.add(patent);
                        }
                    }

                    // 检查是否还有更多页面
                    int totalPages = data.has("totalPages") ? data.get("totalPages").getAsInt() : 0;
                    if (page >= totalPages) {
                        log.info("已获取所有专利，共 " + totalPages + " 页");
                        break;
                    }
                }

                // 避免请求过于频繁
                Thread.sleep(2000);
            }

            log.info("专利搜索完成，共找到 " + patents.size() + " 条专利");
        } catch (Exception e) {
            log.info("搜索专利过程出错: " + e.getMessage());
        }

        return patents;
    }

    // 工具方法：获取JSON字段字符串
    private String getJsonString(JsonObject obj, String key) {
        if (obj.has(key) && !obj.get(key).isJsonNull()) {
            return obj.get(key).getAsString();
        }
        return "";
    }


    // 专利实体类
    private static class Patent {
        private String patentNumber;
        private String title;
        private String applicant;
        private String inventor;
        private String publicationDate;
        private String legalStatus;
        private String abstractText;
        private String url;

        // Getters and Setters
        public String getPatentNumber() { return patentNumber; }
        public void setPatentNumber(String patentNumber) { this.patentNumber = patentNumber; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getApplicant() { return applicant; }
        public void setApplicant(String applicant) { this.applicant = applicant; }

        public String getInventor() { return inventor; }
        public void setInventor(String inventor) { this.inventor = inventor; }

        public String getPublicationDate() { return publicationDate; }
        public void setPublicationDate(String publicationDate) { this.publicationDate = publicationDate; }

        public String getLegalStatus() { return legalStatus; }
        public void setLegalStatus(String legalStatus) { this.legalStatus = legalStatus; }

        public String getAbstract() { return abstractText; }
        public void setAbstract(String abstractText) { this.abstractText = abstractText; }

        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }
    }

}    