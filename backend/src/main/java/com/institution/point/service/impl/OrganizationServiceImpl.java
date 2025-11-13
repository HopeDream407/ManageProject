package com.institution.point.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.institution.point.entity.Organization;
import com.institution.point.mapper.OrganizationMapper;
import com.institution.point.service.OrganizationService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 机构Service实现
 */
@Service
public class OrganizationServiceImpl extends ServiceImpl<OrganizationMapper, Organization> implements OrganizationService {

    @Override
    public List<Organization> getOrgTree() {
        // 查询所有启用的机构，在controller层构建树形结构
        return lambdaQuery()
                .eq(Organization::getStatus, 1)
                .orderByAsc(Organization::getSortOrder)
                .list();
    }

    @Override
    public List<Organization> getOrgPath(Long orgId) {
        return baseMapper.selectOrgPath(orgId);
    }
}
