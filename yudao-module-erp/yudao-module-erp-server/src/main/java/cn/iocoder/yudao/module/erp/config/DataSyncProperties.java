/**
 * @author TianLong Liu
 * @date 2026-01-09 15:13:05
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
 * @date 2026-01-09 15:13:05
 */
@Configuration
@ConfigurationProperties(prefix = "yudao.data.sync")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataSyncProperties {

    private String plmEndpoint;

    private String plmKey;
}
