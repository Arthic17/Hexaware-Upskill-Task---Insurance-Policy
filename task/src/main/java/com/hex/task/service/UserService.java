package com.hex.task.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hex.task.exception.UsernameAlreadyExist;
import com.hex.task.model.User;
import com.hex.task.repository.UserRepository;
@Service
public class UserService implements UserDetailsService{
    @Autowired
    private UserRepository userRepository;

    public void checkUniqueness(String username) {
        Optional<User> optional = userRepository.findByUsername(username);
        if(optional.isPresent()){
            throw new UsernameAlreadyExist("Username needs to be unique");
        }
    }

    public User save(User user) {
        return userRepository.save(user);
    }

      @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user= userRepository.findByUsername(username)
                .orElseThrow(()->new UsernameNotFoundException("Invalid User!!"));
        return user;
    }
}