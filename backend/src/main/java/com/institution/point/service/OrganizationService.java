package com.institution.point.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.institution.point.entity.Organization;

import java.util.List;

/**
 * 机构Service
 */
public interface OrganizationService extends IService<Organization> {

    /**
     * 获取机构树
     */
    List<Organization> getOrgTree();

    /**
     * 根据ID查询机构路径
     */
    List<Organization> getOrgPath(Long orgId);
}
