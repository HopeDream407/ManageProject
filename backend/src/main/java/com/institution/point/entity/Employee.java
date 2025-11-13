package com.institution.point.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.institution.point.enums.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 员工实体类
 */
@Data
@TableName("employee")
public class Employee {

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 员工姓名
     */
    private String name;

    /**
     * 员工工号
     */
    private String employeeNo;

    /**
     * 所属机构ID
     */
    private Long orgId;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 微信openid
     */
    private String wechatOpenid;

    /**
     * 登录密码（加密）
     */
    private String password;

    /**
     * 角色
     */
    private UserRole role;

    /**
     * 状态：1-在职,0-离职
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
