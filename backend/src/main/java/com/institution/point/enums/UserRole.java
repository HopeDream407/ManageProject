package com.institution.point.enums;

import lombok.Getter;

/**
 * 角色枚举
 */
@Getter
public enum UserRole {
    
    GROUP_ADMIN("集团管理员"),
    COMPANY_ADMIN("公司管理员"),
    DEPT_ADMIN("部门管理员"),
    EMPLOYEE("普通员工");

    private final String description;

    UserRole(String description) {
        this.description = description;
    }
}
