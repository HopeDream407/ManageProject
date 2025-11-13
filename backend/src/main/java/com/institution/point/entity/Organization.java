package com.institution.point.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.institution.point.enums.OrganizationType;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 机构实体类
 */
@Data
@TableName("organization")
public class Organization {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 机构名称
     */
    private String name;

    /**
     * 机构类型
     */
    private OrganizationType type;

    /**
     * 父机构ID
     */
    private Long parentId;

    /**
     * 层级
     */
    private Integer level;

    /**
     * 排序号
     */
    private Integer sortOrder;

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
