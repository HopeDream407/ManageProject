package com.institution.point.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.institution.point.entity.Employee;
import com.institution.point.entity.EmployeePoint;
import com.institution.point.entity.Organization;
import com.institution.point.mapper.EmployeePointMapper;
import com.institution.point.service.EmployeePointService;
import com.institution.point.service.OrganizationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 员工积分统计Service实现
 */
@Slf4j
@Service
public class EmployeePointServiceImpl extends ServiceImpl<EmployeePointMapper, EmployeePoint> implements EmployeePointService {

    @Autowired
    private OrganizationService organizationService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateEmployeePoint(Employee employee, Integer year, Integer pointValue) {
        // 查询员工当年度积分记录
        EmployeePoint employeePoint = lambdaQuery()
                .eq(EmployeePoint::getEmployeeId, employee.getId())
                .eq(EmployeePoint::getYear, year)
                .one();

        Organization org = organizationService.getById(employee.getOrgId());

        if (employeePoint == null) {
            // 不存在则新建
            employeePoint = new EmployeePoint();
            employeePoint.setEmployeeId(employee.getId());
            employeePoint.setEmployeeName(employee.getName());
            employeePoint.setOrgId(employee.getOrgId());
            employeePoint.setOrgName(org != null ? org.getName() : "");
            employeePoint.setYear(year);
            employeePoint.setTotalPoint(pointValue);
            this.save(employeePoint);
            log.info("新建员工积分记录: employeeId={}, year={}, totalPoint={}", 
                    employee.getId(), year, pointValue);
        } else {
            // 存在则累加
            employeePoint.setTotalPoint(employeePoint.getTotalPoint() + pointValue);
            this.updateById(employeePoint);
            log.info("更新员工积分: employeeId={}, year={}, newTotalPoint={}", 
                    employee.getId(), year, employeePoint.getTotalPoint());
        }
    }

    @Override
    public EmployeePoint getEmployeePoint(Long employeeId, Integer year) {
        return lambdaQuery()
                .eq(EmployeePoint::getEmployeeId, employeeId)
                .eq(EmployeePoint::getYear, year)
                .one();
    }
}
