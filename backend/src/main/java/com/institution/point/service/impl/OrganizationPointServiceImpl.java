package com.institution.point.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.institution.point.entity.Organization;
import com.institution.point.entity.OrganizationPoint;
import com.institution.point.mapper.OrganizationPointMapper;
import com.institution.point.service.OrganizationPointService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 机构积分统计Service实现
 */
@Slf4j
@Service
public class OrganizationPointServiceImpl extends ServiceImpl<OrganizationPointMapper, OrganizationPoint> implements OrganizationPointService {

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateOrgPoint(Organization organization, Integer year, Integer pointValue) {
        // 查询机构当年度积分记录
        OrganizationPoint orgPoint = lambdaQuery()
                .eq(OrganizationPoint::getOrgId, organization.getId())
                .eq(OrganizationPoint::getYear, year)
                .one();

        if (orgPoint == null) {
            // 不存在则新建
            orgPoint = new OrganizationPoint();
            orgPoint.setOrgId(organization.getId());
            orgPoint.setOrgName(organization.getName());
            orgPoint.setYear(year);
            orgPoint.setTotalPoint(pointValue);
            this.save(orgPoint);
            log.info("新建机构积分记录: orgId={}, year={}, totalPoint={}", 
                    organization.getId(), year, pointValue);
        } else {
            // 存在则累加
            orgPoint.setTotalPoint(orgPoint.getTotalPoint() + pointValue);
            this.updateById(orgPoint);
            log.info("更新机构积分: orgId={}, year={}, newTotalPoint={}", 
                    organization.getId(), year, orgPoint.getTotalPoint());
        }
    }

    @Override
    public OrganizationPoint getOrgPoint(Long orgId, Integer year) {
        return lambdaQuery()
                .eq(OrganizationPoint::getOrgId, orgId)
                .eq(OrganizationPoint::getYear, year)
                .one();
    }
}
