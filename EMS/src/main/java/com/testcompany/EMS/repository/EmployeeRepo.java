package com.testcompany.EMS.repository;

import com.testcompany.EMS.dto.EmployeeDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

@Repository
public class EmployeeRepo {

    private final String dbUrl;
    private final String dbUsername;
    private final String dbPassword;

    public EmployeeRepo(
            @Value("${spring.datasource.url}") String dbUrl,
            @Value("${spring.datasource.username}") String dbUsername,
            @Value("${spring.datasource.password}") String dbPassword
    ) {
        this.dbUrl = dbUrl;
        this.dbUsername = dbUsername;
        this.dbPassword = dbPassword;
    }

    public void CreateEmployee(String name, String email, String number) {
        String createQuery = "INSERT INTO EMPLOYEE (NAME, EMAIL, PHONE_NUMBER) VALUES (?, ?, ?)";

        //  System.out.println(dbPassword);
        try (

                Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
                PreparedStatement preparedStatement = connection.prepareStatement(createQuery)
        ) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, number);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create employee", e);
        }
    }

    public ArrayList<EmployeeDto> ReadAllEmployee() {
        String readQuery = "SELECT * FROM EMPLOYEE";
        ArrayList<EmployeeDto> emp=new ArrayList<>();
        try (
                Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
                PreparedStatement preparedStatement = connection.prepareStatement(readQuery)
        ) {
           var res=preparedStatement.executeQuery();
           while(res.next()){
                emp.add(new EmployeeDto(res.getInt("EMPLOYEE_ID"),res.getString("NAME"),res.getString("EMAIL"),res.getString("PHONE_NUMBER")));


            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create employee", e);
        }
        return emp;
    }
    public EmployeeDto ReadById(int employee_id) {
        String readQuery = "SELECT * FROM EMPLOYEE WHERE employee_id=?";
        try (
                Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
                PreparedStatement preparedStatement = connection.prepareStatement(readQuery)
        ) {
            preparedStatement.setInt(1,employee_id);
            var res=preparedStatement.executeQuery();
            if (res.next()){
                return new EmployeeDto(res.getInt("EMPLOYEE_ID"),res.getString("NAME"),res.getString("EMAIL"),res.getString("PHONE_NUMBER"));
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create employee", e);
        }
    }
    public void DeleteById(int employee_id) {
        String deleteQuery = "DELETE FROM EMPLOYEE WHERE employee_id=?";
        try (
                Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
                PreparedStatement preparedStatement = connection.prepareStatement(deleteQuery)
        ) {
            preparedStatement.setInt(1,employee_id);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to create employee", e);
        }
    }
    public void updateEmployee(int id,EmployeeDto emp){
        String updateQuery="UPDATE EMPLOYEE SET NAME=?,EMAIL=?,PHONE_NUMBER=? WHERE EMPLOYEE_ID=?";
        try (
                Connection connection = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
                PreparedStatement preparedStatement = connection.prepareStatement(updateQuery)
        ) {
            preparedStatement.setString(1, emp.getName());
            preparedStatement.setString(2, emp.getEmail());
            preparedStatement.setString(3, emp.getPhoneNumber());
            preparedStatement.setInt(4,id);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to create employee", e);
        }
    }
}
