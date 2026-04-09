package cn.iocoder.yudao.framework.web.interceptor;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.servlet.ServletUtils;
import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import static cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants.UNAUTHORIZED;

//@Component
public class RmaOpenApiInterceptor implements HandlerInterceptor {

    private static final String PROCESS_PATH_PREFIX = "/admin-api/rma-open-api/";
    private static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String TOKEN_REDIS_KEY_PREFIX = "rma:";
    private static final String LOGIN_PATH = PROCESS_PATH_PREFIX + "erp/rma/login";
    private static final String LOGOUT_PATH = PROCESS_PATH_PREFIX + "erp/rma/logout";

//    @Resource
//    private StringRedisTemplate stringRedisTemplate;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String servletPath = request.getServletPath();
        if(StringUtils.isNotBlank(servletPath) && servletPath.startsWith(PROCESS_PATH_PREFIX)){
            if(servletPath.startsWith(LOGIN_PATH) || servletPath.startsWith(LOGOUT_PATH)){
                return true;
            }
            String accessToken = request.getHeader(HEADER_AUTHORIZATION);
            if(StringUtils.isBlank(accessToken)){
                responseError(response);
                return false;
            }
            final String key = TOKEN_REDIS_KEY_PREFIX + accessToken;
            String val = getStringRedisTemplate().opsForValue().get(key);
            if(StringUtils.isBlank(val)){
                responseError(response);
                return false;
            }
            return true;
        }
        return true;
    }

    private void responseError(HttpServletResponse response) {
        ServletUtils.writeJSON(response, CommonResult.error(UNAUTHORIZED));
    }

    private StringRedisTemplate getStringRedisTemplate() {
        return SpringUtils.getBean(StringRedisTemplate.class);
    }
}
