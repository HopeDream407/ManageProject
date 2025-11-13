package com.institution.point.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.institution.point.common.Result;
import com.institution.point.entity.PointRule;
import com.institution.point.service.PointRuleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 积分规则Controller
 */
@Api(tags = "积分规则管理")
@RestController
@RequestMapping("/rule")
public class PointRuleController {

    @Autowired
    private PointRuleService pointRuleService;

    @ApiOperation("获取所有启用的规则")
    @GetMapping("/enabled")
    public Result<List<PointRule>> getEnabledRules() {
        List<PointRule> list = pointRuleService.getEnabledRules();
        return Result.success(list);
    }

    @ApiOperation("根据分类查询规则")
    @GetMapping("/category/{category}")
    public Result<List<PointRule>> getByCategory(@PathVariable String category) {
        List<PointRule> list = pointRuleService.getRulesByCategory(category);
        return Result.success(list);
    }

    @ApiOperation("根据ID查询规则")
    @GetMapping("/{id}")
    public Result<PointRule> getById(@PathVariable Long id) {
        PointRule rule = pointRuleService.getById(id);
        return Result.success(rule);
    }

    @ApiOperation("新增规则")
    @PostMapping
    public Result<Void> add(@RequestBody PointRule rule) {
        pointRuleService.save(rule);
        return Result.success();
    }

    @ApiOperation("更新规则")
    @PutMapping
    public Result<Void> update(@RequestBody PointRule rule) {
        pointRuleService.updateById(rule);
        return Result.success();
    }

    @ApiOperation("删除规则")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        pointRuleService.removeById(id);
        return Result.success();
    }

    @ApiOperation("分页查询规则")
    @GetMapping("/page")
    public Result<Page<PointRule>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize,
                                         @RequestParam(required = false) String category) {
        Page<PointRule> page = new Page<>(pageNum, pageSize);
        Page<PointRule> result = pointRuleService.lambdaQuery()
                .eq(category != null, PointRule::getCategory, category)
                .orderByAsc(PointRule::getCategory)
                .page(page);
        return Result.success(result);
    }
}
