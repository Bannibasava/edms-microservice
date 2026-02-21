package com.rca.employee_service.clients;

import com.rca.employee_service.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name ="department-service",path ="/department/core")
public interface DepartmentFeignClient {

    @GetMapping("/{id}")
     DepartmentDto fetchById(@PathVariable Long id);

    @GetMapping("/exits/{id}")
     boolean existsId(@PathVariable Long id);
}
