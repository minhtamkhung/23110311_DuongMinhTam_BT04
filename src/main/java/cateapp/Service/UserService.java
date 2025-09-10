package cateapp.Service;


import java.util.List;

import cateapp.Entity.User;

public interface UserService {
    User findByUsernameAndPassword(String username, String password);
    User findById(Long id);
    List<User> findAll();
}