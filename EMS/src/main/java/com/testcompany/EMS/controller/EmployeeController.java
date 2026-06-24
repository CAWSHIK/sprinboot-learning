package com.testcompany.EMS.controller;

import com.testcompany.EMS.dto.EmployeeDto;
import com.testcompany.EMS.service.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class EmployeeController {

    private final Employee employee;

    public EmployeeController(Employee employee) {
        this.employee = employee;
    }

    @PostMapping("/api/employee/create")
    public String CreateUserController(@RequestBody EmployeeDto employeeDto){
        return employee.CreateEmployee(employeeDto.getName(), employeeDto.getEmail(), employeeDto.getPhoneNumber());
    }
    @GetMapping("/api/employee/read")
    public ArrayList<EmployeeDto> ReadUserController(){
        return employee.ReadAllEmployee();
    }
    @PatchMapping("/api/employee/update/{id}")
    public String UpdateUserController(@PathVariable int id, @RequestBody EmployeeDto employeeDto ){
       return employee.updateEmployee(id,employeeDto);
   }
    @GetMapping("api/employee/read/{id}")

    public EmployeeDto ReadByIdController(@PathVariable int id){

        return employee.ReadById(id);
    }
    @DeleteMapping("api/employee/delete/{id}")
    public String DeleteByIdController(@PathVariable int id){

        return employee.DeleteById(id);
    }


}
