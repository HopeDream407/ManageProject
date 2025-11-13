package com.institution.point.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.institution.point.entity.EmployeePoint;
import com.institution.point.vo.RankingVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 员工积分统计Mapper
 */
@Mapper
public interface EmployeePointMapper extends BaseMapper<EmployeePoint> {

    /**
     * 查询员工积分排名
     */
    List<RankingVO> selectEmployeeRanking(@Param("year") Integer year, @Param("orgId") Long orgId);
}
