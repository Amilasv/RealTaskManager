package com.TaskMeneceri.TapsiriqMeneceri.Mapper;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.ProjectResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.Project;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.Task;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class TaskMapper {

    public Task toTask(TaskRequestDto dto) {
        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());

        return task;
    }

    public TaskResponseDto toResponseDto(Task task) {

        TaskResponseDto response = new TaskResponseDto();

        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setPriority(task.getPriority());
        response.setStatus(task.getStatus());
        response.setCreatedAt(task.getCreatedAt());
        response.setDueDate(task.getDueDate());

        if (task.getProject() != null) {
            response.setProjectId(task.getProject().getId());
            response.setProjectName(task.getProject().getProjectName());
        }

        return response;
    }

    public List<TaskResponseDto> toResponseList(List<Task> tasks) {
        return tasks.stream()
                .map(this::toResponseDto)
                .toList();
    }

}
