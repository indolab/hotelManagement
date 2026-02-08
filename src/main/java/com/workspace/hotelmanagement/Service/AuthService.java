package com.workspace.hotelmanagement.Service;

import com.workspace.hotelmanagement.DTO.LoginRequest;
import com.workspace.hotelmanagement.DTO.RegisterRequest;
import com.workspace.hotelmanagement.Model.Entity.UserEntity;
import com.workspace.hotelmanagement.Model.Enum.Role;
import com.workspace.hotelmanagement.Repository.UserRepository;
import com.workspace.hotelmanagement.Security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.util.Pair;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public String registerClient(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already registered : "+request.getEmail();
        }

        UserEntity user = UserEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.CLIENT)
                .enabled(true)
                .build();

        userRepository.save(user);

        return "Client registered successfully";
    }

    public Pair<String,Pair<String,Pair<String,String>>> login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserEntity user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow();

        return Pair.of(jwtService.generateToken(user), Pair.of(user.getUsername(),Pair.of(user.getFirstName()+user.getLastName(), user.getRole().toString()+"->")) );
    }

}
