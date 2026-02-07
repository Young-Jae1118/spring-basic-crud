package org.example.basiccrud.user.repository;

import org.example.basiccrud.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
