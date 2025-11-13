package com.institution.point.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.institution.point.entity.PointRule;

import java.util.List;

/**
 * 积分规则Service
 */
public interface PointRuleService extends IService<PointRule> {

    /**
     * 获取所有启用的规则
     */
    List<PointRule> getEnabledRules();

    /**
     * 根据分类查询规则
     */
    List<PointRule> getRulesByCategory(String category);
}
