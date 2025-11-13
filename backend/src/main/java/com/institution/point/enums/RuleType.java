package com.institution.point.enums;

import lombok.Getter;

/**
 * 规则类型枚举
 */
@Getter
public enum RuleType {
    
    ADD("加分"),
    DEDUCT("扣分");

    private final String description;

    RuleType(String description) {
        this.description = description;
    }
}
