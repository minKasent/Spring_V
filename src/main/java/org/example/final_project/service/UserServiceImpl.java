package org.example.final_project.service;

import lombok.AllArgsConstructor;
import org.example.final_project.dto.UserDto;
import org.example.final_project.entity.User;
import org.example.final_project.form.UserCreateForm;
import org.example.final_project.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService, UserDetailsService {
    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private ModelMapper modelMapper;
    @Override
    public UserDto createUser(UserCreateForm userCreateFormForm){
        var user = modelMapper.map(userCreateFormForm, User.class);
        var encodedPassword = passwordEncoder.encode(userCreateFormForm.getPassword());
        user.setPassword(encodedPassword);
        var savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        var user = userRepository.findByUsernameOrEmail(username, username);
        if (user == null){
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
        var role = user.getRole();
        var authorities = AuthorityUtils.createAuthorityList(role.name());
        return new org.springframework.security.core.userdetails.User(user.getUsername(),user.getPassword(),authorities);
    }
}
