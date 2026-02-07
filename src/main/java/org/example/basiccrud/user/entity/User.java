package org.example.basiccrud.user.entity;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "users")
@Getter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column
    private String userName;

    @Column
    private Integer userAge;

    //기본 생성자
    public User() {
    }

    //생성
    public User(String userName, Integer userAge) {
        this.userName = userName;
        this.userAge = userAge;
    }

    //수정
    public void updateUser(String name, Integer age) {
        this.userName = name;
        this.userAge = age;
    }
}
