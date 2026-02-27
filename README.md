## I added implementation notes at the end of this README
# ReliaQuest's Entry-Level Java Challenge

Please keep the following in mind while working on this challenge:
* Code implementations will not be graded for **correctness** but rather on practicality
* Articulate clear and concise design methodologies, if necessary
* Use clean coding etiquette
  * E.g. avoid liberal use of new-lines, odd variable and method names, random indentation, etc...
* Test cases are not required

## Problem Statement

Your employer has recently purchased a license to top-tier SaaS platform, Employees-R-US, to off-load all employee management responsibilities.
Unfortunately, your company's product has an existing employee management solution that is tightly coupled to other services and therefore 
cannot be replaced whole-cloth. Product and Development leads in your department have decided it would be best to interface
the existing employee management solution with the commercial offering from Employees-R-US for the time being until all employees can be
migrated to the new SaaS platform.

Your ask is to expose employee information as a protected, secure REST API for consumption by Employees-R-US web hooks.
The initial REST API will consist of 3 endpoints, listed in the following section. If for any reason the implementation 
of an endpoint is problematic, the team lead will accept **pseudo-code** and a pertinent description (e.g. java-doc) of intent.

Good luck!

## Endpoints to implement (API module)

_See `com.challenge.api.controller.EmployeeController` for details._

getAllEmployees()

    output - list of employees
    description - this should return all employees, unfiltered

getEmployeeByUuid(...)

    path variable - employee UUID
    output - employee
    description - this should return a single employee based on the provided employee UUID

createEmployee(...)

    request body - attributes necessary to create an employee
    output - employee
    description - this should return a single employee, if created, otherwise error

## Code Formatting

This project utilizes Gradle plugin [Diffplug Spotless](https://github.com/diffplug/spotless/tree/main/plugin-gradle) to enforce format
and style guidelines with every build.

To format code according to style guidelines, you can run **spotlessApply** task.
`./gradlew spotlessApply`

The spotless plugin will also execute check-and-validation tasks as part of the gradle **build** task.
`./gradlew build`

## Implementation Notes
- **Updated the gradle wrapper to version 8.5 to support Java 21 to execute local server hosting.**
- **Added bean validation dependency in `build.gradle`.**
- Created the `EmployeeImplementation` model with all required components detailed in the `Employee Interface`(`/api/src/main/java/model/EmployeeImplementation.java`).
- Construct a service layer to complete all operations for the prompted endpoints (`/api/src/main/java/service/EmployeeService.java`). 
- Along with completing the endpoints in `EmployeeController.java`, by expanding on the provided Spring Boot Web documentation, CORS, input validation(with bean validation) and standard error messages (RFC 9457 responses) have been implemented to ensure that the REST APIs are *secured and protected*. Implementing usernames and passwords would be a logical development to make the application protected (likely using spring-security).
- Tested the APIs with a curl commands GET and POST (see commands below). 

## About Me
Hello! My name is Carter Rudolph and I am a pursing a dual degree in Computer Science and Applied and Computational Mathematics. I had a great time learning about the Spring Boot framework and implementing security features for these APIs. Thank you for this opportunity and I look forward to continuing to develop my Spring Boot skills!

## Testing
Here are the commands used to test the GET and POST endpoint:
```
curl -X GET http://localhost:8080/api/v1/employee

curl -X POST http://localhost:8080/api/v1/employee \
     -H "Content-Type: application/json" \
     -d '{
           "firstName": "Jane",
           "lastName": "Doe",
           "salary": 85000,
           "age": 28,
           "jobTitle": "Software Engineer",
           "email": "jane.doe@example.com"
         }'

curl -X POST http://localhost:8080/api/v1/employee \
     -H "Content-Type: application/json" \
     -d '{
           "firstName": "Bad",
           "lastName": "Data",
           "salary": -100,
           "email": "not-an-email"
         }'
```
