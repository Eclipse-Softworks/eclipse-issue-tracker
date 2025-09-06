package com.eclipse.issuetracker.service;

import com.eclipse.issuetracker.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id, User userDetails);
    void deleteUser(Long id);
    Optional<User> findByUsername(String username); // Change return type to Optional
}