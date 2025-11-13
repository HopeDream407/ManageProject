package com.institution.point.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.institution.point.dto.PointRecordAddDTO;
import com.institution.point.entity.PointRecord;

/**
 * 积分记录Service
 */
public interface PointRecordService extends IService<PointRecord> {

    /**
     * 添加积分记录（核心业务逻辑：层级联动计算）
     * @param dto 积分录入请求
     * @param creatorId 录入人ID
     * @return 积分记录
     */
    PointRecord addPointRecord(PointRecordAddDTO dto, Long creatorId);

    /**
     * 分页查询积分记录
     */
    Page<PointRecord> pageQuery(Integer pageNum, Integer pageSize, Integer year, 
                                 Long employeeId, Long orgId, Long ruleId);
}
