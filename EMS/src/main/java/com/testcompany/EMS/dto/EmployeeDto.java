package com.testcompany.EMS.dto;

import lombok.Data;

import java.util.ArrayList;

@Data
public class EmployeeDto {
    Integer employee_id;
    String name;
    String email;
    String phoneNumber;

    public EmployeeDto(Integer employee_id,String name, String email, String phoneNumber) {
        this.employee_id=employee_id;
        this.name=name;
        this.email=email;
        this.phoneNumber=phoneNumber;
    }
}
