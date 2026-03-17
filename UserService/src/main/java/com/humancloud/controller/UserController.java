package com.humancloud.controller;

import com.humancloud.DTO.UserDto;
import com.humancloud.service.UserServiceimp;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserServiceimp userimp;

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        UserDto user = userimp.getUserById(id);
        return ResponseEntity.ok(user);
    }
    @GetMapping("/getall")
    public ResponseEntity<List<UserDto>> getAllUsers() {
       List<UserDto> user=  userimp.getAllUsers();
        return ResponseEntity.ok(user);
    }
    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody UserDto dto){
        System.out.println("------------------------------------------------------------"+dto);
        UserDto user = userimp.registerUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto dto) {
        System.out.println("UUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUU");
        System.out.println(dto);

        UserDto updatedUser = userimp.updateUser(id, dto);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        userimp.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> getUsersByIds(@RequestParam List<Long> ids) {
        System.out.println(ids+"=iiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiii");
        List<UserDto> users = userimp.getUsersByIds(ids);
        System.out.println(users+"UUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUUU");
        return ResponseEntity.ok(users);
    }

    @GetMapping("/search")
    public ResponseEntity<UserDto> searchUserByEmail(@RequestParam String email) {
        System.out.println(email+"---------------------------------------------------");
        UserDto user = userimp.searchUserByEmail(email);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}/inactive")
    public ResponseEntity<Map<String, String>> deactivateUser(@PathVariable Long id) {
        userimp.deactivateUser(id);
        return ResponseEntity.ok(Map.of("message", "User set to inactive successfully"));
    }
    @PutMapping("/{id}/active")
    public ResponseEntity<Map<String, String>> activateUser(@PathVariable Long id) {
        userimp.activateUser(id);
        return ResponseEntity.ok(Map.of("message", "User activated successfully"));
    }
}