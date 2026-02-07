package org.example.basiccrud.user.controller;

import org.example.basiccrud.user.dto.users.*;
import org.example.basiccrud.user.entity.User;
import org.example.basiccrud.user.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //create
    @PostMapping
    public UserCreateResponseDto createUser(@RequestBody UserCreateRequestDto userCreateRequestDto) {
        User user = userService.createUser(userCreateRequestDto.getUserName(), userCreateRequestDto.getUserAge());

        return new UserCreateResponseDto(user);
    }

    //read
    @GetMapping
    public List<UserReadResponseDto> getAllUsers() {
        return userService.getAllUser()
                .stream()
                .map(UserReadResponseDto::new)
                .toList();
    }

    @GetMapping("/{userId}")
    public UserReadResponseDto getUser(@PathVariable Long userId) {
        User user = userService.getUser(userId);

        return new UserReadResponseDto(user);
    }

    @PutMapping("/{userId}")
    public UserUpdateResponseDto updateUser(@PathVariable Long userId, @RequestBody UserUpdateRequestDto userUpdateRequestDto) {
        User user = userService.updateUser(userId, userUpdateRequestDto.getUserName(), userUpdateRequestDto.getUserAge());

        return new UserUpdateResponseDto(user);
    }

    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable Long userId) {
      userService.deleteUser(userId);
    }
}