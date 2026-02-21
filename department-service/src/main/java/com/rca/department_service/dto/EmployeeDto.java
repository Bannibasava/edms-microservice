package com.rca.department_service.dto;

import lombok.Data;

@Data
public class EmployeeDto {
    private Long empId;

    private String empName;

    private String email;

    private Long deptId;
}
