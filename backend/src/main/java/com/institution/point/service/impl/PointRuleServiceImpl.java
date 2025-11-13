package com.institution.point.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.institution.point.entity.PointRule;
import com.institution.point.mapper.PointRuleMapper;
import com.institution.point.service.PointRuleService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 积分规则Service实现
 */
@Service
public class PointRuleServiceImpl extends ServiceImpl<PointRuleMapper, PointRule> implements PointRuleService {

    @Override
    public List<PointRule> getEnabledRules() {
        return lambdaQuery()
                .eq(PointRule::getStatus, 1)
                .orderByAsc(PointRule::getCategory)
                .list();
    }

    @Override
    public List<PointRule> getRulesByCategory(String category) {
        return lambdaQuery()
                .eq(PointRule::getCategory, category)
                .eq(PointRule::getStatus, 1)
                .list();
    }
}
