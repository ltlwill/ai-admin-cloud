package cn.iocoder.yudao.framework.web.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "yudao.open.api")
@Validated
@Data
public class OpenApiProperties {

    /**
     * 认证请求头
     */
    private String authorization;
}
