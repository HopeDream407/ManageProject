package com.institution.point.service.impl;

import com.institution.point.dto.RankingQueryDTO;
import com.institution.point.entity.EmployeePoint;
import com.institution.point.entity.OrganizationPoint;
import com.institution.point.entity.PointHistory;
import com.institution.point.enums.DataType;
import com.institution.point.mapper.EmployeePointMapper;
import com.institution.point.mapper.OrganizationPointMapper;
import com.institution.point.mapper.PointHistoryMapper;
import com.institution.point.service.StatisticsService;
import com.institution.point.vo.RankingVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 统计分析Service实现
 */
@Slf4j
@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private OrganizationPointMapper organizationPointMapper;

    @Autowired
    private EmployeePointMapper employeePointMapper;

    @Autowired
    private PointHistoryMapper pointHistoryMapper;

    @Override
    public List<RankingVO> getRanking(RankingQueryDTO query) {
        if ("ORG".equals(query.getType())) {
            // 查询机构排名
            return organizationPointMapper.selectOrgRanking(query.getYear(), query.getOrgId());
        } else if ("EMP".equals(query.getType())) {
            // 查询员工排名
            return employeePointMapper.selectEmployeeRanking(query.getYear(), query.getOrgId());
        } else {
            throw new RuntimeException("无效的排名类型");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void archiveYearData(Integer year) {
        log.info("开始归档{}年度数据", year);

        // 1. 归档机构积分数据
        List<RankingVO> orgRanking = organizationPointMapper.selectOrgRanking(year, null);
        for (RankingVO vo : orgRanking) {
            PointHistory history = new PointHistory();
            history.setYear(year);
            history.setDataType(DataType.ORG);
            history.setTargetId(vo.getTargetId());
            history.setTargetName(vo.getTargetName());
            history.setTotalPoint(vo.getTotalPoint());
            history.setRanking(vo.getRanking());
            pointHistoryMapper.insert(history);
        }
        log.info("归档机构数据完成，共{}条", orgRanking.size());

        // 2. 归档员工积分数据
        List<RankingVO> empRanking = employeePointMapper.selectEmployeeRanking(year, null);
        for (RankingVO vo : empRanking) {
            PointHistory history = new PointHistory();
            history.setYear(year);
            history.setDataType(DataType.EMP);
            history.setTargetId(vo.getTargetId());
            history.setTargetName(vo.getTargetName());
            history.setTotalPoint(vo.getTotalPoint());
            history.setRanking(vo.getRanking());
            pointHistoryMapper.insert(history);
        }
        log.info("归档员工数据完成，共{}条", empRanking.size());

        log.info("年度归档完成: year={}, 机构{}条, 员工{}条", 
                year, orgRanking.size(), empRanking.size());
    }
}
