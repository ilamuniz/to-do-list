package com.ilamuniz.to_dolist.controller;

import com.ilamuniz.to_dolist.domain.model.Task;
import com.ilamuniz.to_dolist.services.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> listarTarefas() {
        return taskService.listTasks();
    }

    @GetMapping("/{id}")
    public Optional<Task> buscarTarefa(@PathVariable Long id) {
        return taskService.findTaskById(id);
    }

    @PostMapping
    public Task criarTarefa(@RequestBody Task task) {
        return taskService.createTask(task);
    }

    @PutMapping("/{id}")
    public Task atualizarTarefa(@PathVariable Long id, @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/{id}")
    public void excluirTarefa(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @PatchMapping("/{id}/completed")
    public void concluirTarefa(@PathVariable Long id) {
        taskService.completedTask(id);
    }

}
