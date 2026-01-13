package com.teay.user;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String validateEmail(String name, String email) {
        if (!(email.contains("@") && email.contains(".com"))) {
            return "The email is not valid ";
        } else {
            User newUser = new User();
            newUser.setEmail(email);
            newUser.setName(name);
            userRepository.save(newUser);
            return newUser.getName() + " saved successfully";
        }
    }

    public Optional<User> getById(Long id) {
        Optional <User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            return userRepository.findById(id);
        }
        else{
            return Optional.ofNullable(userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User with id: "+id + " doesn't exist")));
        }

    }
}
