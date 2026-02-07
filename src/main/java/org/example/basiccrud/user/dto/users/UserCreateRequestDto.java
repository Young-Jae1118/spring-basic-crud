package org.example.basiccrud.user.dto.users;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class UserCreateRequestDto {

    @NotBlank
    private String userName;
    private Integer userAge;

    public UserCreateRequestDto() {
    }

    public UserCreateRequestDto(String userName, Integer age) {
        this.userName = userName;
        this.userAge = age;
    }

}
