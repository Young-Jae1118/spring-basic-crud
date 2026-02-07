package org.example.basiccrud.user.dto.users;

import lombok.Getter;
import org.example.basiccrud.user.entity.User;

@Getter
public class UserDeleteResponseDto {
    private Long userId;
    private String userName;
    private Integer userAge;

    public UserDeleteResponseDto(User user) {
        this.userId = user.getUserId();
        this.userName = user.getUserName();
        this.userAge = user.getUserAge();
    }
}
