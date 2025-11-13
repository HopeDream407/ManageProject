package com.institution.point.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.institution.point.common.Result;
import com.institution.point.entity.Organization;
import com.institution.point.service.OrganizationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 机构管理Controller
 */
@Api(tags = "机构管理")
@RestController
@RequestMapping("/organization")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    @ApiOperation("获取机构树")
    @GetMapping("/tree")
    public Result<List<Organization>> getOrgTree() {
        List<Organization> list = organizationService.getOrgTree();
        return Result.success(list);
    }

    @ApiOperation("根据ID查询机构")
    @GetMapping("/{id}")
    public Result<Organization> getById(@PathVariable Long id) {
        Organization org = organizationService.getById(id);
        return Result.success(org);
    }

    @ApiOperation("新增机构")
    @PostMapping
    public Result<Void> add(@RequestBody Organization organization) {
        organizationService.save(organization);
        return Result.success();
    }

    @ApiOperation("更新机构")
    @PutMapping
    public Result<Void> update(@RequestBody Organization organization) {
        organizationService.updateById(organization);
        return Result.success();
    }

    @ApiOperation("删除机构")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        organizationService.removeById(id);
        return Result.success();
    }

    @ApiOperation("分页查询机构")
    @GetMapping("/page")
    public Result<Page<Organization>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                            @RequestParam(defaultValue = "10") Integer pageSize,
                                            @RequestParam(required = false) String name) {
        Page<Organization> page = new Page<>(pageNum, pageSize);
        Page<Organization> result = organizationService.lambdaQuery()
                .like(name != null, Organization::getName, name)
                .orderByAsc(Organization::getSortOrder)
                .page(page);
        return Result.success(result);
    }
}
