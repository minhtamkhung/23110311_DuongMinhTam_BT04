package cateapp.Dao.Impl;

import java.util.List;

import cateapp.Config.JpaConfig;
import cateapp.Dao.CategoryDao;
import cateapp.Entity.Category;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class CategoryDaoImpl implements CategoryDao {

    @Override
    public void create(Category category) {
        EntityManager emma = JpaConfig.getEntityManager();
        emma.getTransaction().begin();
        emma.persist(category);
        emma.getTransaction().commit();
    }

    @Override
    public void update(Category category) {
        EntityManager emma = JpaConfig.getEntityManager();
        emma.getTransaction().begin();
        emma.merge(category);
        emma.getTransaction().commit();
    }

    @Override
    public void remove(String cateid) {
        EntityManager emma = JpaConfig.getEntityManager();
        emma.getTransaction().begin();
        Category category = emma.find(Category.class, cateid);
        if (category != null) {
            emma.remove(category);
        }
        emma.getTransaction().commit();
    }

    @Override
    public Category findById(String cateid) {
        EntityManager emma = JpaConfig.getEntityManager();
        return emma.find(Category.class, cateid);
    }

    @Override
    public List<Category> findAll() {
        EntityManager emma = JpaConfig.getEntityManager();
        TypedQuery<Category> query = emma.createNamedQuery("Category.findAll", Category.class);
        return query.getResultList();
    }
    
    @Override
    public List<Category> searchByCateIdOrName(String keyword) {
        EntityManager em = JpaConfig.getEntityManager();
        String jpql = "SELECT c FROM Category c WHERE LOWER(c.nType) LIKE :keyword OR LOWER(c.name) LIKE :keyword";
        TypedQuery<Category> query = em.createQuery(jpql, Category.class);
        query.setParameter("keyword", "%" + keyword.toLowerCase() + "%");
        return query.getResultList();
    }
    @Override
    public List<Category> findByUserId(Long userId) {
        EntityManager em = JpaConfig.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Category c WHERE c.user.id = :userId", Category.class)
                .setParameter("userId", userId)
                .getResultList();
        } finally {
            em.close();
        }
    }
}