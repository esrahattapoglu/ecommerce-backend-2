package com.workintech.ecommercebackend2.service;

import com.workintech.ecommercebackend2.dto.request.LoginRequestDto;
import com.workintech.ecommercebackend2.dto.request.SignupRequestDto;
import com.workintech.ecommercebackend2.dto.response.LoginResponseDto;
import com.workintech.ecommercebackend2.dto.response.VerifyResponseDto;
import com.workintech.ecommercebackend2.entity.Role;
import com.workintech.ecommercebackend2.entity.User;
import com.workintech.ecommercebackend2.exception.EcommerceException;
import com.workintech.ecommercebackend2.exception.ResourceNotFoundException;
import com.workintech.ecommercebackend2.repository.RoleRepository;
import com.workintech.ecommercebackend2.repository.UserRepository;
import com.workintech.ecommercebackend2.security.JwtService;
import com.workintech.ecommercebackend2.util.mapper.AuthMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final AuthMapper authMapper;

    @Override
    public LoginResponseDto signup(SignupRequestDto dto) {
        if (userRepository.findByEmail(dto.email()).isPresent()) {
            throw new EcommerceException("Email already registered!", HttpStatus.CONFLICT);
        }

        Role role = roleRepository.findById(dto.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + dto.roleId()));

        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRole(role);

        userRepository.save(user);

        String token = jwtService.generateToken(user.getEmail());
        return authMapper.toLoginResponseDto(user, token);
    }

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {
        User user = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + dto.email()));

        if (!passwordEncoder.matches(dto.password(), user.getPassword())) {
            throw new EcommerceException("Invalid password!", HttpStatus.UNAUTHORIZED);
        }

        String token = jwtService.generateToken(user.getEmail());
        return authMapper.toLoginResponseDto(user, token);
    }

    @Override
    public VerifyResponseDto verify(String token) {
        if (!jwtService.isTokenValid(token)) {
            throw new EcommerceException("Invalid token!", HttpStatus.UNAUTHORIZED);
        }

        String email = jwtService.extractEmail(token);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));

        return authMapper.toVerifyResponseDto(user);
    }
}
