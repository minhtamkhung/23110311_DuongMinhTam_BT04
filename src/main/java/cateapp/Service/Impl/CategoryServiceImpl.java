package cateapp.Service.Impl;

import java.util.List;

import cateapp.Dao.CategoryDao;
import cateapp.Dao.Impl.CategoryDaoImpl;
import cateapp.Entity.Category;
import cateapp.Service.CategoryService;

public class CategoryServiceImpl implements CategoryService {
    CategoryDao cateDao = new CategoryDaoImpl();

    @Override
    public void create(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
        cateDao.create(category);
    }

    @Override
    public void update(Category category) {
        if (category == null || category.getCateid() == null) {
            throw new IllegalArgumentException("Category or its ID cannot be null");
        }
        cateDao.update(category);
    }

    @Override
    public void remove(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Category ID cannot be null or empty");
        }
        cateDao.remove(id);
    }

    @Override
    public Category findById(String nType) {
        if (nType == null || nType.isEmpty()) {
            throw new IllegalArgumentException("Category ID cannot be null or empty");
        }
        return cateDao.findById(nType);
    }
    
    @Override
    public List<Category> findByUserId(Long userId) {
        return cateDao.findByUserId(userId);
    }

    @Override
    public List<Category> findAll() {
        return cateDao.findAll();
    }
    
    @Override
    public List<Category> searchByCateIdOrName(String keyword) {
        return cateDao.searchByCateIdOrName(keyword);
    }
    
}