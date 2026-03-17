package com.humancloud.controller;

import com.humancloud.DTO.AuthoDto;
import com.humancloud.DTO.UserDto;
import com.humancloud.service.UserServiceimp;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserServiceimp userimp;


    @GetMapping("/test")
    public String getData() {
        return "working ----- > my project";
    }



    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>> getBymailandpassword(@RequestBody AuthoDto dto){
        Map<String,Object> map = userimp.authenticateAndGenerateToken(dto);
        return ResponseEntity.ok(map);
    }
}
