package com.management.hospital.security;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.management.hospital.Entity.User;
import com.management.hospital.dto.LoginRequestDto;
import com.management.hospital.dto.LoginResponseDto;
import com.management.hospital.dto.SignUpResponseDto;
import com.management.hospital.dto.SignUpRequestDto;
import com.management.hospital.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
     private final PasswordEncoder passwordEncoder; 

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        System.out.println("before auth.........................................");
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );
        System.out.println("after auth.........................................");

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);
        System.out.println(token);
        return new LoginResponseDto(token, user.getId());
    }

    public SignUpResponseDto signup(SignUpRequestDto signupRequestDto) {
        User user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);

        if(user != null) throw new IllegalArgumentException("User already exists");

        user = userRepository.save(User.builder()
                .username(signupRequestDto.getUsername())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .build()
        );

        return new SignUpResponseDto(user.getId(), user.getUsername());
    }
}