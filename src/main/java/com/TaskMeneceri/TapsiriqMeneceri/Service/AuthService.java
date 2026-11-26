package com.TaskMeneceri.TapsiriqMeneceri.Service;


import com.TaskMeneceri.TapsiriqMeneceri.DTO.AuthResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.UserLoginRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.Security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponseDto login(UserLoginRequestDto dto) {
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                dto.getEmail(),
                                dto.getPassword()
                        )
                );

        String token = jwtService.generateToken(authentication.getName());

        return new AuthResponseDto(token);
    }
}
