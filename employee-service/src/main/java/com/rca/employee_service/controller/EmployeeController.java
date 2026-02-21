package com.rca.employee_service.controller;

import com.rca.employee_service.dto.EmpDeptDto;
import com.rca.employee_service.dto.EmployeeDto;
import com.rca.employee_service.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/core")
public class EmployeeController {

    private final EmployeeService service;


    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/create-emp")
    public EmployeeDto createEmp(@RequestBody EmployeeDto employeeDto){
      return service.createEmp(employeeDto);
    }

    @GetMapping("/{id}")
    public EmpDeptDto fetchById(long id) {
        return  service.fetchById(id);
    }

    @GetMapping("/findbyDeptId/{deptId}")
    public List<EmployeeDto> findByDeptId(@PathVariable Long deptId){
        return  service.fetchByDeptId(deptId);
    }
}
