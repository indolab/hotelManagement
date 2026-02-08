package com.workspace.hotelmanagement.Controller;

import com.workspace.hotelmanagement.DTO.LoginRequest;
import com.workspace.hotelmanagement.DTO.RegisterRequest;
import com.workspace.hotelmanagement.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.registerClient(request);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        return authService.login(request).toString()+request.getEmail();
    }
}
