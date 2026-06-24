package com.testcompany.EMS.service;


import com.testcompany.EMS.dto.EmployeeDto;

import java.util.ArrayList;

public interface Employee {

   String CreateEmployee(String name, String email, String number);
   ArrayList<EmployeeDto> ReadAllEmployee();
   EmployeeDto ReadById(int id);
   String DeleteById(int id);

   String updateEmployee(int id,EmployeeDto emp);
}
