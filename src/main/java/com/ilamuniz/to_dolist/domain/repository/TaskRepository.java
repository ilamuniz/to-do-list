package com.ilamuniz.to_dolist.domain.repository;

import com.ilamuniz.to_dolist.domain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
