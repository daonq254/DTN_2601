package com.vti.feignclient;

// import org.springframework.cloud.netflix.ribbon.RibbonClient;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.vti.dto.DepartmentDto;
// http://localhost:8081/api/v1/departments/4

@FeignClient(name = "DepartmentService", path = "/api/v1")
// @RibbonClient(name = "DepartmentService")
public interface DepartmentFeignClient {
    // Khai báo các hàm dùng để giao tiếp với DepartmentService thông qua
    // FeignClient
    @GetMapping("/departments/{id}")
    public ResponseEntity<DepartmentDto> getDepartmentByID(@PathVariable("id") int id);

}
