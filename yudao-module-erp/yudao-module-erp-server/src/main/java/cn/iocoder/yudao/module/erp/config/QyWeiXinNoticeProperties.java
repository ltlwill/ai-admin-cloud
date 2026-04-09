/**
 * @author TianLong Liu
 * @date 2025-10-15 12:01:09
 * @description
 */

package cn.iocoder.yudao.module.erp.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * @author TianLong Liu
 * @date 2025-10-15 12:01:09
 */
@Configuration
@ConfigurationProperties(prefix = "yudao.qyweixin.notice")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QyWeiXinNoticeProperties {

    // NPI接单通知
    private String npiAcceptUrl;
    // 研发项目创建通知
    private String rdProjectCreateUrl;
}
