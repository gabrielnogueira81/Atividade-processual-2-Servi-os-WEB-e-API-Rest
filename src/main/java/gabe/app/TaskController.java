package gabe.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    // Note: Assumindo que TaskRepository.java e Task.java existem no gabe.app
    @Autowired
    private TaskRepository taskRepository;

    // 1. GET: Retorna todas as tarefas
    @GetMapping 
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // 2. POST: Cria uma nova tarefa
    @PostMapping 
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task savedTask = taskRepository.save(task);
        return ResponseEntity.status(201).body(savedTask); // 201 Created
    }

    // 3. PUT: Atualiza uma tarefa existente
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task taskDetails) {
        return taskRepository.findById(id)
            .map(task -> {
                task.setTitle(taskDetails.getTitle());
                task.setDescription(taskDetails.getDescription());
                task.setCompleted(taskDetails.isCompleted());
                Task updatedTask = taskRepository.save(task);
                return ResponseEntity.ok(updatedTask);
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 4. DELETE: Exclui uma tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        return taskRepository.findById(id)
            .map(task -> {
                taskRepository.delete(task);
                return ResponseEntity.ok().build();
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }
}