package com.challenge.api.service;

import java.util.List;
import java.util.ArrayList;
import java.util.UUID;
import java.time.Instant;

import org.springframework.stereotype.Service;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImplementation;


@Service
public class EmployeeService {
    //Mock Employee Storage
    private final List<Employee> mockEmployees = new ArrayList<>(); 

    public List<Employee> getAllEmployees(){
        return mockEmployees;
    }


    /**
    * Retrieves the first (and only) by their empUuid
    * @param uuid The "universal unique identity" for each employee
    * @see reference: https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html
    */
    public Employee getEmployeeByUuid(UUID uuid){
        return mockEmployees.stream().filter(employee -> employee.getUuid().equals(uuid)).findFirst().orElse(null);
    }

    public Employee addEmployee(EmployeeImplementation newEmployee){

        newEmployee.setUuid(UUID.randomUUID());

        //edge case: set start date if null
        if(newEmployee.getContractHireDate() == null){
            newEmployee.setContractHireDate(Instant.now());
        }

        mockEmployees.add(newEmployee);

        return newEmployee;
    }

    /**
     * Creation of mock employee for testing
     */
    public EmployeeService() {
    
        EmployeeImplementation firstEmployee = new EmployeeImplementation();
        
        firstEmployee.setFirstName("First");
        firstEmployee.setLastName("Employee");
        firstEmployee.setSalary(75000);
        firstEmployee.setUuid(UUID.randomUUID());
        firstEmployee.setContractHireDate(Instant.now());

        // 3. Save it to your list
        mockEmployees.add(firstEmployee);
    }

}
