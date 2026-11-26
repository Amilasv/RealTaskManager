package com.TaskMeneceri.TapsiriqMeneceri.DTO;

import com.TaskMeneceri.TapsiriqMeneceri.Enums.TaskPriority;
import com.TaskMeneceri.TapsiriqMeneceri.Enums.TaskStatus;

import java.time.LocalDateTime;

public class TaskResponseDto {

    private Long Id;
    private String Name;
    private String Description;
    private TaskStatus Status;
    private TaskPriority Priority;
    private LocalDateTime CreatedAt;

    public Long getId() {
        return Id;
    }

    public String getName() {
        return Name;
    }

    public String getDescription() {
        return Description;
    }

    public TaskStatus getStatus() {
        return Status;
    }

    public TaskPriority getPriority() {
        return Priority;
    }

    public LocalDateTime getCreatedAt() {
        return CreatedAt;
    }

    public void setId(Long id) {
        Id = id;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public void setStatus(TaskStatus status) {
        Status = status;
    }

    public void setPriority(TaskPriority priority) {
        Priority = priority;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        CreatedAt = createdAt;
    }
}
