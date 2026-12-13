package com.hackerearth.fullstack.backend.controller;

import com.hackerearth.fullstack.backend.dto.request.LoginRequest;
import com.hackerearth.fullstack.backend.dto.request.SignupRequest;
import com.hackerearth.fullstack.backend.dto.response.JwtResponse;
import com.hackerearth.fullstack.backend.exception.CustomException;
import com.hackerearth.fullstack.backend.model.User;
import com.hackerearth.fullstack.backend.repository.UserRepository;
import com.hackerearth.fullstack.backend.security.jwt.JwtUtils;
import com.hackerearth.fullstack.backend.security.services.UserDetailsImpl;
import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    @Autowired
    UserRepository userRepository;

    /*
    403 for Invalid Credentials
    200 for Successful Login
     */

    @PostMapping("/signin")
    public ResponseEntity<?> authenticateUser(@RequestBody LoginRequest loginRequest) throws Exception {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        } catch (Exception e) {
            throw new CustomException("Invalid Credentials", HttpStatus.FORBIDDEN.value());
        }
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateJwtToken(authentication);
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return ResponseEntity.ok().body(new JwtResponse(jwt, userDetails.getId(), userDetails.getUsername(), userDetails.getEmailId()));
    }

    /*
    406 for password does not match
    411 for password too short
    408 for invalid email
    409 for invalid username
    410 for conflicting usernames
    200 for success
     */

    @PostMapping("/signup")
    public ResponseEntity<?> registerUser(@RequestBody SignupRequest signUpRequest) throws Exception {

        if (signUpRequest.getPassword() == null ||
                signUpRequest.getConfirmPassword() == null ||
                !signUpRequest.getPassword().equals(signUpRequest.getConfirmPassword())) {
            throw new CustomException("Passwords does not match", 406);
        }
        if (signUpRequest.getPassword().length() < 6) {
            throw new CustomException("Password is too short", 411);
        }
        if (signUpRequest.getEmailId() == null ||
                !EmailValidator.getInstance(true).isValid(signUpRequest.getEmailId())) {
            throw new CustomException("Invalid Email Address", 408);
        }
        if (signUpRequest.getUsername() == null ||
                signUpRequest.getUsername().length() == 0) {
            throw new CustomException("Invalid Username", 409);
        }
        if (userRepository.findByUserName(signUpRequest.getUsername()) != null) {
            throw new CustomException("User with the same username already exists", 410);
        }
        User user = new User();
        user.setEmail(signUpRequest.getEmailId());
        user.setPassword(encoder.encode(signUpRequest.getPassword()));
        user.setUserName(signUpRequest.getUsername());
        return ResponseEntity.ok().body(userRepository.save(user));
    }

}
