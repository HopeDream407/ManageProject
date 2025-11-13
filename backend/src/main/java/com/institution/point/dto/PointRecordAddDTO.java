package com.institution.point.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 积分录入请求DTO
 */
@Data
public class PointRecordAddDTO {

    /**
     * 员工ID
     */
    @NotNull(message = "员工ID不能为空")
    private Long employeeId;

    /**
     * 规则ID
     */
    @NotNull(message = "规则ID不能为空")
    private Long ruleId;

    /**
     * 备注说明
     */
    private String remark;
}
