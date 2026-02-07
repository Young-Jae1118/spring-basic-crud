package org.example.basiccrud.user.dto.users;

import lombok.Getter;
import org.example.basiccrud.user.entity.User;

@Getter
public class UserReadResponseDto {
    private Long userId;
    private String userName;
    private Integer userAge;

    public UserReadResponseDto(User user) {
        this.userId = user.getUserId();
        this.userName = user.getUserName();
        this.userAge = user.getUserAge();
    }
}
