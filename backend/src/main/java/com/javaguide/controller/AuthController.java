package com.javaguide.controller;

import com.javaguide.dto.ApiResponse;
import com.javaguide.dto.DtoConverter;
import com.javaguide.dto.LoginRequest;
import com.javaguide.dto.RegisterRequest;
import com.javaguide.dto.UserResponse;
import com.javaguide.entity.User;
import com.javaguide.service.TokenService;
import com.javaguide.service.UserService;
import com.javaguide.util.TokenUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final TokenUtil tokenUtil;
    private final TokenService tokenService;

    public AuthController(AuthenticationManager authenticationManager, UserService userService, 
                         TokenUtil tokenUtil, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
        this.tokenUtil = tokenUtil;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Map<String, Object>>> login(@Valid @RequestBody LoginRequest request) {
        String username = request.getUsername();
        String password = request.getPassword();

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = tokenUtil.generateToken(userDetails.getUsername());
        String refreshToken = tokenService.generateRefreshToken(userDetails.getUsername());

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("refreshToken", refreshToken);
        data.put("username", userDetails.getUsername());

        return ResponseEntity.ok(ApiResponse.success("登录成功", data));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        
        User registeredUser = userService.register(user);
        UserResponse response = DtoConverter.toUserResponse(registeredUser);

        return ResponseEntity.ok(ApiResponse.success("注册成功", response));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<Map<String, Object>>> refreshToken(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");
        Map<String, Object> tokens = tokenService.refreshToken(refreshToken);
        return ResponseEntity.ok(ApiResponse.success("刷新成功", tokens));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@RequestHeader("Authorization") String tokenHeader) {
        String token = tokenHeader.substring(7);
        String username = tokenUtil.extractUsername(token);
        tokenService.logout(username, token);
        
        return ResponseEntity.ok(ApiResponse.success("登出成功", null));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body(ApiResponse.error(401, "未认证"));
        }

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        User user = userService.findByUsername(userDetails.getUsername());
        UserResponse response = DtoConverter.toUserResponse(user);

        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
