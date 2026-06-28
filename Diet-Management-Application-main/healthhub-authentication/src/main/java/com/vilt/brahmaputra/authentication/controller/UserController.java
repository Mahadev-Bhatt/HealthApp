
package com.vilt.brahmaputra.authentication.controller;

import com.vilt.brahmaputra.authentication.dto.UserProfileDto;
import com.vilt.brahmaputra.authentication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

   
    @GetMapping("/profile")
    public ResponseEntity<UserProfileDto> getProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        UserProfileDto profile = userService.getUserProfile(currentPrincipalName);
        return ResponseEntity.ok(profile);
    }

    @PatchMapping("/profile")
    public ResponseEntity<UserProfileDto> updateProfile(@Valid @RequestBody UserProfileDto profileDto) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();
        UserProfileDto updatedProfile = userService.updateUserProfile(currentPrincipalName, profileDto);
        return ResponseEntity.ok(updatedProfile);
    }

   
    @GetMapping("/id")
    public ResponseEntity<Map<String, Object>> getUserId(Authentication authentication) {
        String email = authentication.getName();  // Extracted from JWT
        Long userId = userService.getUserIdByEmail(email);

        Map<String, Object> response = new HashMap<>();
        response.put("userId", userId);
        response.put("email", email);

        return ResponseEntity.ok(response);
    }
}
