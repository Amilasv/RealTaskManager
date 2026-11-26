package com.TaskMeneceri.TapsiriqMeneceri.Repository;

import com.TaskMeneceri.TapsiriqMeneceri.Entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Optional<Task> findByIdAndOwnerId(Long id, Long ownerId);

    List<Task> findAllByOwnerId(Long ownerId);

}
