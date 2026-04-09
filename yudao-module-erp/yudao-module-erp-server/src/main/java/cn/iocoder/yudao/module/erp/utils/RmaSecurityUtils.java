/**
 * @author TianLong Liu
 * @date 2026-02-26 15:51:06
 * @description
 */

package cn.iocoder.yudao.module.erp.utils;

import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaLoginUserDTO;
import com.alibaba.fastjson.JSON;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * RMA 权限工具类
 * @author TianLong Liu
 * @date 2026-02-26 15:51:06
 */
public class RmaSecurityUtils {

    private static String KEY_PREFIX = "rma:";
    private static final String AUTHORIZATION = "Authorization";

    public static String getRmaAccessToken(){
        HttpServletRequest request = getHttpRequest();
        return request == null ? null : request.getHeader(AUTHORIZATION);
    }

    public static Long getRmaLoginUserId(){
        RmaLoginUserDTO user = getRmaLoginUser();
        return user == null ? null : user.getId();
    }

    public static String getRmaCustomerCode(){
        RmaLoginUserDTO user = getRmaLoginUser();
        return user == null ? null : user.getCode();
    }

    public static RmaLoginUserDTO getRmaLoginUser(){
        String token = getRmaAccessToken();
        String userStr = getRedisTemplate().opsForValue().get(KEY_PREFIX + token);
        return StringUtils.isBlank(userStr) ? null : JSON.parseObject(userStr, RmaLoginUserDTO.class);
    }

    public static HttpServletRequest getHttpRequest(){
        return RequestContextUtil.getRequest();
    }

    private static StringRedisTemplate getRedisTemplate(){
        return SpringUtils.getBean(StringRedisTemplate.class);
    }
}
