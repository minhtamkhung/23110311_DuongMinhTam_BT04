package cateapp.Dao;

import jakarta.persistence.EntityManager;
import java.util.List;

import cateapp.Entity.Category;

public interface CategoryDao {
    void create(Category category);
    void update(Category category);
    void remove(String cateid);
    Category findById(String cateid);
    List<Category> findAll();
    List<Category> searchByCateIdOrName(String keyword);
    List<Category> findByUserId(Long userId);

}
