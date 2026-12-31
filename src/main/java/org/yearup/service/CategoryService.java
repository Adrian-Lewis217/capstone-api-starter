package org.yearup.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategories()
    {
        // Get all categories
        return categoryRepository.findAll();
    }

    public Category getById(int categoryId)
    {
        // Get Category By ID or Throw Not Found Status Code
        return categoryRepository.findById(categoryId).orElse(null);
    }

    public Category create(Category category)
    {
        // Create a new category
        category.setCategoryId(0);
        return categoryRepository.save(category);
    }

    public Category update(int categoryId, Category category)
    {
        // Find the category by its ID or throw Not Found status code
        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "There is no Category with ID " + categoryId));

        // Update the Category Information
        existing.setName(category.getName());
        existing.setDescription(category.getDescription());

        // Save and Return the Updated Category
        return categoryRepository.save(existing);
    }

    public void delete(int categoryId)
    {
        // Delete the Category by its ID
        categoryRepository.deleteById(categoryId);
    }
}
