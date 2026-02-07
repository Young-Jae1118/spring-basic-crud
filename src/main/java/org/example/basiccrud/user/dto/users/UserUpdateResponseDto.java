package org.example.basiccrud.user.dto.users;

import org.example.basiccrud.user.entity.User;

public class UserUpdateResponseDto {
    private Long userId;
    private String userName;
    private Integer userAge;

    public UserUpdateResponseDto(User user) {
        this.userId = user.getUserId();
        this.userName = user.getUserName();
        this.userAge = user.getUserAge();
    }
}
