package com.institution.point.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 积分记录实体类
 */
@Data
@TableName("point_record")
public class PointRecord {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 员工ID
     */
    private Long employeeId;

    /**
     * 员工姓名（冗余）
     */
    private String employeeName;

    /**
     * 员工所属机构ID
     */
    private Long orgId;

    /**
     * 机构名称（冗余）
     */
    private String orgName;

    /**
     * 规则ID
     */
    private Long ruleId;

    /**
     * 规则名称（冗余）
     */
    private String ruleName;

    /**
     * 本次积分值
     */
    private Integer pointValue;

    /**
     * 备注说明
     */
    private String remark;

    /**
     * 录入人ID
     */
    private Long creatorId;

    /**
     * 录入人姓名（冗余）
     */
    private String creatorName;

    /**
     * 年度
     */
    private Integer year;

    /**
     * 状态：1-有效,0-作废
     */
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
