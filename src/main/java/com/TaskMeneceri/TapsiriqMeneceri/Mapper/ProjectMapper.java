package com.TaskMeneceri.TapsiriqMeneceri.Mapper;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.ProjectRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.ProjectResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.Project;
import com.TaskMeneceri.TapsiriqMeneceri.Repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProjectMapper {

    public Project toProject(ProjectRequestDto dto){
        Project project = new Project();
        project.setProjectName(dto.getProjectName());
        project.setDescription(dto.getProjectDescription());
        return project;
    }

    public ProjectResponseDto toResponse(Project project){
        ProjectResponseDto dto = new ProjectResponseDto();
        dto.setProjectId(project.getId());
        dto.setCreatedAt(project.getCreatedAt());
        dto.setProjectName(project.getProjectName());

        return dto;

    }

    public List<ProjectResponseDto> toResponseList(List<Project> projects) {
        return projects.stream()
                .map(this::toResponse)
                .toList();
    }

}
