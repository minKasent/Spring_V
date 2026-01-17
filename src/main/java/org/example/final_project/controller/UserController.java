package org.example.final_project.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.final_project.dto.UserDto;
import org.example.final_project.form.UserCreateForm;
import org.example.final_project.service.UserService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@Validated
public class UserController {
    private UserService userService;

    @PostMapping("/api/v1/auth/register")
    public UserDto createUser(@RequestBody @Valid UserCreateForm userCreateForm){
        return userService.createUser(userCreateForm);
    }
}
