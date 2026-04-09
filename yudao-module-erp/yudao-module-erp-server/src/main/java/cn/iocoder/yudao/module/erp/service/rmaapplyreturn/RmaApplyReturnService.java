package cn.iocoder.yudao.module.erp.service.rmaapplyreturn;

import java.util.*;

import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaApplyReturnDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaApplyReturnSaveReqDTO;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.dto.RmaLoginUserDTO;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmacustomerinfo.RmaCustomerInfoDO;
import jakarta.validation.*;
import cn.iocoder.yudao.module.erp.controller.admin.rmaapplyreturn.vo.*;
import cn.iocoder.yudao.module.erp.dal.dataobject.rmaapplyreturn.RmaApplyReturnDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.json.JSONObject;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * RMA客退申请 Service 接口
 *
 * @author 星汉管理员
 */
public interface RmaApplyReturnService {

    /**
     * 创建RMA客退申请
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    RmaApplyReturnDO createRmaApplyReturn(@Valid RmaApplyReturnSaveReqVO createReqVO);

    /**
     * 更新RMA客退申请
     *
     * @param updateReqVO 更新信息
     */
    RmaApplyReturnDO updateRmaApplyReturn(@Valid RmaApplyReturnSaveReqVO updateReqVO);

    /**
     * 审批RMA客退申请
     * @param id
     * @param verify
     * @param verifyComment
     * @return
     */
    RmaApplyReturnDO approvalRmaApplyReturn(Long id, Integer verify, String materialType, String verifyComment);

    /**
     * 删除RMA客退申请
     *
     * @param id 编号
     */
    void deleteRmaApplyReturn(Integer id);

    /**
     * 获得RMA客退申请
     * @param id
     * @return
     */
    RmaApplyReturnSaveReqDTO applyRmaApplyReturn(Integer id);

    /**
     * 获得RMA客退申请
     *
     * @param id 编号
     * @return RMA客退申请
     */
    RmaApplyReturnDO getRmaApplyReturn(Integer id);

    /**
     * 获得RMA客退申请分页
     *
     * @param pageReqVO 分页查询
     * @return RMA客退申请分页
     */
    PageResult<RmaApplyReturnDO> getRmaApplyReturnPage(RmaApplyReturnPageReqVO pageReqVO);

    /**
     * 创建或更新RMA客退申请
     * @param reqDTO
     * @return
     */
    RmaApplyReturnSaveReqDTO createOrUpdateRmaApplyReturn(RmaApplyReturnSaveReqDTO reqDTO);

    /**
     * 获取RMA客退申请详情
     * @param id
     * @return
     */
    RmaApplyReturnSaveReqDTO getRmaApplyReturnDetail(Integer id);

    /**
     * 同步RMA客退申请
     * @param dto
     */
    void sync(RmaApplyReturnDTO dto);

    /**
     * 同步CRM编号删除RMA客退申请
     * @param crmCode
     */
    void deleteByCrmCode(String crmCode);


    List<String> getRmaNoList();

    /**
     * 客户登录
     * @param loginUserDTO
     * @return
     */
    RmaLoginUserDTO customerLogin(RmaLoginUserDTO loginUserDTO);

    void customerLogOut();

    /**
     * 获取客户信息
     */
    RmaLoginUserDTO getCustomerInfo();

    /**
     * 获取RMA详情数量
     * @param rmaNo
     * @return
     */
    Long getRmaDetailCount(String rmaNo);

    /**
     * 修改客户密码
     * @param password
     */
    void updateCustomerPassword(String password);

    /**
     * 统计客户退换货数量(按类型)
     * @return
     */
    List<Map<String, Object>> statisticsByReturnType(String customerCode);

    /**
     * 统计客户退换货数量(按状态)
     * @return
     */
    List<Map<String, Object>> statisticsByReturnStatus(String customerCode);

    List<Map<String, Object>> detailStatisticsByReturnStatus(String customerCode);

}