package com.institution.point.vo;

import lombok.Data;

/**
 * 排名信息VO
 */
@Data
public class RankingVO {

    /**
     * 排名
     */
    private Integer ranking;

    /**
     * 目标ID
     */
    private Long targetId;

    /**
     * 目标名称
     */
    private String targetName;

    /**
     * 总积分
     */
    private Integer totalPoint;

    /**
     * 年度
     */
    private Integer year;
}
