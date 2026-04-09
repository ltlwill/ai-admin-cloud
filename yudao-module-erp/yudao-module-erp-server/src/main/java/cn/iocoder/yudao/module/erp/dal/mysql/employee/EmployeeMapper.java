package cn.iocoder.yudao.module.erp.dal.mysql.employee;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.erp.dal.dataobject.employee.EmployeeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.erp.controller.admin.employee.vo.*;

/**
 * 员工入职登记 Mapper
 *
 * @author 星汉管理员
 */
@Mapper
public interface EmployeeMapper extends BaseMapperX<EmployeeDO> {

    default PageResult<EmployeeDO> selectPage(EmployeePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<EmployeeDO>()
                .eqIfPresent(EmployeeDO::getEmpNumber, reqVO.getEmpNumber())
                .likeIfPresent(EmployeeDO::getName, reqVO.getName())
                .eqIfPresent(EmployeeDO::getVariationReason, reqVO.getVariationReason())
                .eqIfPresent(EmployeeDO::getPosition, reqVO.getPosition())
                .eqIfPresent(EmployeeDO::getJobLevel, reqVO.getJobLevel())
                .eqIfPresent(EmployeeDO::getJobGrade, reqVO.getJobGrade())
                .eqIfPresent(EmployeeDO::getAdminOrg, reqVO.getAdminOrg())
                .eqIfPresent(EmployeeDO::getCompany, reqVO.getCompany())
                .eqIfPresent(EmployeeDO::getEmpType, reqVO.getEmpType())
                .eqIfPresent(EmployeeDO::getIdCardNo, reqVO.getIdCardNo())
                .eqIfPresent(EmployeeDO::getPassportNo, reqVO.getPassportNo())
                .betweenIfPresent(EmployeeDO::getBizDate, reqVO.getBizDate())
                .eqIfPresent(EmployeeDO::getProbation, reqVO.getProbation())
                .betweenIfPresent(EmployeeDO::getPlanFormalDate, reqVO.getPlanFormalDate())
                .betweenIfPresent(EmployeeDO::getJobStartDate, reqVO.getJobStartDate())
                .eqIfPresent(EmployeeDO::getGlobalRoaming, reqVO.getGlobalRoaming())
                .eqIfPresent(EmployeeDO::getNCell, reqVO.getNCell())
                .eqIfPresent(EmployeeDO::getEmail, reqVO.getEmail())
                .eqIfPresent(EmployeeDO::getGender, reqVO.getGender())
                .eqIfPresent(EmployeeDO::getBirthday, reqVO.getBirthday())
                .eqIfPresent(EmployeeDO::getMyFolk, reqVO.getMyFolk())
                .eqIfPresent(EmployeeDO::getNativePlace, reqVO.getNativePlace())
                .betweenIfPresent(EmployeeDO::getIdCardStartDate, reqVO.getIdCardStartDate())
                .betweenIfPresent(EmployeeDO::getIdCardEndDate, reqVO.getIdCardEndDate())
                .eqIfPresent(EmployeeDO::getIdCardAddress, reqVO.getIdCardAddress())
                .eqIfPresent(EmployeeDO::getIdCardIssued, reqVO.getIdCardIssued())
                .eqIfPresent(EmployeeDO::getDescription, reqVO.getDescription())
                .eqIfPresent(EmployeeDO::getJxbz, reqVO.getJxbz())
                .eqIfPresent(EmployeeDO::getLx, reqVO.getLx())
                .eqIfPresent(EmployeeDO::getLb, reqVO.getLb())
                .eqIfPresent(EmployeeDO::getXxz, reqVO.getXxz())
                .eqIfPresent(EmployeeDO::getSb, reqVO.getSb())
                .eqIfPresent(EmployeeDO::getPqgs, reqVO.getPqgs())
                .eqIfPresent(EmployeeDO::getStatus, reqVO.getStatus())
                .eqIfPresent(EmployeeDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(EmployeeDO::getCreateTime, reqVO.getCreateTime())
                .betweenIfPresent(EmployeeDO::getSubmitTime, reqVO.getSubmitTime())
                .eqIfPresent(EmployeeDO::getEmergencyContact, reqVO.getEmergencyContact())
                .eqIfPresent(EmployeeDO::getEmergencyContactPhone, reqVO.getEmergencyContactPhone())
                .eqIfPresent(EmployeeDO::getBankCardName, reqVO.getBankCardName())
                .eqIfPresent(EmployeeDO::getBankCardNo, reqVO.getBankCardNo())
                .eqIfPresent(EmployeeDO::getEmployeeNature, reqVO.getEmployeeNature())
                .orderByDesc(EmployeeDO::getId));
    }

}