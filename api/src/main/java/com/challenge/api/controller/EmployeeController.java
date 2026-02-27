package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImplementation;


import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.challenge.api.service.EmployeeService;

/**
 * To ensure the APIs are secure, the @CrossOrigin annoation has been implemented. (Would replace "*" with the frontend URL.)
 * @see reference: https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/bind/annotation/CrossOrigin.html#annotation-interface-optional-element-summary
 */
@RestController
@RequestMapping("/api/v1/employee")
@CrossOrigin(origins = "*")
public class EmployeeController {

    /**
     * The exceptions were deleted upon API logic completion as well as the respective import statement.
     */

    private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        return employeeService.getEmployeeByUuid(uuid);
    }

    /**
     * @Valid with ensure that the passed object is in compliance with member constraints
     * @see reference: https://docs.spring.io/spring-framework/docs/4.1.x/spring-framework-reference/html/validation.html#validation-mvc
     */
    @PostMapping
    public Employee createEmployee(@Valid @RequestBody EmployeeImplementation newEmployee) {
        return employeeService.addEmployee(newEmployee);
    }
}
