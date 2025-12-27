package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    User addUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);
    
    void deleteUser(Long id);
    
    Page<User> getUsersWithPagination(Pageable pageable);
    
    List<User> getUsersByRole(String role);
}
