/**
 * @author TianLong Liu
 * @date 2025-07-31 20:20:56
 * @description
 */

package cn.iocoder.yudao.framework.web.config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 文件存储配置
 * @author TianLong Liu
 * @date 2025-07-30 20:20:56
 */

@ConfigurationProperties(prefix = "yudao.file")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileStorageConfig {

    /**
     * 文件存储的跟路径
     */
    private String baseDir;
    /**
     *  文件访问的URL根路径
     */
    private String baseUrl;
    /**
     * 文件访问的URL上下文路径
     */
    private String urlContextPath;
}
