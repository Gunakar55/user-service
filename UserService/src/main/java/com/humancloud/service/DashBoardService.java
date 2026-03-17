package com.humancloud.service;

import com.humancloud.DTO.DashBoardData;
import com.humancloud.DTO.ProjectDto;
import com.humancloud.DTO.TaskDto;
import com.humancloud.entity.Users;

import com.humancloud.repository.ProjectClient;
import com.humancloud.repository.TaskClient;
import com.humancloud.repository.Userrepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DashBoardService {

    private final Userrepo userrepo;
    private final ProjectClient projectClient;
    private final UserServiceimp service;
    private final TaskClient taskClient;

    public DashBoardData getAllUserInfo(String email, Long userId, String role) {

        Users user = userrepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Profile not found with email: " + email));

        ResponseEntity<List<ProjectDto>> projectResponse = projectClient.getProjectsByUserId(userId);
        List<ProjectDto> projects = projectResponse.getBody() != null ? projectResponse.getBody() : List.of();

        List<TaskDto> tasks = taskClient.getTasksByUserId(userId);
        if (tasks == null) {
            tasks = List.of();
        }

        DashBoardData data = new DashBoardData();
        data.setUser(service.toUserDto(user));
        data.setProjects(projects);
        data.setTasks(tasks);

        return data;
    }
}