package com.TaskMeneceri.TapsiriqMeneceri.Service;


import com.TaskMeneceri.TapsiriqMeneceri.DTO.ProjectRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.ProjectResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.Project;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import com.TaskMeneceri.TapsiriqMeneceri.Exception.ProjectNotFoundException;
import com.TaskMeneceri.TapsiriqMeneceri.Mapper.ProjectMapper;
import com.TaskMeneceri.TapsiriqMeneceri.Repository.ProjectRepository;
import com.TaskMeneceri.TapsiriqMeneceri.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    public ProjectService(ProjectRepository projectRepository , ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    public ProjectResponseDto createProject(ProjectRequestDto dto , User owner){
        Project project = projectMapper.toProject(dto);
        project.setOwner(owner);
        return projectMapper.toResponse(projectRepository.save(project));
    }

    public ProjectResponseDto getProjectById(Long projectId , User owner){
        return projectMapper.toResponse(projectRepository.findByIdAndOwnerId(projectId , owner.getId()).orElseThrow(() -> new ProjectNotFoundException("Bele bir proyekt movcud deyil")));
    }

    public List<ProjectResponseDto> getAllProjects(User owner){
        List<Project> results = projectRepository.findAllByOwnerId(owner.getId());
        return projectMapper.toResponseList(results);
    }

    public ProjectResponseDto updateProject(Long projectId,ProjectRequestDto dto , User owner){
        Project project1 = projectRepository.findByIdAndOwnerId(projectId, owner.getId()).orElseThrow(() -> new ProjectNotFoundException("Bele bir Proyekt yoxdur"));
        project1.setProjectName(dto.getProjectName());
        project1.setDescription(dto.getProjectDescription());
        return projectMapper.toResponse(projectRepository.save(project1));
    }

    public void deleteProject(Long projectId , User owner){
        Project project1 = projectRepository.findByIdAndOwnerId(projectId, owner.getId()).orElseThrow(() -> new ProjectNotFoundException("Bele bir Proyekt yoxdur"));
        projectRepository.delete(project1);
    }

}
