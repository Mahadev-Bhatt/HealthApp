package com.vilt.brahmaputra.diet.feignclient;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import com.vilt.brahmaputra.authentication.dto.UserDto;
import com.vilt.brahmaputra.authentication.dto.LoginRequestDto;
import com.vilt.brahmaputra.authentication.dto.LoginResponseDto;

@FeignClient(name = "auth-service", url = "http://localhost:8080")
// Feign will generate a REST client to call auth-service.
//name = logical name of the service (can be used with service discovery).
//url  = base URL of the service to call.
public interface AuthFeignClient {

    // Call the "register" endpoint of the auth-service
    @PostMapping("/auth/register")
    String register(@RequestBody UserDto userDto);

    // Call the "login" endpoint of the auth-service
    @PostMapping("/auth/login")
    LoginResponseDto login(@RequestBody LoginRequestDto loginRequestDto);

    // Call the "get user by token" endpoint of the auth-service
    @GetMapping("/api/users/id")
    Map<String, Object> getUserId(@RequestHeader("Authorization") String authorizationHeader);
}
