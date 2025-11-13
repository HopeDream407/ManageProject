package com.institution.point.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.institution.point.entity.PointRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 积分记录Mapper
 */
@Mapper
public interface PointRecordMapper extends BaseMapper<PointRecord> {
}
