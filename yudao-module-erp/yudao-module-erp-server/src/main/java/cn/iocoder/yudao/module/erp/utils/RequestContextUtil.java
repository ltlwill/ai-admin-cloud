package cn.iocoder.yudao.module.erp.utils;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

public class RequestContextUtil {

    /**
     * 获取当前请求的 HttpServletRequest 对象
     * @return HttpServletRequest 或 null（非请求上下文环境下）
     */
    public static HttpServletRequest getRequest() {
        // 获取当前请求的属性对象
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return null; // 非HTTP请求场景（如定时任务、异步线程）返回null
        }
        return attributes.getRequest();
    }

    /**
     * 获取当前请求的 HttpServletResponse 对象
     */
    public static HttpServletResponse getResponse() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return null;
        }
        return attributes.getResponse();
    }
}
