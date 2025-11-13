package com.institution.point.service;

import com.institution.point.dto.RankingQueryDTO;
import com.institution.point.vo.RankingVO;

import java.util.List;

/**
 * 统计分析Service
 */
public interface StatisticsService {

    /**
     * 查询排名（机构或员工）
     */
    List<RankingVO> getRanking(RankingQueryDTO query);

    /**
     * 年度核算：归档当前年度数据
     */
    void archiveYearData(Integer year);
}
