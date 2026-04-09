package cn.iocoder.yudao.framework.rpc.rpcapi;


import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.framework.common.pojo.ResultConstant;
import cn.iocoder.yudao.framework.common.util.http.HttpUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * @author xiehuigang
 * @description: TODO  远程调用
 * @date 2025/7/18 11:30
 */
public class RpcApi {
    private static final String CRM_TOKEN_URL = "https://login.xiaoshouyi.com/auc/oauth2/token";//APP接入地址+接口访问URI

    private static final String PRODUCTION_PLAN_URL = "https://api-p05.xiaoshouyi.com/rest/data/v2.0/scripts/api/getProductionPlan";

    private static final String HOST = "login.xiaoshouyi.com";
    /**
     * @description: 获取CRM 生产计划单列表
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/18 11:59
     */
    public static JSONArray getProductionPlan(String token, String startDate) {
        // 1. 请求头
        Map<String, String> header = new HashMap<>();
        header.put("Authorization", "Bearer " + token);
        header.put("Content-Type", "application/json");

        TreeMap<String, Object> query = new TreeMap<>();
        query.put("startdate", startDate);

        String url = HttpUtils.append(PRODUCTION_PLAN_URL, query, null, false);

        // 2. 发起请求
        String responseBody = HttpUtils.get(url, header);
        JSONObject jsonResponse = JSONUtil.parseObj(responseBody);
        if (jsonResponse.getInt(ResultConstant.STATUS_KEY) == 200) {
            return JSONUtil.parseArray(jsonResponse.get(ResultConstant.DATA_KEY).toString());
        }

        throw new RuntimeException(jsonResponse.getStr(ResultConstant.MESSAGE_KEY));
    }


    /**
     * @description: 获取CRM token
     * @param:
     * @return:
     * @author xiehuigang
     * @date: 2025/7/18 14:04
     */
    public static JSONObject getCrmToken() {
        // 1. 请求头
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", "application/json");
//        header.put("ContentEncoding", HOST);

        Map<String, Object> query = new HashMap<>();
        query.put("client_id", "af219ef66774fb48aa092a67b529e458");
        query.put("client_secret", "530912d7c062849559d4c339ceb66a6f");
        query.put("redirect_uri", "https://api.xiaoshouyi.com");
        query.put("username", "15761652660");
        query.put("password", "zxcvbnm.11Em2VZOx5");
        query.put("grant_type", "password");
        String url = HttpUtils.append(CRM_TOKEN_URL, query, null, false);
        // 2. 发起请求
        String responseBody = HttpUtils.post(url, header);

        return JSONUtil.parseObj(responseBody);
    }
}
