package com.institution.point.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 机构积分统计实体类
 */
@Data
@TableName("organization_point")
public class OrganizationPoint {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 机构ID
     */
    private Long orgId;

    /**
     * 机构名称（冗余）
     */
    private String orgName;

    /**
     * 年度
     */
    private Integer year;

    /**
     * 总积分
     */
    private Integer totalPoint;

    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
