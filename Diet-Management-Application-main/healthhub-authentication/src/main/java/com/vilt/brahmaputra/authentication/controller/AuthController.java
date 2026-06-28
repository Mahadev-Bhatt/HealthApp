
  package com.vilt.brahmaputra.authentication.controller;
  
  import com.vilt.brahmaputra.authentication.dto.LoginRequestDto; 
  import com.vilt.brahmaputra.authentication.dto.LoginResponseDto; 
  
  import com.vilt.brahmaputra.authentication.dto.UserDto; 
  import com.vilt.brahmaputra.authentication.service.AuthService;
  
  import jakarta.validation.Valid;
  
  import org.springframework.http.ResponseEntity; 
  import org.springframework.web.bind.annotation.*;
  
  @RestController
  
  @RequestMapping("/auth") public class AuthController {
  
  private final AuthService authService;
  
  
  public AuthController(AuthService authService) { this.authService =
  authService; }
  
  @PostMapping("/register") public ResponseEntity<?>
  register(@Valid @RequestBody UserDto userDto) { return
  authService.register(userDto); }
  
  @PostMapping("/login") public ResponseEntity<LoginResponseDto>
  login(@RequestBody LoginRequestDto request) { return
  authService.login(request); } }
 
