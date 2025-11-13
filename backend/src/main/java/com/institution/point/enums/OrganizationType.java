package com.institution.point.enums;

import lombok.Getter;

/**
 * 机构类型枚举
 */
@Getter
public enum OrganizationType {
    
    GROUP("集团"),
    MANAGEMENT_CENTER("管理中心"),
    DIRECT_DEPT("直属部门"),
    OFFICE("办公室"),
    COMPANY("公司"),
    DEPARTMENT("部门");

    private final String description;

    OrganizationType(String description) {
        this.description = description;
    }
}
