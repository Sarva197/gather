package com.example.gather.features.user;

import com.example.gather.model.Users;
import com.example.gather.util.ApiResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
public class UserController {

    final private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ApiResponse register(@RequestBody Users user) {
        userService.register(user);
        return ApiResponse.builder()
                .statusCode(200)
                .message("User registered successfully")
                .data(user)
                .build();
    }

    @PostMapping("/login")
    public ApiResponse login(@RequestBody Users user) {
        UserDto dto = userService.verifye(user);
        return ApiResponse.builder()
                .statusCode(200)
                .message("User logged successfully")
                .data(dto)
                .build();
    }
}
