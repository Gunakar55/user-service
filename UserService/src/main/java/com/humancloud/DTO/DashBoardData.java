package com.humancloud.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DashBoardData {

    private UserDto user;
    private List<ProjectDto>   projects;
    private List<TaskDto>  tasks;

}
