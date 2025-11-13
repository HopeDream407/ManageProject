package com.institution.point.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.institution.point.enums.DataType;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 积分历史归档实体类
 */
@Data
@TableName("point_history")
public class PointHistory {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 年度
     */
    private Integer year;

    /**
     * 数据类型
     */
    private DataType dataType;

    /**
     * 目标ID（机构ID或员工ID）
     */
    private Long targetId;

    /**
     * 目标名称
     */
    private String targetName;

    /**
     * 年度总分
     */
    private Integer totalPoint;

    /**
     * 排名
     */
    private Integer ranking;

    /**
     * 归档时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime archiveTime;
}
