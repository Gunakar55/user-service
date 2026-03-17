package com.humancloud.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectDto {

    private Long id;
    private String name;
    private String description;
    private String client;
    private String budget;
    private Long userid;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
