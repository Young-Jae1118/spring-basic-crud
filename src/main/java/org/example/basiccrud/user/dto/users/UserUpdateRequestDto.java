package org.example.basiccrud.user.dto.users;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class UserUpdateRequestDto {

    @NotBlank
    private String userName;
    private Integer userAge;

    public UserUpdateRequestDto() {
    }

    public UserUpdateRequestDto(String name, Integer age) {
        this.userName = name;
        this.userAge = age;
    }
}
