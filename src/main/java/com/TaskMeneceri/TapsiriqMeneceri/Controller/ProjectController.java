package com.TaskMeneceri.TapsiriqMeneceri.Controller;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.ProjectRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.ProjectResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import com.TaskMeneceri.TapsiriqMeneceri.Security.CustomUserDetails;
import com.TaskMeneceri.TapsiriqMeneceri.Service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;


    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }


    @PostMapping
    public ProjectResponseDto createProject(@Valid @RequestBody ProjectRequestDto dto , @AuthenticationPrincipal CustomUserDetails user){
        User owner = user.getUser();
        return projectService.createProject(dto , owner);
    }

    @GetMapping("/{id}")
    public ProjectResponseDto getProjectById(@PathVariable Long id, @AuthenticationPrincipal CustomUserDetails user){
        User owner = user.getUser();
        return projectService.getProjectById(id , owner);
    }

    @PutMapping("/updateproject/{id}")
    public ProjectResponseDto updateProject(@PathVariable Long id, @Valid @RequestBody ProjectRequestDto dto, @AuthenticationPrincipal CustomUserDetails user){
            User user1 = user.getUser();
            return projectService.updateProject(id , dto , user1);
    }

    @DeleteMapping("/deleteproject/{id}")
    public void deleteProject(@PathVariable Long id, @AuthenticationPrincipal CustomUserDetails userDetails){
        User user = userDetails.getUser();
        projectService.deleteProject(id , user);
    }

    @GetMapping
    public List<ProjectResponseDto> getAllProjects(@AuthenticationPrincipal CustomUserDetails userDetails){
        User user = userDetails.getUser();;
        return projectService.getAllProjects(user);
    }

}
