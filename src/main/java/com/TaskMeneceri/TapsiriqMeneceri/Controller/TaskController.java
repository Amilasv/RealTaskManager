package com.TaskMeneceri.TapsiriqMeneceri.Controller;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskUpdateStatusDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import com.TaskMeneceri.TapsiriqMeneceri.Security.CustomUserDetails;
import com.TaskMeneceri.TapsiriqMeneceri.Service.TaskService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("tasks")
public class TaskController {


    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/create")
    public TaskResponseDto createTask(@Valid @RequestBody TaskRequestDto dto, @AuthenticationPrincipal CustomUserDetails userDetails){
        User owner = userDetails.getUser();
        return taskService.createTask(dto , owner);
    }

    @GetMapping("/{id}")
    public TaskResponseDto getTaskById(@PathVariable Long id, @AuthenticationPrincipal CustomUserDetails userDetails){
        User owner = userDetails.getUser();
        return taskService.getTaskById(id , owner);
    }
    @GetMapping
    public List<TaskResponseDto> getAllTasks(@AuthenticationPrincipal CustomUserDetails userDetails){
        User owner = userDetails.getUser();
        return taskService.getAllTasks(owner);
    }

    @PutMapping("/update/{taskid}")
    public TaskResponseDto updateTask(@PathVariable Long taskid , @Valid @RequestBody TaskRequestDto dto , @AuthenticationPrincipal CustomUserDetails userDetails){
        User owner = userDetails.getUser();
        return taskService.updateTask(taskid , dto , owner);
    }

    @DeleteMapping("/delete/{taskid}")
    public void deleteTask(@PathVariable Long taskid ,@AuthenticationPrincipal CustomUserDetails userDetails){
        User owner = userDetails.getUser();
        taskService.deleteTask(taskid , owner);
    }

    @PatchMapping("/{taskid}/status")
    public TaskResponseDto updateStatus(@PathVariable Long taskid, @AuthenticationPrincipal CustomUserDetails userDetails , @Valid @RequestBody TaskUpdateStatusDto dto){
        User user = userDetails.getUser();
        return taskService.changeStatus(taskid , user , dto);
    }


}
