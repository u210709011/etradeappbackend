package com.etiya.etradeappbackend.business.concretes;

import com.etiya.etradeappbackend.business.abstracts.ICategoryService;
import com.etiya.etradeappbackend.dataAccess.repositories.CategoryRepository;
import com.etiya.etradeappbackend.entities.Category;
import com.etiya.etradeappbackend.exceptions.BusinessException;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

/**
 * CategoryManager - Kategori Business Logic Implementation
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryManager implements ICategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public Category create(Category category) {
        log.info("Kategori oluşturuluyor: {}", category.getCategoryName());

        if (categoryRepository.existsByCategoryName(category.getCategoryName())) {
            throw new BusinessException("Bu kategori adı zaten kullanılıyor");
        }

        // Parent kategori kontrolü
        if (category.getParentCategory() != null) {
            Category parentCategory = categoryRepository.findById(category.getParentCategory().getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Parent kategori bulunamadı"));

            // Kendisinin parent'ı olamama kontrolü
            if (parentCategory.getCategoryId().equals(category.getCategoryId())) {
                throw new BusinessException("Bir kategori kendisinin parent'ı olamaz");
            }

            category.setParentCategory(parentCategory);
        }

        category.setIsActive(true);
        Category savedCategory = categoryRepository.save(category);
        log.info("Kategori başarıyla oluşturuldu: {} (ID: {})", savedCategory.getCategoryName(), savedCategory.getCategoryId());

        return savedCategory;
    }

    @Override
    @Transactional
    public Category update(Long categoryId, Category category) {
        log.info("Kategori güncelleniyor: {}", categoryId);

        Category existingCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Kategori bulunamadı: " + categoryId));

        if (!existingCategory.getCategoryName().equals(category.getCategoryName()) &&
            categoryRepository.existsByCategoryName(category.getCategoryName())) {
            throw new BusinessException("Bu kategori adı zaten kullanılıyor");
        }

        existingCategory.setCategoryName(category.getCategoryName());
        existingCategory.setDescription(category.getDescription());
        existingCategory.setImageUrl(category.getImageUrl());
        existingCategory.setDisplayOrder(category.getDisplayOrder());

        Category updatedCategory = categoryRepository.save(existingCategory);
        log.info("Kategori başarıyla güncellendi: {}", categoryId);

        return updatedCategory;
    }

    @Override
    @Transactional
    public void delete(Long categoryId) {
        log.info("Kategori siliniyor: {}", categoryId);

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Kategori bulunamadı: " + categoryId));

        // Kategoriye ait ürün kontrolü
        if (category.getProducts() != null && !category.getProducts().isEmpty()) {
            log.warn("Kategori {} silinmek isteniyor, ama ürünleri var", categoryId);
            // Ürünler soft delete yapılacağı için, burada sadece kategoriyi pasif yapıyoruz
        }

        category.setIsActive(false);
        category.setDeletedDate(LocalDateTime.now());

        categoryRepository.save(category);
        log.info("Kategori başarıyla silindi: {}", categoryId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Category> getById(Long categoryId) {
        return categoryRepository.findById(categoryId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Category> getByName(String categoryName) {
        return categoryRepository.findByCategoryName(categoryName);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getAllActiveCategories() {
        return categoryRepository.findAllActiveCategoriesOrderByDisplayOrder();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getAllMainCategories() {
        return categoryRepository.findAllMainCategories();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Category> getSubCategories(Long parentCategoryId) {
        return categoryRepository.findActiveSubCategories(parentCategoryId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByName(String categoryName) {
        return categoryRepository.existsByCategoryName(categoryName);
    }
}
