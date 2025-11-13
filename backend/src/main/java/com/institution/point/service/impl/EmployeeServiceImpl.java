package com.institution.point.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.institution.point.entity.Employee;
import com.institution.point.mapper.EmployeeMapper;
import com.institution.point.service.EmployeeService;
import org.springframework.stereotype.Service;

/**
 * 员工Service实现
 */
@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements EmployeeService {

    @Override
    public Employee getByEmployeeNo(String employeeNo) {
        return lambdaQuery()
                .eq(Employee::getEmployeeNo, employeeNo)
                .one();
    }

    @Override
    public Employee getByWechatOpenid(String openid) {
        return lambdaQuery()
                .eq(Employee::getWechatOpenid, openid)
                .one();
    }
}
