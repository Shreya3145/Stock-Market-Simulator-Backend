package com.stockwave.backend.service;


import com.stockwave.backend.config.JwtUtil;
import com.stockwave.backend.dto.AuthResponse;
import com.stockwave.backend.dto.LoginRequest;
import com.stockwave.backend.dto.RegisterRequest;
import com.stockwave.backend.models.User;
import com.stockwave.backend.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;
    JwtUtil jwtUtil;


    public AuthService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder,JwtUtil jwtUtil){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;

    }
    public String register(RegisterRequest request) {
        if(userRepository.findUserByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already registered");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        String hashedPassword = passwordEncoder.encode(request.getPassword());
        user.setPassword(hashedPassword);
        user.setBalance(10000.00);

        userRepository.save(user);
        return "User Registered Successfully";
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findUserByEmail(request.getEmail())
                .orElseThrow(() ->  new RuntimeException("Email Not Found!"));

        if(passwordEncoder.matches(request.getPassword(), user.getPassword())){
             return new AuthResponse(user.getUsername(), jwtUtil.generateToken(user.getEmail()));
        }
        throw new RuntimeException("Password Incorrect");
    }

}
