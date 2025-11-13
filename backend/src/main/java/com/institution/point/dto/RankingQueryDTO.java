package com.institution.point.dto;

import lombok.Data;

/**
 * 积分排名查询DTO
 */
@Data
public class RankingQueryDTO {

    /**
     * 年度
     */
    private Integer year;

    /**
     * 类型：ORG-机构,EMP-员工
     */
    private String type;

    /**
     * 机构ID（用于筛选）
     */
    private Long orgId;

    /**
     * 页码
     */
    private Integer pageNum = 1;

    /**
     * 每页条数
     */
    private Integer pageSize = 20;
}
