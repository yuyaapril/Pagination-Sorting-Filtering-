package com.example.demo.controller;

import com.example.demo.model.Employee;
import com.example.demo.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

@Autowired
private EmployeeService employeeService;

@GetMapping("/list")
public List<Employee> getEmployees(@RequestParam int pageNo,
                                   @RequestParam int pageSize ) {
            //(@RequestParam(required = false ,defaultValue = "1") int pageNo,
            //@RequestParam (required = false ,defaultValue = "5") int pageSize)

    return employeeService.fetchAllEmployees(PageRequest.of(pageNo-1, pageSize));

}
}
