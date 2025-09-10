package cateapp.Service;

import java.util.List;

import cateapp.Entity.Category;

public interface CategoryService {
    void create(Category category);
    void update(Category category);
    void remove(String id);
    Category findById(String id);
    List<Category> findAll();
    List<Category> searchByCateIdOrName(String keyword);
    List<Category> findByUserId(Long userId);

}