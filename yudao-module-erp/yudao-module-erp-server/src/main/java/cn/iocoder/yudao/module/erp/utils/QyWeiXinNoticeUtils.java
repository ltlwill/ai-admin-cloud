/**
 * @author TianLong Liu
 * @date 2025-10-15 10:30:13
 * @description
 */

package cn.iocoder.yudao.module.erp.utils;

import cn.iocoder.yudao.framework.common.util.http.HttpUtils;
import com.alibaba.fastjson.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author TianLong Liu
 * @date 2025-10-15 10:30:13
 */
public final class QyWeiXinNoticeUtils {

    private static final int CORE_POOL_SIZE = 2;
    private static final int MAX_POOL_SIZE = 10;
    private static final long KEEP_ALIVE_TIME = 60;
    private static final ThreadPoolExecutor THREAD_POOL_EXECUTOR = new ThreadPoolExecutor(CORE_POOL_SIZE, MAX_POOL_SIZE, KEEP_ALIVE_TIME,
            TimeUnit.SECONDS, new LinkedBlockingQueue<>(1000),
            new ThreadPoolExecutor.CallerRunsPolicy());
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_CONTENT_TYPE_VALUE = "application/json;charset=UTF-8";
    public static final String MSG_TYPE_TEXT = "text";

    public static void sendTextMsg(String webhookUrl,String content) {
        sendTextMsg(webhookUrl, content, null, null);
    }

    public static void asyncSendTextMsg(String webhookUrl,String content) {
        THREAD_POOL_EXECUTOR.execute(() -> sendTextMsg(webhookUrl, content, null, null));
    }

    public static void sendTextMsg(String webhookUrl, String content, List<String> mentionedList, List<String> mentionedMobileList) {
        HttpUtils.post(webhookUrl, getDefaultHeaders(), createTextMsgBody(content, mentionedList, mentionedMobileList));
    }

    public static void asyncSendTextMsg(String webhookUrl, String content, List<String> mentionedList, List<String> mentionedMobileList) {
        THREAD_POOL_EXECUTOR.execute(() -> HttpUtils.post(webhookUrl, getDefaultHeaders(),
                createTextMsgBody(content, mentionedList, mentionedMobileList)));
    }

    private static String createTextMsgBody(String content, List<String> mentionedList,List<String> mentionedMobileList){
        JSONObject msgBody = new JSONObject();
        msgBody.put("msgtype", MSG_TYPE_TEXT);
        JSONObject textObj = new JSONObject();
        textObj.put("content", content);
        if(mentionedList != null && mentionedList.size() > 0) {
            textObj.put("mentioned_list", mentionedList);
        }
        if(mentionedMobileList != null && mentionedMobileList.size() > 0) {
            textObj.put("mentioned_mobile_list", mentionedMobileList);
        }
        msgBody.put("text", textObj);
        return msgBody.toJSONString();
    }

    private static Map<String,String> getDefaultHeaders() {
        Map<String,String> headers = new HashMap<>();
        headers.put(HEADER_CONTENT_TYPE, HEADER_CONTENT_TYPE_VALUE);
        return headers;
    }
}
