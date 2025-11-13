package com.institution.point.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.institution.point.entity.OrganizationPoint;
import com.institution.point.vo.RankingVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 机构积分统计Mapper
 */
@Mapper
public interface OrganizationPointMapper extends BaseMapper<OrganizationPoint> {

    /**
     * 查询机构积分排名
     */
    List<RankingVO> selectOrgRanking(@Param("year") Integer year, @Param("orgId") Long orgId);
}
