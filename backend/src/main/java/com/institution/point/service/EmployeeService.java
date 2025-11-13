package com.institution.point.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.institution.point.entity.Employee;

/**
 * 员工Service
 */
public interface EmployeeService extends IService<Employee> {

    /**
     * 根据工号查询员工
     */
    Employee getByEmployeeNo(String employeeNo);

    /**
     * 根据微信openid查询员工
     */
    Employee getByWechatOpenid(String openid);
}
