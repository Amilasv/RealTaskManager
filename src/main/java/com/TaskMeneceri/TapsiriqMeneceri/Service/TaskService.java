package com.TaskMeneceri.TapsiriqMeneceri.Service;

import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskRequestDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskResponseDto;
import com.TaskMeneceri.TapsiriqMeneceri.DTO.TaskUpdateStatusDto;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.Project;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.Task;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import com.TaskMeneceri.TapsiriqMeneceri.Enums.TaskStatus;
import com.TaskMeneceri.TapsiriqMeneceri.Exception.ProjectNotFoundException;
import com.TaskMeneceri.TapsiriqMeneceri.Exception.TaskNotFoundException;
import com.TaskMeneceri.TapsiriqMeneceri.Mapper.TaskMapper;
import com.TaskMeneceri.TapsiriqMeneceri.Repository.ProjectRepository;
import com.TaskMeneceri.TapsiriqMeneceri.Repository.TaskRepository;
import com.TaskMeneceri.TapsiriqMeneceri.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.taskMapper = taskMapper;
    }

    public TaskResponseDto createTask(TaskRequestDto dto, User owner) {
        Task task = taskMapper.toTask(dto);
        task.setOwner(owner);
        task.setStatus(TaskStatus.TODO);
        if (dto.getProjectId() != null) {
            Project project = projectRepository
                    .findByIdAndOwnerId(dto.getProjectId() , owner.getId())
                    .orElseThrow(() ->
                            new ProjectNotFoundException("Project tapilmadi"));

            task.setProject(project);
        }

        return taskMapper.toResponseDto(taskRepository.save(task));
    }

    public TaskResponseDto getTaskById(Long taskId, User owner) {

        return taskMapper.toResponseDto(taskRepository.findByIdAndOwnerId(taskId, owner.getId())
                .orElseThrow(() ->
                        new TaskNotFoundException("Task tapilmadi")));
    }

    public List<TaskResponseDto> getAllTasks(User owner) {
        return taskMapper.toResponseList(taskRepository.findAllByOwnerId(owner.getId()));
    }

    public TaskResponseDto updateTask(Long taskId, TaskRequestDto dto, User owner) {

        Task task = taskRepository
                .findByIdAndOwnerId(taskId, owner.getId())
                .orElseThrow(() ->
                        new TaskNotFoundException("Task tapilmadi"));
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());

        if (dto.getProjectId() != null) {
            Project project = projectRepository
                    .findByIdAndOwnerId(dto.getProjectId(), owner.getId())
                    .orElseThrow(() ->
                            new ProjectNotFoundException("Project tapilmadi"));

            task.setProject(project);
        } else {
            task.setProject(null);
        }

        return taskMapper.toResponseDto(taskRepository.save(task));
    }

    public void deleteTask(Long taskId, User owner) {

        Task task = taskRepository
                .findByIdAndOwnerId(taskId, owner.getId())
                .orElseThrow(() ->
                        new TaskNotFoundException("Task tapilmadi"));

        taskRepository.delete(task);
    }

        public TaskResponseDto changeStatus(Long taskid , User owner , TaskUpdateStatusDto status)  {
            Task task = taskRepository.findByIdAndOwnerId(taskid , owner.getId()).orElseThrow(() -> new TaskNotFoundException("Bele bir task yoxdur"));
            task.setStatus(status.getStatus());
            return taskMapper.toResponseDto(taskRepository.save(task));
        }

}
