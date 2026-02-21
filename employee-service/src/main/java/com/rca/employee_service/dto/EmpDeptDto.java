package com.rca.employee_service.dto;

import lombok.Data;

@Data
public class EmpDeptDto {

    private Long empId;

    private String empName;

    private String email;

    private DepartmentDto departmentDto;
}
