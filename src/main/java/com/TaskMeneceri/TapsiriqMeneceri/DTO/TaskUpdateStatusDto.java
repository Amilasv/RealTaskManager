package com.TaskMeneceri.TapsiriqMeneceri.DTO;

import com.TaskMeneceri.TapsiriqMeneceri.Enums.TaskStatus;
import jakarta.validation.constraints.NotNull;

public class TaskUpdateStatusDto {

    @NotNull
    private TaskStatus status;

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
