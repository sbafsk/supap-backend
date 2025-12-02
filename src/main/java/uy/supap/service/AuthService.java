package uy.supap.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uy.supap.exception.EmailAlreadyExistsException;
import uy.supap.model.dto.request.LoginRequest;
import uy.supap.model.dto.request.RegisterRequest;
import uy.supap.model.dto.response.JwtResponse;
import uy.supap.model.dto.response.UserResponse;
import uy.supap.model.entity.Role;
import uy.supap.model.entity.User;
import uy.supap.repository.RoleRepository;
import uy.supap.repository.UserRepository;
import uy.supap.security.JwtTokenProvider;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Authentication service.
 * 
 * Handles user registration, login, and JWT token generation.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;

    /**
     * Register a new user.
     *
     * @param request registration request
     * @return JWT response with token
     */
    @Transactional
    public JwtResponse register(RegisterRequest request) {
        log.info("Registering new user: {}", request.getEmail());

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists: " + request.getEmail());
        }

        // Create new user
        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phone(request.getPhone())
                .userType(User.UserType.VISITOR)
                .active(true)
                .roles(new HashSet<>())
                .build();

        // Assign default role
        Role userRole = roleRepository.findByName(Role.RoleName.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Default role ROLE_USER not found"));
        user.getRoles().add(userRole);

        User savedUser = userRepository.save(user);
        log.info("User registered successfully with id: {}", savedUser.getId());

        // Generate tokens
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        return generateJwtResponse(authentication, savedUser);
    }

    /**
     * Authenticate user and generate JWT token.
     *
     * @param request login request
     * @return JWT response with token
     */
    @Transactional(readOnly = true)
    public JwtResponse login(LoginRequest request) {
        log.info("Login attempt for user: {}", request.getEmail());

        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found after authentication"));

            log.info("User logged in successfully: {}", request.getEmail());
            return generateJwtResponse(authentication, user);

        } catch (BadCredentialsException e) {
            log.warn("Invalid credentials for user: {}", request.getEmail());
            throw new BadCredentialsException("Invalid email or password");
        }
    }

    /**
     * Generate JWT response from authentication.
     *
     * @param authentication the authentication object
     * @param user the user entity
     * @return JWT response
     */
    private JwtResponse generateJwtResponse(Authentication authentication, User user) {
        String accessToken = tokenProvider.generateToken(authentication);
        String refreshToken = tokenProvider.generateRefreshToken(user.getEmail());

        return JwtResponse.builder()
                .token(accessToken)
                .refreshToken(refreshToken)
                .id(user.getId())
                .email(user.getEmail())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .roles(user.getRoles().stream()
                        .map(role -> role.getName().name())
                        .collect(Collectors.toList()))
                .build();
    }

    /**
     * Get current authenticated user.
     *
     * @return user response
     */
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserResponse.fromEntity(user);
    }
}

