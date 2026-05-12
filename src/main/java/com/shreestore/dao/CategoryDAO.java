package com.shreestore.dao;

import java.util.List;
import com.shreestore.model.Category;

public interface CategoryDAO {

    List<Category> getAllCategories();

    Category getCategoryById(int id);

    Category getCategoryByName(String name);
}