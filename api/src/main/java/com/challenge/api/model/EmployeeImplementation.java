package com.challenge.api.model;

import java.time.Instant;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;



/**
 * For error-checking simplicity, bean validation has been implemented on members. (These contraints are assumed.)
 * @see reference: https://docs.spring.io/spring-framework/reference/core/validation/beanvalidation.html
 */

public class EmployeeImplementation implements Employee {

    private UUID empUuid;
    @NotNull
    private String firstName;
    @NotNull
    private String lastName;
    @Min(0)
    private Integer salary;
    @Min(0)
    private Integer age;
    @NotNull
    private String jobTitle;
    @Email
    private String email;
    //set in service layer, no validation required
    private Instant hireDate;
    //optional field
    private Instant terminationDate;

    public UUID getUuid(){ return empUuid; }
    public void setUuid(UUID uuid){ this.empUuid = uuid;}

    public String getFirstName(){return firstName;}
    public void setFirstName(String name){this.firstName = name;}

    public String getLastName(){return lastName;}
    public void setLastName(String name){this.lastName = name;}

    public String getFullName(){return firstName + " " + lastName;}
    public void setFullName(String name){
        //using trim and split("\\s+") to handle extra whitespace
        if(name != null){
            String[] splitName = name.trim().split("\\s+");
            this.firstName = splitName[0];
            this.lastName = (splitName.length > 1) ? splitName[1] : " ";
        }
    }

    public Integer getSalary(){ return salary; }
    public void setSalary(Integer salary){this.salary = salary;}

    public Integer getAge(){return age;}
    public void setAge(Integer age){this.age = age;}

    public String getJobTitle(){return jobTitle;}
    public void setJobTitle(String jobTitle){this.jobTitle = jobTitle;}

    public String getEmail(){return email;}
    public void setEmail(String email){this.email = email;}

    public Instant getContractHireDate(){return hireDate;}

    public void setContractHireDate(Instant date){this.hireDate = date;}

    //should handle null correctly with no error checking
    public Instant getContractTerminationDate(){return terminationDate;}
    public void setContractTerminationDate(Instant date){this.terminationDate = date;}
}
