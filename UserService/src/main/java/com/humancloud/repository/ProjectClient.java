package com.humancloud.repository;

import com.humancloud.DTO.ProjectDto;
import com.humancloud.config.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "PROJECT-SERVICE", configuration = FeignClientConfig.class)
public interface ProjectClient {

    @GetMapping("/projects/user/{id}")
    ResponseEntity<List<ProjectDto>> getProjectsByUserId(@PathVariable("id") Long id);

}