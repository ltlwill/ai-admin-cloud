package cn.iocoder.yudao.module.erp.framework.datapermission.config;

import cn.iocoder.yudao.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import cn.iocoder.yudao.module.erp.dal.dataobject.cloudstorage.CloudStorageDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ERP 模块的数据权限 Configuration
 *
 */
@Configuration(proxyBeanMethods = false)
public class ErpDataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer erpDataPermissionRuleCustomizer() {
        return rule -> {
            // dept
//            rule.addDeptColumn(AdminUserDO.class);
//            rule.addDeptColumn(DeptDO.class, "id");
//            // user
//            rule.addUserColumn(AdminUserDO.class, "id");
            rule.addDeptColumn(CloudStorageDO.class,"dept_id");
            rule.addUserColumn(CloudStorageDO.class,"creator");
        };
    }

}
