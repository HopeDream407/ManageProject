package com.institution.point.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.institution.point.common.Result;
import com.institution.point.entity.Employee;
import com.institution.point.service.EmployeeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 员工管理Controller
 */
@Api(tags = "员工管理")
@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @ApiOperation("根据ID查询员工")
    @GetMapping("/{id}")
    public Result<Employee> getById(@PathVariable Long id) {
        Employee employee = employeeService.getById(id);
        return Result.success(employee);
    }

    @ApiOperation("新增员工")
    @PostMapping
    public Result<Void> add(@RequestBody Employee employee) {
        employeeService.save(employee);
        return Result.success();
    }

    @ApiOperation("更新员工")
    @PutMapping
    public Result<Void> update(@RequestBody Employee employee) {
        employeeService.updateById(employee);
        return Result.success();
    }

    @ApiOperation("删除员工")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        employeeService.removeById(id);
        return Result.success();
    }

    @ApiOperation("分页查询员工")
    @GetMapping("/page")
    public Result<Page<Employee>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                        @RequestParam(defaultValue = "10") Integer pageSize,
                                        @RequestParam(required = false) String name,
                                        @RequestParam(required = false) Long orgId) {
        Page<Employee> page = new Page<>(pageNum, pageSize);
        Page<Employee> result = employeeService.lambdaQuery()
                .like(name != null, Employee::getName, name)
                .eq(orgId != null, Employee::getOrgId, orgId)
                .eq(Employee::getStatus, 1)
                .orderByDesc(Employee::getCreateTime)
                .page(page);
        return Result.success(result);
    }
}
