package com.example.demo.controller;

import com.example.demo.Entity.User;
import com.example.demo.constant.Role;
import com.example.demo.dto.JwtResponseDTO;
import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.RegisterRequestDTO;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequestDTO registerRequestDTO){

        if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()){
            return ResponseEntity.badRequest().body("Error: Username is already");
        }

        User user = new User();
        user.setUsername(registerRequestDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));

        user.setRole(Role.USER);

        userRepository.save(user);

        return ResponseEntity.ok("User registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequestDTO loginRequest){

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

            String role = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .orElse("USER");

        String jwt = jwtUtils.generateToken(userDetails.getUsername(),role);

        return ResponseEntity.ok(new JwtResponseDTO(jwt,userDetails.getUsername(),role));
    }

    @PostMapping("/intials")
    public ResponseEntity<String> initials(@RequestParam String word){
        String[] array = word.split(" ");
        String result = array[0].substring(0, 1).toUpperCase() +"." + array[1].substring(0, 1).toUpperCase() +".";
        return ResponseEntity.ok(result);
    }

    @PostMapping("/calculate")
    public ResponseEntity<String> calculate(@RequestParam int x){
        String result = "false";
        if(x % 3==0 || x % 5==0 ){
             result = "true";
        }
        return ResponseEntity.ok(result);
    }

    @PostMapping("/celToFah")
    public ResponseEntity<Double> celToFas(@RequestParam double x){
        double result = (x * 9/5) + 32;
        return ResponseEntity.ok(result);
    }

}

