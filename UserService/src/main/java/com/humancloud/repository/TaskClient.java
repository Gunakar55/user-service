package com.humancloud.repository;

import com.humancloud.DTO.TaskDto;
import com.humancloud.config.FeignClientConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "TASK-SERVICE", configuration = FeignClientConfig.class)
public interface TaskClient {

    @GetMapping("/tasks/user/{userId}")
    List<TaskDto> getTasksByUserId(@PathVariable("userId") Long userId);
}