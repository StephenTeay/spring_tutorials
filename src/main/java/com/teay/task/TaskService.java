package com.teay.task;

import com.teay.user.User;
import com.teay.user.UserNotFoundException;
import com.teay.user.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository){
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public Task createTask ( TaskRequest request ){
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new UserNotFoundException("User with id: "+request.getUserId() + " doesn't exist"));

        Task task = new Task(request.getTitle(),user);
        task.setStatus(Status.PENDING);
        task.setDescription(request.getDescription());

        return taskRepository.save(task);
    }

    public List<Task> findAllUserTask (Long userId){
        if(!userRepository.existsById(userId)){
            throw new UserNotFoundException("User with id: "+userId + " doesn't exist");
        }
            return taskRepository.findByUserId(userId);

    }

    public Task updateTask(Long taskId){
        Task task = taskRepository.findById(taskId).orElseThrow(TaskNotFoundException::new);
        task.setStatus(Status.COMPLETED);
        return taskRepository.save(task);
    }


    public ResponseEntity deleteTask(Long id){
        Task task = taskRepository.findById(id).orElseThrow(TaskNotFoundException::new);
        taskRepository.delete(task);
        return ResponseEntity.ok("Task Successfully deleted");
    }

}
