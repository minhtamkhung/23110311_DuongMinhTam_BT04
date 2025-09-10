package cateapp.Service.Impl;

import java.util.List;

import cateapp.Dao.UserDao;
import cateapp.Dao.Impl.UserDaoImpl;
import cateapp.Entity.User;
import cateapp.Service.UserService;

public class UserServiceImpl implements UserService {
    private UserDao userDao = new UserDaoImpl();

    @Override
    public User findByUsernameAndPassword(String username, String password) {
        return userDao.findByUsernameAndPassword(username, password);
    }
    
    public User findById(Long id) {
    	return userDao.findById(id);
    }
    public List<User> findAll(){
    	return userDao.findAll();
    }
}