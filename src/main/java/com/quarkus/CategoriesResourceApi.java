package com.quarkus;

import com.quarkus.openapi.CategoriesResource;
import com.quarkus.openapi.beans.Category;
import jakarta.ws.rs.core.Response;

import java.util.List;

public class CategoriesResourceApi implements CategoriesResource {


    @Override
    public List<Category> getAllCategories() {
        return List.of();
    }

    @Override
    public Category createNewCategory(Category data) {
        return null;
    }

    @Override
    public Category getCategoryByID(long categoryId) {
        return null;
    }

    @Override
    public Category updateCategoryByID(long categoryId, Category data) {
        return null;
    }

    @Override
    public void deleteCategoryByID(long categoryId) {

    }
}
