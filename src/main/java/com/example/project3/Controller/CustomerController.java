package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.DTO.CustomerRegisterDTO;
import com.example.project3.Model.Customer;
import com.example.project3.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;


    @GetMapping("/get")
    public ResponseEntity<?> getCustomers(){
        return ResponseEntity.status(200).body(customerService.getCustomer());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody @Valid CustomerRegisterDTO customer){
        customerService.register(customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer registered successfully"));
    }

    @PutMapping("/update/{customer_id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Integer customer_id , @RequestBody @Valid Customer customer ){
        customerService.updateCustomer(customer_id, customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer updated successfully"));
    }

    @DeleteMapping("/delete/{customer_id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Integer customer_id){
        customerService.deleteCustomer(customer_id);
        return ResponseEntity.status(200).body(new ApiResponse("Customer deleted successfully"));
    }
}
