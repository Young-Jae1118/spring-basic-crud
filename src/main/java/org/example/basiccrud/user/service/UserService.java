package org.example.basiccrud.user.service;

import org.example.basiccrud.user.entity.User;
import org.example.basiccrud.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //Create
    public User createUser(String name, Integer age) {
        User user = new User(name, age);
        return userRepository.save(user);
    }

    //Read
    @Transactional(readOnly = true)
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 유저입니다. id=" + userId));
    }

    //Update
    public User updateUser(Long userId, String name, Integer age) {
      User user = getUser(userId);
      user.updateUser(name, age);
      return user;
    }

    //delete
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

}
