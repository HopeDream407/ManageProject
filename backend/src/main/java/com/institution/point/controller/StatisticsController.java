package com.institution.point.controller;

import com.institution.point.common.Result;
import com.institution.point.dto.RankingQueryDTO;
import com.institution.point.service.StatisticsService;
import com.institution.point.vo.RankingVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 统计分析Controller
 */
@Api(tags = "统计分析")
@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @ApiOperation("查询积分排名")
    @GetMapping("/ranking")
    public Result<List<RankingVO>> getRanking(@RequestParam Integer year,
                                               @RequestParam String type,
                                               @RequestParam(required = false) Long orgId) {
        RankingQueryDTO query = new RankingQueryDTO();
        query.setYear(year);
        query.setType(type);
        query.setOrgId(orgId);
        List<RankingVO> list = statisticsService.getRanking(query);
        return Result.success(list);
    }

    @ApiOperation("年度核算归档")
    @PostMapping("/archive/{year}")
    public Result<String> archiveYear(@PathVariable Integer year) {
        statisticsService.archiveYearData(year);
        return Result.success("年度归档完成");
    }
}
