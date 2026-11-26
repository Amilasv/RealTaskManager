package com.TaskMeneceri.TapsiriqMeneceri.Repository;

import com.TaskMeneceri.TapsiriqMeneceri.Entity.Project;
import com.TaskMeneceri.TapsiriqMeneceri.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Optional<Project> findByIdAndOwnerId(Long id, Long ownerId);
    List<Project> findAllByOwnerId(Long id);


}
