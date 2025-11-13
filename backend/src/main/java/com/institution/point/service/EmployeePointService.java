package com.institution.point.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.institution.point.entity.Employee;
import com.institution.point.entity.EmployeePoint;

/**
 * 员工积分统计Service
 */
public interface EmployeePointService extends IService<EmployeePoint> {

    /**
     * 更新员工积分
     */
    void updateEmployeePoint(Employee employee, Integer year, Integer pointValue);

    /**
     * 获取员工当前年度积分
     */
    EmployeePoint getEmployeePoint(Long employeeId, Integer year);
}
