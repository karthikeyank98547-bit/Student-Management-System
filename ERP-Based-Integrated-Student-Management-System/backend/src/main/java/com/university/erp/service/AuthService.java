package com.university.erp.service;

import com.university.erp.dto.AuthDTO;
import com.university.erp.entity.*;
import com.university.erp.exception.BadRequestException;
import com.university.erp.exception.ResourceNotFoundException;
import com.university.erp.repository.*;
import com.university.erp.security.CustomUserDetailsService;
import com.university.erp.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final StudentRepository studentRepository;
    private final FacultyRepository facultyRepository;
    private final AdminProfileRepository adminProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;

    @Transactional
    public AuthDTO.AuthResponse login(AuthDTO.LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String token = jwtTokenProvider.generateToken(userDetails);
        String refreshToken = jwtTokenProvider.generateRefreshToken(userDetails);

        return buildAuthResponse(user, token, refreshToken);
    }

    public AuthDTO.AuthResponse refreshToken(AuthDTO.RefreshTokenRequest request) {
        if (!jwtTokenProvider.validateToken(request.getRefreshToken())) {
            throw new BadRequestException("Invalid refresh token");
        }

        String username = jwtTokenProvider.extractUsername(request.getRefreshToken());
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        User user = userRepository.findByEmail(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String newToken = jwtTokenProvider.generateToken(userDetails);
        String newRefreshToken = jwtTokenProvider.generateRefreshToken(userDetails);

        return buildAuthResponse(user, newToken, newRefreshToken);
    }

    public AuthDTO.AuthResponse getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String token = jwtTokenProvider.generateToken(
                userDetailsService.loadUserByUsername(email)
        );
        String refreshToken = jwtTokenProvider.generateRefreshToken(
                userDetailsService.loadUserByUsername(email)
        );

        return buildAuthResponse(user, token, refreshToken);
    }

    private AuthDTO.AuthResponse buildAuthResponse(User user, String token, String refreshToken) {
        String firstName = "";
        String lastName = "";

        if (user.getRole().getRoleName().equalsIgnoreCase("STUDENT")) {
            Student student = studentRepository.findByUserId(user.getUserId()).orElse(null);
            if (student != null) {
                firstName = student.getFirstName();
                lastName = student.getLastName();
            }
        } else if (user.getRole().getRoleName().equalsIgnoreCase("FACULTY")) {
            Faculty faculty = facultyRepository.findByUserId(user.getUserId()).orElse(null);
            if (faculty != null) {
                firstName = faculty.getFirstName();
                lastName = faculty.getLastName();
            }
        } else if (user.getRole().getRoleName().equalsIgnoreCase("ADMIN")) {
            AdminProfile admin = adminProfileRepository.findByUserId(user.getUserId()).orElse(null);
            if (admin != null) {
                firstName = admin.getFirstName();
                lastName = admin.getLastName();
            }
        }

        return AuthDTO.AuthResponse.builder()
                .token(token)
                .refreshToken(refreshToken)
                .userId(user.getUserId())
                .email(user.getEmail())
                .roleName(user.getRole().getRoleName())
                .firstName(firstName)
                .lastName(lastName)
                .build();
    }
}

