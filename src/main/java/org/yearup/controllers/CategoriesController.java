package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/categories")
@CrossOrigin
public class CategoriesController
{
    private final CategoryService categoryService;
    private final ProductService productService;


    @Autowired
    public CategoriesController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    // GET /categories
    @GetMapping
    @PreAuthorize("permitAll()")
    public List<Category> getAll()
    {
        // Find and Return All Categories
        return categoryService.getAllCategories();
    }

    // GET /{id}
    @GetMapping("/{id}")
    @PreAuthorize("permitAll()")
    public Category getById(@PathVariable int id)
    {
        // Get The Category By ID
        Category category = categoryService.getById(id);

        // If There is No Category That Has This ID
        if (category == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No category with id: " + id);
        }
        return category;
    }

    @GetMapping("{categoryId}/products")
    @PreAuthorize("permitAll()")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {
        // Get A List of Product By categoryId
        return productService.listByCategoryId(categoryId);
    }

    // POST Mapping Only For Admin
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        // Insert The Category and Return It With Status 201 Created
        Category added = categoryService.create(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(added);
    }

    // PUT Mapping Only For Admin
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        // update the category by id and return the updated category (200 OK)
        Category updated = categoryService.update(id, category);

        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No category with id: " + id);
        }
        return updated;
    }

    // DELETE Mapping Only For Admin
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // delete the category by id and return status 204 No Content
        if (categoryService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No category with id: " + id);
        }
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
