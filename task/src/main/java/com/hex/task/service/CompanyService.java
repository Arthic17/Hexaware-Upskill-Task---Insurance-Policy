package com.hex.task.service;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hex.task.dto.CompanyDto;
import com.hex.task.enums.Role;
import com.hex.task.model.Company;
import com.hex.task.model.User;
import com.hex.task.repository.CompanyRepository;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void signUp(CompanyDto companyDto) {
        Base64.Decoder decoder = Base64.getDecoder();
        byte[] decodedBytes = decoder.decode(companyDto.authCode());
        String clearText = new String(decodedBytes, StandardCharsets.UTF_8);

        String username = clearText.split(":")[0];
        String password = clearText.split(":")[1];

        Company company = new Company();
        company.setName(companyDto.name());
        company.setCity(companyDto.city());

        User user = new User();
     
        userService.checkUniqueness(username);
        user.setUsername(username);
        String encodedPassword = passwordEncoder.encode(password);
        user.setPassword(encodedPassword);
        user.setRole(Role.COMPANY);
        user = userService.save(user);
        company.setUser(user);
        companyRepository.save(company);
    }
}
