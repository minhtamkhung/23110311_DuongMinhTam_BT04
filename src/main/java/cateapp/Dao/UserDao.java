package cateapp.Dao;

import java.util.List;

import cateapp.Entity.User;

public interface UserDao {
    User findByUsernameAndPassword(String username, String password);
    User findById(Long id);
    List<User> findAll();
}