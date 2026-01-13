package com.teay.user;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UserController {
    private final UserService userService;

    public UserController (UserService userService){
        this.userService = userService;
    }

    @PostMapping(value="/users")
    @ResponseStatus(HttpStatus.CREATED)
    public String createUser(@RequestParam String name, @RequestParam String email ){
        return userService.validateEmail(name,email);
    }

    @GetMapping(value="/users/{id}")
    public ResponseEntity<Optional<User>> validateUser(@PathVariable Long id){
        return ResponseEntity.ok(userService.getById(id));
    }
}
