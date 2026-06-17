package com.etiya.etradeappbackend.api.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;

/**
 * CreateCategoryRequest - Kategori oluşturma isteği
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateCategoryRequest {

    @NotBlank(message = "Kategori adı boş olamaz")
    @JsonProperty("categoryName")
    private String categoryName;

    @JsonProperty("description")
    private String description;

    @JsonProperty("imageUrl")
    private String imageUrl;

    @JsonProperty("parentCategoryId")
    private Long parentCategoryId;

    @JsonProperty("displayOrder")
    @Min(value = 0, message = "Display order 0 veya pozitif olmalıdır")
    @Builder.Default
    private Integer displayOrder = 0;
}
