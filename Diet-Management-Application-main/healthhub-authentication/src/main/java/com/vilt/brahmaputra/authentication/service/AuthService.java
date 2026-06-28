package com.vilt.brahmaputra.authentication.service;

import com.vilt.brahmaputra.authentication.dto.LoginRequestDto;
import com.vilt.brahmaputra.authentication.dto.LoginResponseDto;
import com.vilt.brahmaputra.authentication.dto.UserDto;
import com.vilt.brahmaputra.authentication.dto.UserProfileDto;
import com.vilt.brahmaputra.authentication.entity.User;
import com.vilt.brahmaputra.authentication.entity.UserProfile;
import com.vilt.brahmaputra.authentication.exception.UserAlreadyExistsException;
import com.vilt.brahmaputra.authentication.repository.UserRepository;
import com.vilt.brahmaputra.authentication.config.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtUtil jwtUtil,
                       AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    
    public ResponseEntity<?> register(UserDto userDto) {
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new UserAlreadyExistsException(
                    "User already exists with email: " + userDto.getEmail()
            );
        }

        User user = new User();
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole("ROLE_USER");

      
        if (userDto.getUserProfile() != null) {
            UserProfileDto profileDto = userDto.getUserProfile();
            UserProfile profile = new UserProfile();
            profile.setAge(profileDto.getAge());
            profile.setHeight_cm(profileDto.getHeight_cm());
            profile.setWeight_kg(profileDto.getWeight_kg());
            profile.setBlood_type(profileDto.getBlood_type());
            profile.setHealth_goals_text(profileDto.getHealth_goals_text());
            user.setUserProfile(profile);
        }

        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

    public ResponseEntity<LoginResponseDto> login(LoginRequestDto request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(), request.getPassword()
                    )
            );

            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

           
            final String token = jwtUtil.generateToken(authentication);

            LoginResponseDto resp = new LoginResponseDto(
                    token,
                    userDetails.getUsername(),
                    userDetails.getAuthorities().stream()
                            .findFirst()
                            .map(a -> a.getAuthority())
                            .orElse("ROLE_USER")
            );

            return ResponseEntity.ok(resp);

        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Incorrect username or password", e);
        }
    }
}