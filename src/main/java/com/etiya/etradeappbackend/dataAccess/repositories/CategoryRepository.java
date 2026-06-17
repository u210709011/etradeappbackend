package com.etiya.etradeappbackend.dataAccess.repositories;

import com.etiya.etradeappbackend.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

/**
 * Category Repository - Kategori veri erişim arayüzü
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /**
     * Kategori adına göre sorgula
     *
     * @param categoryName kategori adı
     * @return Category nesnesi varsa Optional içinde döner
     */
    Optional<Category> findByCategoryName(String categoryName);

    /**
     * Aktif kategorileri sorgula
     *
     * @return Aktif kategorilerin listesi
     */
    List<Category> findByIsActiveTrue();

    /**
     * Aktif kategorileri görüntüleme sırasına göre sorgula
     *
     * @return Sıralı kategori listesi
     */
    @Query("SELECT c FROM Category c WHERE c.isActive = true ORDER BY c.displayOrder ASC")
    List<Category> findAllActiveCategoriesOrderByDisplayOrder();

    /**
     * Alt kategorileri sorgula
     *
     * @param parentCategoryId parent kategorinin ID'si
     * @return Alt kategorilerin listesi
     */
    @Query("SELECT c FROM Category c WHERE c.parentCategory.categoryId = :parentCategoryId")
    List<Category> findByParentCategoryId(@Param("parentCategoryId") Long parentCategoryId);

    /**
     * Alt kategorileri (sadece aktif olanlar) sorgula
     *
     * @param parentCategoryId parent kategorinin ID'si
     * @return Aktif alt kategorilerin listesi
     */
    @Query("SELECT c FROM Category c WHERE c.parentCategory.categoryId = :parentCategoryId AND c.isActive = true")
    List<Category> findActiveSubCategories(@Param("parentCategoryId") Long parentCategoryId);

    /**
     * Kategori adı ile aktif kategori var mı kontrol et
     *
     * @param categoryName kategori adı
     * @return var ise true, yoksa false
     */
    boolean existsByCategoryName(String categoryName);

    /**
     * Ana kategorileri sorgula (parentCategoryId == null)
     *
     * @return Ana kategorilerin listesi
     */
    @Query("SELECT c FROM Category c WHERE c.parentCategory IS NULL AND c.isActive = true ORDER BY c.displayOrder ASC")
    List<Category> findAllMainCategories();
}
