package cn.iocoder.yudao.framework.web.interceptor;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.servlet.ServletUtils;
import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import cn.iocoder.yudao.framework.web.config.OpenApiProperties;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import static cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants.ERROR_OPEN_API_AUTHORIZATION;

public class OpenApiAccessInterceptor implements HandlerInterceptor {

    private static final String PROCESS_PAHT_PREFIX = "/admin-api/open-api/";
    private static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String AUTHORIZATION_BEARER = "Bearer";

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        String servletPath = request.getServletPath();
        if(StringUtils.isNotBlank(servletPath) && servletPath.startsWith(PROCESS_PAHT_PREFIX)){
            String authorization = request.getHeader(HEADER_AUTHORIZATION);
            if(StringUtils.isBlank(authorization)){
                responseError(response);
                return false;
            }
            OpenApiProperties props = SpringUtils.getBean(OpenApiProperties.class);
            int index = authorization.indexOf(AUTHORIZATION_BEARER + " ");
            authorization = index >= 0 ? authorization.substring(index
                    + (AUTHORIZATION_BEARER.length() + 1)).trim() : authorization;
            if(StringUtils.isNotBlank(authorization) && props != null
                    && authorization.equals(props.getAuthorization())){
                return true;
            }
            responseError(response);
            return false;
        }
        return true;
    }

    private void responseError(HttpServletResponse response) {
        ServletUtils.writeJSON(response, CommonResult.error(ERROR_OPEN_API_AUTHORIZATION));
    }
}
