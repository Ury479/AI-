package com.example.aioffer.user;

import com.example.aioffer.auth.LoginRequest;
import com.example.aioffer.auth.RegisterRequest;
import com.example.aioffer.user.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 注册
    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    // 登录
    @PostMapping("/login")
    public UserResponseDTO login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }

    // 修改资料
    @PutMapping("/{id}")
    public UserResponseDTO updateProfile(
            @PathVariable Long id,
            @RequestBody UserUpdateRequest request) {
        return userService.updateProfile(id, request);
    }
}
