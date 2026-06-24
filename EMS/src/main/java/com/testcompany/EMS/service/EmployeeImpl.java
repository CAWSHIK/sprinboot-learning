package com.testcompany.EMS.service;

import com.testcompany.EMS.dto.EmployeeDto;
import com.testcompany.EMS.repository.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class EmployeeImpl implements Employee{

    private final EmployeeRepo employeeRepo;

    public EmployeeImpl(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;}


    @Override
    public String CreateEmployee(String name, String email, String number) {
        employeeRepo.CreateEmployee(name, email,number);
        return "employee created successfully";
    }
    @Override
    public ArrayList<EmployeeDto> ReadAllEmployee(){
       // employeeRepo.ReadAllEmployee();
        return employeeRepo.ReadAllEmployee();
    }
    @Override
    public EmployeeDto ReadById(int id){
        return employeeRepo.ReadById(id);

    }
    @Override
    public String DeleteById(int id) {
        employeeRepo.DeleteById(id);
        return "Employee deleted successfully";

    }
    @Override
    public String updateEmployee(int id,EmployeeDto emp){
        EmployeeDto current=employeeRepo.ReadById(id);
        if(emp.getName()!=null)
            current.setName(emp.getName());
        if(emp.getEmail()!=null)
            current.setEmail(emp.getEmail());
        if(emp.getPhoneNumber()!=null)
            current.setPhoneNumber(emp.getPhoneNumber());
        employeeRepo.updateEmployee(id,current);
        return"Employee updated successfully";
    }
}
