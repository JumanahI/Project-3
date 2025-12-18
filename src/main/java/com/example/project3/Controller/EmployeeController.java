package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTO.EmployeeRegisterDTO;
import com.example.project3.Model.Employee;
import com.example.project3.Service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/get")
    public ResponseEntity<?> getEmployees(){
        return ResponseEntity.status(200).body(employeeService.getEmployees());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid EmployeeRegisterDTO employee){
        employeeService.register(employee);
        return ResponseEntity.status(200).body(new ApiResponse("Employee registered successfully"));
    }

    @PutMapping("/update/{employee_id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Integer employee_id , @RequestBody @Valid Employee employee ){
        employeeService.updateEmployee(employee_id,employee);
        return ResponseEntity.status(200).body(new ApiResponse("Employee updated successfully"));
    }

    @DeleteMapping("/delete/{employee_id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Integer employee_id){
        employeeService.deleteEmployee(employee_id);
        return ResponseEntity.status(200).body(new ApiResponse("Employee deleted successfully"));
    }
}
