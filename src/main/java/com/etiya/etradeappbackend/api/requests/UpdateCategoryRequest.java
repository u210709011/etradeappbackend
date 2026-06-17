package com.etiya.etradeappbackend.api.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * UpdateCategoryRequest - Kategori güncelleme request DTO
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateCategoryRequest {

    @NotBlank(message = "Kategori adı boş olamaz")
    @Size(min = 2, max = 100, message = "Kategori adı 2-100 karakter arasında olmalıdır")
    private String categoryName;

    private String description;
    private String imageUrl;
    private Integer displayOrder;
}
