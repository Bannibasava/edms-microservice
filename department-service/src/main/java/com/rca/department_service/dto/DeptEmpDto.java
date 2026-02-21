package com.rca.department_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;


@Builder
public class DeptEmpDto {


    private Long deptId;

    private String deptName;

    private String location;

    private List<EmployeeDto> employeeDtoList;

    public DeptEmpDto() {
    }

    public DeptEmpDto(Long deptId, String deptName, String location, List<EmployeeDto> employeeDtoList) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.location = location;
        this.employeeDtoList = employeeDtoList;
    }

    public Long getDeptId() {
        return deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public String getLocation() {
        return location;
    }

    public List<EmployeeDto> getEmployeeDtoList() {
        return employeeDtoList;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setEmployeeDtoList(List<EmployeeDto> employeeDtoList) {
        this.employeeDtoList = employeeDtoList;
    }
}
