package com.hex.task.service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hex.task.dto.CustomerDto;
import com.hex.task.enums.Role;
import com.hex.task.model.Customer;
import com.hex.task.model.User;
import com.hex.task.repository.CustomerRepository;
@Service
public class CustomerService {
 @Autowired
    private CustomerRepository customerRepository;
     @Autowired 
    private  UserService userService;
    @Autowired 
    private  PasswordEncoder passwordEncoder;
     public void signUp(CustomerDto customerDto) {
     
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] decodedBytes = decoder.decode(customerDto.authCode());
        String clearText = new String(decodedBytes, StandardCharsets.UTF_8);

        String username = clearText.split(":")[0];
        String password = clearText.split(":")[1];

        Customer customer = new Customer();
        customer.setName(customerDto.name());
        customer.setAge(customerDto.age());
        User user = new User();
  
        userService.checkUniqueness(username);
        user.setUsername(username);
        String encodedPassword = passwordEncoder.encode(password);
        user.setPassword(encodedPassword);
        user.setRole(Role.CUSTOMER);
        user = userService.save(user);
        customer.setUser(user);
        customerRepository.save(customer);
    }
    
}
