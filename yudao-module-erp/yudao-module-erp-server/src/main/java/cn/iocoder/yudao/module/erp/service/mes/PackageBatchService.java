package cn.iocoder.yudao.module.erp.service.mes;

import cn.iocoder.yudao.module.erp.controller.admin.mes.vo.PackAgeBatchVO;
import cn.iocoder.yudao.module.erp.dal.dataobject.mes.PackageBatch;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
* @author devserver
* @description 针对表【package_batch】的数据库操作Service
* @createDate 2026-01-05 09:39:01
*/
public interface PackageBatchService extends IService<PackageBatch> {

    List<PackageBatch> selectBatch(PackAgeBatchVO query);

    Integer batchImport(MultipartFile file);

    Integer updateBatch(MultipartFile file,String CustomerCode);

    void downloadExcelTemplate(HttpServletResponse response);
}
