package com.institution.point.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.institution.point.entity.Organization;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 机构Mapper
 */
@Mapper
public interface OrganizationMapper extends BaseMapper<Organization> {

    /**
     * 根据父ID查询子机构列表
     */
    List<Organization> selectByParentId(@Param("parentId") Long parentId);

    /**
     * 查询机构路径（从当前机构到根机构）
     */
    List<Organization> selectOrgPath(@Param("orgId") Long orgId);
}
