package com.mycodewave.iprato.controller;


import com.mycodewave.iprato.io.AuthenticationRequest;
import com.mycodewave.iprato.io.AuthenticationResponse;
import com.mycodewave.iprato.service.AppUserDetailsService;
import com.mycodewave.iprato.util.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final AppUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    @CrossOrigin(origins = "http://localhost:5174")
    @PostMapping("/login")
    public AuthenticationResponse login(@RequestBody AuthenticationRequest request){
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        final UserDetails userDetails =  userDetailsService.loadUserByUsername(request.getEmail());
        final String JwtToken = jwtUtil.generateToken(userDetails);
        return new AuthenticationResponse(request.getEmail(), JwtToken);
    }
}
