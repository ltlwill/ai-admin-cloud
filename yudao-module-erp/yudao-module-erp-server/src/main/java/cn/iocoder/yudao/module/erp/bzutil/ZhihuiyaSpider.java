package cn.iocoder.yudao.module.erp.bzutil;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ZhihuiyaSpider {
    private static final String BASE_URL = "https://account.zhihuiya.com";
    private static final String PRE_LOGIN_URL = "https://account.zhihuiya.com";
    private static final String LOGIN_API = "https://passport.zhihuiya.com/api/auth/login";
    private static final String SEARCH_URL = "https://analytics.zhihuiya.com/search/input/simple";
    private static final String USERNAME = "ip@xinghanlaser.com";
    private static final String PASSWORD = "Xhjg2023&";
    private static final String KEYWORD = "激光半导体";

    private Map<String, String> cookies = new HashMap<>();
    private String deviceId = generateDeviceId(); // 生成设备ID

    public static void patentSpider() {
        ZhihuiyaSpider spider = new ZhihuiyaSpider();
        try {
            // 初始化数据库
           // spider.initDatabase();

            // 访问首页获取初始cookies
            spider.visitHomepage();

            // 尝试预登录请求
            try {
                spider.preLogin();
            } catch (Exception e) {
                System.out.println("预登录请求失败，但继续尝试登录: " + e.getMessage());
                // 即使预登录失败，也继续尝试登录流程
            }

            // 登录获取认证token
            boolean loginSuccess = spider.login();
            if (loginSuccess) {
                // 搜索关键词
                spider.search(KEYWORD);
            } else {
                System.out.println("登录失败，无法继续爬取数据");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 生成模拟设备ID
    private String generateDeviceId() {
        // 使用UUID生成唯一设备ID
        return "web_" + UUID.randomUUID().toString().replace("-", "");
    }

    // 访问首页获取初始cookies
    private void visitHomepage() throws IOException {
        System.out.println("访问首页获取初始cookies...");

        Connection.Response response = Jsoup.connect(BASE_URL)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0")
                .referrer("")
                .execute();

        cookies.putAll(response.cookies());
        System.out.println("获取到 " + cookies.size() + " 个初始cookies");
    }

    // 预登录请求
    private void preLogin() throws IOException {
        System.out.println("发送预登录请求...");

        // 先发送预检请求(OPTIONS)

        // 准备预登录数据
        Map<String, String> preLoginData = new HashMap<>();
        preLoginData.put("username", USERNAME);

        // 执行预登录请求
        Connection.Response preLoginResponse = Jsoup.connect(PRE_LOGIN_URL)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0")
                .method(Connection.Method.POST)
                .headers(getCommonHeaders())
                .cookies(cookies)
                .data(preLoginData)
                .ignoreContentType(true)
                .execute();

        // 更新cookies
        cookies.putAll(preLoginResponse.cookies());

        // 打印预登录响应
        System.out.println("预登录响应状态: " + preLoginResponse.statusCode());
        System.out.println("预登录响应内容: " + preLoginResponse.body());
    }

    // 登录方法
    private boolean login() throws IOException {
        System.out.println("开始登录...");

        // 先发送预检请求(OPTIONS)
//        sendPreflightRequest(LOGIN_API);

        // 准备登录数据
        Map<String, String> loginData = new HashMap<>();
        loginData.put("username", USERNAME);
        loginData.put("password", PASSWORD);
        loginData.put("remember", "true");

        // 执行登录请求
        Connection.Response loginResponse = Jsoup.connect(LOGIN_API)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0")
                .method(Connection.Method.POST)
                .headers(getCommonHeaders())
                .cookies(cookies)
                .data(loginData)
                .ignoreContentType(true)
                .execute();

        // 更新cookies
        cookies.putAll(loginResponse.cookies());

        // 检查是否登录成功
        String responseBody = loginResponse.body();
        System.out.println("登录响应状态: " + loginResponse.statusCode());

        if (responseBody.contains("success") || responseBody.contains("token")) {
            System.out.println("登录成功");
            return true;
        } else {
            System.out.println("登录失败，响应内容: " + responseBody);
            return false;
        }
    }

    // 发送预检请求(OPTIONS)
    private void sendPreflightRequest(String url) throws IOException {
        System.out.println("发送预检请求(OPTIONS)到: " + url);

        Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0")
                .method(Connection.Method.OPTIONS)
                .headers(getPreflightHeaders())
                .cookies(cookies)
                .ignoreContentType(true)
                .execute();
    }

    // 获取通用请求头
    private Map<String, String> getCommonHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "*/*");
        headers.put("Accept-Language", "zh-CN,zh;q=0.8,zh-TW;q=0.7,zh-HK;q=0.5,en-US;q=0.3,en;q=0.2");
        headers.put("Connection", "keep-alive");
        headers.put("Content-Type", "application/x-www-form-urlencoded");
        headers.put("Origin", BASE_URL);
        headers.put("Referer", BASE_URL + "/");
        headers.put("Sec-Fetch-Dest", "empty");
        headers.put("Sec-Fetch-Mode", "cors");
        headers.put("Sec-Fetch-Site", "same-site");
        headers.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0");

        // 添加特殊请求头
        headers.put("x-device-id", deviceId);
        headers.put("x-patsnap-from", "web");
        headers.put("x-requested-with", "XMLHttpRequest");
        headers.put("x-tenant-id", "zhihuiya");

        return headers;
    }

    // 获取预检请求头
    private Map<String, String> getPreflightHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Accept", "*/*");
        headers.put("Accept-Language", "zh-CN,zh;q=0.8,zh-TW;q=0.7,zh-HK;q=0.5,en-US;q=0.3,en;q=0.2");
        headers.put("Access-Control-Request-Headers", "content-type,x-device-id,x-patsnap-from,x-requested-with,x-tenant-id");
        headers.put("Access-Control-Request-Method", "POST");
        headers.put("Connection", "keep-alive");
        headers.put("Host", "passport.zhihuiya.com");
        headers.put("Origin", BASE_URL);
        headers.put("Referer", BASE_URL + "/");
        headers.put("Sec-Fetch-Dest", "empty");
        headers.put("Sec-Fetch-Mode", "cors");
        headers.put("Sec-Fetch-Site", "same-site");
        headers.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0");

        return headers;
    }

    // 搜索方法
    private void search(String keyword) throws IOException {
        System.out.println("开始搜索关键词: " + keyword);

        // 携带登录后的cookies进行搜索请求
        Document searchDoc = Jsoup.connect(SEARCH_URL)
                .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0")
                .headers(getCommonHeaders())
                .cookies(cookies)
                .data("q", keyword)
                .get();

        // 解析搜索结果（需要根据实际页面结构调整）
        Elements resultItems = searchDoc.select("div.search-result-item");

        if (resultItems.isEmpty()) {
            // 尝试其他可能的选择器
            resultItems = searchDoc.select("div.item");
        }

        // 遍历结果并保存到数据库
        for (Element item : resultItems) {
            String title = item.select("h3.title").text();
            if (title.isEmpty()) {
                title = item.select("h3").text();
            }

            String url = item.select("a").attr("href");
            if (url.isEmpty()) {
                url = item.select("a[data-url]").attr("data-url");
            }

            String content = item.select("div.content").text();
            if (content.isEmpty()) {
                content = item.select("div.summary").text();
            }

            // 保存到数据库
        }

        System.out.println("搜索完成，共找到 " + resultItems.size() + " 条结果");
    }

}    