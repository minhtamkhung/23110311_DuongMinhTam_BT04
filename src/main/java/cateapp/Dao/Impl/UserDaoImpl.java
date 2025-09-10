package cateapp.Dao.Impl;

import java.util.List;

import cateapp.Config.JpaConfig;
import cateapp.Dao.UserDao;
import cateapp.Entity.User;
import jakarta.persistence.EntityManager;

public class UserDaoImpl implements UserDao {
	@Override
	public User findByUsernameAndPassword(String username, String password) {
		EntityManager em = JpaConfig.getEntityManager();
		try {
			return em
					.createQuery("SELECT u FROM User u WHERE u.username = :username AND u.password = :password",
							User.class)
					.setParameter("username", username).setParameter("password", password).getSingleResult();
		} catch (Exception e) {
			return null;
		} finally {
			em.close();
		}
	}

	@Override
	public List<User> findAll() {
		EntityManager em = JpaConfig.getEntityManager();
		try {
			return em.createQuery("SELECT u FROM User u", User.class).getResultList();
		} finally {
			em.close();
		}
	}

	@Override
	public User findById(Long id) {
		EntityManager em = JpaConfig.getEntityManager();
		try {
			return em.find(User.class, id);
		} finally {
			em.close();
		}
	}
}