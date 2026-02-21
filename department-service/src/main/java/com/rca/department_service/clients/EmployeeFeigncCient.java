package com.rca.department_service.clients;


import com.rca.department_service.dto.EmployeeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "employee-service",path="/employee/core")
public interface EmployeeFeigncCient {

    @GetMapping("/findbyDeptId/{deptId}")
    public List<EmployeeDto> findByDeptId(@PathVariable Long deptId);

}
