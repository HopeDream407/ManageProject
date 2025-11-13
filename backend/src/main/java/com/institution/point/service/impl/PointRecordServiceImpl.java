package com.institution.point.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.institution.point.dto.PointRecordAddDTO;
import com.institution.point.entity.*;
import com.institution.point.mapper.PointRecordMapper;
import com.institution.point.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 积分记录Service实现
 * 核心业务：层级联动计算积分
 */
@Slf4j
@Service
public class PointRecordServiceImpl extends ServiceImpl<PointRecordMapper, PointRecord> implements PointRecordService {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private PointRuleService pointRuleService;

    @Autowired
    private OrganizationService organizationService;

    @Autowired
    private EmployeePointService employeePointService;

    @Autowired
    private OrganizationPointService organizationPointService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PointRecord addPointRecord(PointRecordAddDTO dto, Long creatorId) {
        // 1. 验证员工和规则是否存在
        Employee employee = employeeService.getById(dto.getEmployeeId());
        if (employee == null) {
            throw new RuntimeException("员工不存在");
        }
        
        PointRule rule = pointRuleService.getById(dto.getRuleId());
        if (rule == null || rule.getStatus() != 1) {
            throw new RuntimeException("积分规则不存在或已停用");
        }

        // 获取录入人信息
        Employee creator = employeeService.getById(creatorId);
        if (creator == null) {
            throw new RuntimeException("录入人不存在");
        }

        // 获取员工所属机构
        Organization org = organizationService.getById(employee.getOrgId());
        if (org == null) {
            throw new RuntimeException("员工所属机构不存在");
        }

        // 2. 创建积分记录
        PointRecord record = new PointRecord();
        record.setEmployeeId(employee.getId());
        record.setEmployeeName(employee.getName());
        record.setOrgId(org.getId());
        record.setOrgName(org.getName());
        record.setRuleId(rule.getId());
        record.setRuleName(rule.getRuleName());
        record.setPointValue(rule.getPointValue());
        record.setRemark(dto.getRemark());
        record.setCreatorId(creatorId);
        record.setCreatorName(creator.getName());
        record.setYear(LocalDateTime.now().getYear());
        record.setStatus(1);
        
        this.save(record);
        log.info("创建积分记录成功: employeeId={}, ruleId={}, pointValue={}", 
                employee.getId(), rule.getId(), rule.getPointValue());

        // 3. 层级联动计算：更新员工积分
        employeePointService.updateEmployeePoint(employee, record.getYear(), rule.getPointValue());

        // 4. 层级联动计算：查询机构路径，逐级更新机构积分
        List<Organization> orgPath = organizationService.getOrgPath(employee.getOrgId());
        for (Organization organization : orgPath) {
            // 跳过集团层级（根据业务需求决定是否更新集团积分）
            if (organization.getLevel() > 1) {
                organizationPointService.updateOrgPoint(organization, record.getYear(), rule.getPointValue());
            }
        }

        log.info("层级联动计算完成: 影响{}个机构", orgPath.size());
        return record;
    }

    @Override
    public Page<PointRecord> pageQuery(Integer pageNum, Integer pageSize, Integer year, 
                                       Long employeeId, Long orgId, Long ruleId) {
        Page<PointRecord> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<PointRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PointRecord::getStatus, 1);
        
        if (year != null) {
            wrapper.eq(PointRecord::getYear, year);
        }
        if (employeeId != null) {
            wrapper.eq(PointRecord::getEmployeeId, employeeId);
        }
        if (orgId != null) {
            wrapper.eq(PointRecord::getOrgId, orgId);
        }
        if (ruleId != null) {
            wrapper.eq(PointRecord::getRuleId, ruleId);
        }
        
        wrapper.orderByDesc(PointRecord::getCreateTime);
        return this.page(page, wrapper);
    }
}
