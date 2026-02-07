package org.example.basiccrud.user.dto.users;

import lombok.Getter;
import org.example.basiccrud.user.entity.User;

@Getter
public class UserCreateResponseDto {

    private Long userId;
    private String userName;
    private Integer userAge;

    public UserCreateResponseDto(User user) {
        this.userId = user.getUserId();
        this.userName = user.getUserName();
        this.userAge = user.getUserAge();
    }
}