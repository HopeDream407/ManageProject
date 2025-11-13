package com.institution.point.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 员工积分统计实体类
 */
@Data
@TableName("employee_point")
public class EmployeePoint {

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
     * 所属机构ID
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
