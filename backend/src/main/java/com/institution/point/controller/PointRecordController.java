package com.institution.point.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.institution.point.common.Result;
import com.institution.point.dto.PointRecordAddDTO;
import com.institution.point.entity.PointRecord;
import com.institution.point.service.PointRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 积分记录Controller
 */
@Api(tags = "积分记录管理")
@RestController
@RequestMapping("/point/record")
public class PointRecordController {

    @Autowired
    private PointRecordService pointRecordService;

    @ApiOperation("添加积分记录（核心接口：层级联动）")
    @PostMapping("/add")
    public Result<PointRecord> add(@Valid @RequestBody PointRecordAddDTO dto) {
        // TODO: 从登录上下文获取当前用户ID，这里暂时hardcode
        Long creatorId = 1L;
        PointRecord record = pointRecordService.addPointRecord(dto, creatorId);
        return Result.success("积分录入成功", record);
    }

    @ApiOperation("分页查询积分记录")
    @GetMapping("/list")
    public Result<Page<PointRecord>> list(@RequestParam(defaultValue = "1") Integer pageNum,
                                           @RequestParam(defaultValue = "10") Integer pageSize,
                                           @RequestParam(required = false) Integer year,
                                           @RequestParam(required = false) Long employeeId,
                                           @RequestParam(required = false) Long orgId,
                                           @RequestParam(required = false) Long ruleId) {
        Page<PointRecord> page = pointRecordService.pageQuery(pageNum, pageSize, year, employeeId, orgId, ruleId);
        return Result.success(page);
    }

    @ApiOperation("根据ID查询积分记录")
    @GetMapping("/{id}")
    public Result<PointRecord> getById(@PathVariable Long id) {
        PointRecord record = pointRecordService.getById(id);
        return Result.success(record);
    }
}
