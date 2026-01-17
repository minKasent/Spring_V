package org.example.final_project.service;

import org.example.final_project.dto.UserDto;
import org.example.final_project.form.UserCreateForm;

public interface UserService {
    UserDto createUser(UserCreateForm userCreateFormForm);
}
