package com.institution.point.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.institution.point.entity.PointHistory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 积分历史归档Mapper
 */
@Mapper
public interface PointHistoryMapper extends BaseMapper<PointHistory> {
}
