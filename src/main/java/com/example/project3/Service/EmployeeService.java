package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.EmployeeRegisterDTO;
import com.example.project3.Model.Employee;
import com.example.project3.Model.User;
import com.example.project3.Repository.AuthRepository;
import com.example.project3.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AuthRepository authRepository;

    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    public void register(EmployeeRegisterDTO employeeRegisterDTO) {
        User user = new User();
        user.setUsername(employeeRegisterDTO.getUsername());
        String hash = new BCryptPasswordEncoder().encode(employeeRegisterDTO.getPassword());
        user.setPassword(hash);
        user.setName(employeeRegisterDTO.getName());
        user.setEmail(employeeRegisterDTO.getEmail());
        user.setRole("EMPLOYEE");

        Employee employee = new Employee();
        employee.setPosition(employeeRegisterDTO.getPosition());
        employee.setSalary(employeeRegisterDTO.getSalary());

        employee.setUser(user);
        user.setEmployee(employee);
        authRepository.save(user);
        employeeRepository.save(employee);
    }

    public void updateEmployee(Integer employee_id, Employee employee) {
        Employee oldEmployee = employeeRepository.findEmployeeById(employee_id);
        if (oldEmployee == null) {
            throw new ApiException("Employee not found");
        }
        oldEmployee.setPosition(employee.getPosition());
        oldEmployee.setSalary(employee.getSalary());
        employeeRepository.save(oldEmployee);
    }

    public void deleteEmployee(Integer employee_id) {
        Employee employee = employeeRepository.findEmployeeById(employee_id);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }
        employeeRepository.delete(employee);
    }
}
