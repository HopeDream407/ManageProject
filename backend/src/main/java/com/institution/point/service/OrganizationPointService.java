package com.institution.point.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.institution.point.entity.Organization;
import com.institution.point.entity.OrganizationPoint;

/**
 * 机构积分统计Service
 */
public interface OrganizationPointService extends IService<OrganizationPoint> {

    /**
     * 更新机构积分
     */
    void updateOrgPoint(Organization organization, Integer year, Integer pointValue);

    /**
     * 获取机构当前年度积分
     */
    OrganizationPoint getOrgPoint(Long orgId, Integer year);
}
