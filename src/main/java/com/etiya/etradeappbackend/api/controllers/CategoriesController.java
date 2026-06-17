package com.etiya.etradeappbackend.api.controllers;

import com.etiya.etradeappbackend.api.requests.CreateCategoryRequest;
import com.etiya.etradeappbackend.api.requests.UpdateCategoryRequest;
import com.etiya.etradeappbackend.api.responses.BaseResponse;
import com.etiya.etradeappbackend.api.responses.CategoryResponse;
import com.etiya.etradeappbackend.business.abstracts.ICategoryService;
import com.etiya.etradeappbackend.entities.Category;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * CategoriesController - Kategori API endpoints
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
@Tag(name = "Category Management", description = "Kategori yönetimi API'sı")
public class CategoriesController {

    private final ICategoryService categoryService;

    @PostMapping
    @Operation(summary = "Yeni kategori oluştur")
    public ResponseEntity<BaseResponse<CategoryResponse>> create(
            @Valid @RequestBody CreateCategoryRequest request) {

        Category category = Category.builder()
                .categoryName(request.getCategoryName())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .displayOrder(request.getDisplayOrder())
                .build();

        if (request.getParentCategoryId() != null) {
            Category parentCategory = Category.builder()
                    .categoryId(request.getParentCategoryId())
                    .build();
            category.setParentCategory(parentCategory);
        }

        Category savedCategory = categoryService.create(category);
        CategoryResponse response = CategoryResponse.fromEntity(savedCategory);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BaseResponse.success(response, "Kategori başarıyla oluşturuldu", 201));
    }

    @GetMapping("/{categoryId}")
    @Operation(summary = "Kategori bilgisini getir")
    public ResponseEntity<BaseResponse<CategoryResponse>> getById(
            @PathVariable Long categoryId) {

        Category category = categoryService.getById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Kategori bulunamadi: " + categoryId));

        CategoryResponse response = CategoryResponse.fromEntity(category);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Kategori başarıyla getirildi", 200));
    }

    @PutMapping("/{categoryId}")
    @Operation(summary = "Kategoriyi güncelle")
    public ResponseEntity<BaseResponse<CategoryResponse>> update(
            @PathVariable Long categoryId,
            @Valid @RequestBody UpdateCategoryRequest request) {

        Category category = Category.builder()
                .categoryId(categoryId)
                .categoryName(request.getCategoryName())
                .description(request.getDescription())
                .imageUrl(request.getImageUrl())
                .displayOrder(request.getDisplayOrder())
                .build();

        Category updatedCategory = categoryService.update(categoryId, category);
        CategoryResponse response = CategoryResponse.fromEntity(updatedCategory);

        return ResponseEntity.ok(
                BaseResponse.success(response, "Kategori başarıyla güncellendi", 200));
    }

    @DeleteMapping("/{categoryId}")
    @Operation(summary = "Kategoriyi sil")
    public ResponseEntity<BaseResponse<String>> delete(
            @PathVariable Long categoryId) {

        categoryService.delete(categoryId);

        return ResponseEntity.ok(
                BaseResponse.success("Kategori başarıyla silindi", 200));
    }

    @GetMapping
    @Operation(summary = "Tüm aktif kategorileri getir")
    public ResponseEntity<BaseResponse<List<CategoryResponse>>> getAllActive() {

        List<Category> categories = categoryService.getAllActiveCategories();
        List<CategoryResponse> responses = categories.stream()
                .map(CategoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Kategoriler başarıyla getirildi", 200));
    }

    @GetMapping("/main")
    @Operation(summary = "Ana kategorileri getir")
    public ResponseEntity<BaseResponse<List<CategoryResponse>>> getMainCategories() {

        List<Category> categories = categoryService.getAllMainCategories();
        List<CategoryResponse> responses = categories.stream()
                .map(CategoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Ana kategoriler başarıyla getirildi", 200));
    }

    @GetMapping("/{categoryId}/subcategories")
    @Operation(summary = "Kategori altcategorilerini getir")
    public ResponseEntity<BaseResponse<List<CategoryResponse>>> getSubCategories(
            @PathVariable Long categoryId) {

        List<Category> categories = categoryService.getSubCategories(categoryId);
        List<CategoryResponse> responses = categories.stream()
                .map(CategoryResponse::fromEntity)
                .collect(Collectors.toList());

        return ResponseEntity.ok(
                BaseResponse.success(responses, "Altcategoriler başarıyla getirildi", 200));
    }
}
