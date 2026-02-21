package com.rca.department_service.service;

import com.rca.department_service.clients.EmployeeFeigncCient;
import com.rca.department_service.dto.DepartmentDto;
import com.rca.department_service.dto.DeptEmpDto;
import com.rca.department_service.dto.EmployeeDto;
import com.rca.department_service.entity.Department;
import com.rca.department_service.repo.DepartmentRepo;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class DepartmentServie {

    private final DepartmentRepo repo;
    private final ModelMapper modelMapper;
    private EmployeeFeigncCient employeeFeigncCient;

    public DepartmentServie(DepartmentRepo repo, ModelMapper modelMapper,EmployeeFeigncCient employeeFeigncCient) {
        this.repo = repo;
        this.modelMapper = modelMapper;
        this.employeeFeigncCient = employeeFeigncCient;
    }

    public DepartmentDto createDept(DepartmentDto dto) {

        log.info("Creating Department");
        Department dept = repo.save(modelMapper.map(dto, Department.class));

        return modelMapper.map(dept, DepartmentDto.class);
    }

    public DepartmentDto fetchById(Long id) {

        Department dept = repo.findById(id)
                .orElseThrow(()->new RuntimeException("Dept not found with id "+id));

        return modelMapper.map(dept, DepartmentDto.class);
    }

    public boolean existsId(Long id) {
        return repo.existsById(id);
    }

    @Retry(name = "EmployeeRetry",fallbackMethod = "findByDeptIDFallback")
    @RateLimiter(name = "E=employeeRateLimiter",fallbackMethod = "findByDeptIDFallback")
    public DeptEmpDto findEmpByDeptId(Long id) {

        Department dept =repo.findById(id).orElseThrow(()-> new RuntimeException("Dept not found..."));

        List<EmployeeDto> employeeDtoList = employeeFeigncCient.findByDeptId(id);

        DeptEmpDto deptEmpDto = DeptEmpDto.builder()
                .deptId(dept.getDeptId())
                .deptName(dept.getDeptName())
                .location(dept.getLocation())
                .employeeDtoList(employeeDtoList)
                .build();

        return deptEmpDto;
    }

    public DeptEmpDto findByDeptIDFallback(Throwable throwable){
        log.error("Fallback occuerd  due to : {}",throwable.getMessage());
        return DeptEmpDto.builder().build();
    }
}
