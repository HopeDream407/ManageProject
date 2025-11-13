package com.institution.point.enums;

import lombok.Getter;

/**
 * 数据类型枚举（用于历史归档）
 */
@Getter
public enum DataType {
    
    ORG("机构"),
    EMP("员工");

    private final String description;

    DataType(String description) {
        this.description = description;
    }
}
