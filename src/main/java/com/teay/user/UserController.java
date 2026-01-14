package com.teay.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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

    @Operation(summary = "Create User")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User Created Successfully")
    })
    @PostMapping(value="/users")
    @ResponseStatus(HttpStatus.CREATED)
    public String createUser(@RequestParam String name, @RequestParam String email ){
        return userService.validateEmail(name,email);
    }
    @Operation(summary = "Fetch User")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User Fetched Successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @GetMapping(value="/users/{id}")
    public ResponseEntity<Optional<User>> validateUser(@PathVariable Long id){
        return ResponseEntity.ok(userService.getById(id));
    }
}
