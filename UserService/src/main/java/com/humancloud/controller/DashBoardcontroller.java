package com.humancloud.controller;

import com.humancloud.DTO.DashBoardData;
import com.humancloud.service.DashBoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashBoardcontroller {

    private final DashBoardService dashboardservice;

    @GetMapping
    public ResponseEntity<DashBoardData> getDataForDashBoard(
            @RequestHeader("X-User-Email") String email,
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role
    ) {
        System.out.println("-------------------------------------------");
        System.out.println("request is coming");
        System.out.println("X-User-Email = " + email);
        System.out.println("X-User-Id = " + userId);
        System.out.println("X-User-Role = " + role);

        return ResponseEntity.ok(dashboardservice.getAllUserInfo(email, userId, role));
    }
}