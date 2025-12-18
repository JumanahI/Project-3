package com.example.project3.Service;

import com.example.project3.Api.ApiException;
import com.example.project3.DTO.CustomerRegisterDTO;
import com.example.project3.Model.Customer;
import com.example.project3.Model.User;
import com.example.project3.Repository.AuthRepository;
import com.example.project3.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AuthRepository authRepository;

    public List<Customer> getCustomer() {
        return customerRepository.findAll();
    }

    public void register(CustomerRegisterDTO customerRegisterDTO) {
        User user = new User();
        user.setUsername(customerRegisterDTO.getUsername());
        String hash = new BCryptPasswordEncoder().encode(customerRegisterDTO.getPassword());
        user.setPassword(hash);
        user.setName(customerRegisterDTO.getName());
        user.setEmail(customerRegisterDTO.getEmail());
        user.setRole("CUSTOMER");
        Customer customer = new Customer();
        customer.setPhoneNumber(customerRegisterDTO.getPhoneNumber());
        customer.setUser(user);
        user.setCustomer(customer);
        authRepository.save(user);
        customerRepository.save(customer);
    }

    public void updateCustomer(Integer customer_id, Customer customer) {
        Customer oldCustomer = customerRepository.findCustomerById(customer_id);
        if (oldCustomer == null) {
            throw new ApiException("Customer not found");
        }
        oldCustomer.setPhoneNumber(customer.getPhoneNumber());
        customerRepository.save(oldCustomer);
    }

    public void deleteCustomer(Integer customer_id) {
        Customer customer = customerRepository.findCustomerById(customer_id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        customerRepository.delete(customer);
    }
}