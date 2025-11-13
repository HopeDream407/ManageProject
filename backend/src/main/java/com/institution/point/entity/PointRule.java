package com.institution.point.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.institution.point.enums.RuleType;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 积分规则实体类
 */
@Data
@TableName("point_rule")
public class PointRule {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 规则分类
     */
    private String category;

    /**
     * 分值（正数为加分，负数为扣分）
     */
    private Integer pointValue;

    /**
     * 规则类型
     */
    private RuleType ruleType;

    /**
     * 规则说明
     */
    private String description;

    /**
     * 状态：1-启用,0-停用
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
