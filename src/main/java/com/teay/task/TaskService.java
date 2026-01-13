package com.teay.task;

import com.teay.user.User;
import com.teay.user.UserNotFoundException;
import com.teay.user.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

}
