package com.etiya.etradeappbackend.business.abstracts;

import com.etiya.etradeappbackend.entities.Category;
import java.util.Optional;
import java.util.List;

/**
 * ICategoryService - Kategori Business Logic Interface
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public interface ICategoryService {

    /**
     * Yeni kategori oluştur
     * 
     * @param category kategori nesnesi
     * @return oluşturulan kategori
     */
    Category create(Category category);

    /**
     * Kategoriyi güncelle
     * 
     * @param categoryId kategori ID'si
     * @param category güncellenecek kategori verileri
     * @return güncellenmiş kategori
     */
    Category update(Long categoryId, Category category);

    /**
     * Kategoriye göre sil (Soft Delete)
     * 
     * @param categoryId kategori ID'si
     */
    void delete(Long categoryId);

    /**
     * Kategori ID'sine göre getir
     * 
     * @param categoryId kategori ID'si
     * @return kategori nesnesi varsa Optional içinde döner
     */
    Optional<Category> getById(Long categoryId);

    /**
     * Kategori adına göre getir
     * 
     * @param categoryName kategori adı
     * @return kategori nesnesi varsa Optional içinde döner
     */
    Optional<Category> getByName(String categoryName);

    /**
     * Tüm aktif kategorileri getir (görüntüleme sırasına göre sıralanmış)
     * 
     * @return aktif kategori listesi
     */
    List<Category> getAllActiveCategories();

    /**
     * Tüm ana kategorileri getir
     * 
     * @return ana kategori listesi
     */
    List<Category> getAllMainCategories();

    /**
     * Alt kategorileri getir
     * 
     * @param parentCategoryId parent kategori ID'si
     * @return alt kategori listesi
     */
    List<Category> getSubCategories(Long parentCategoryId);

    /**
     * Kategori adı ile kategori var mı kontrol et
     * 
     * @param categoryName kategori adı
     * @return var ise true, yoksa false
     */
    boolean existsByName(String categoryName);
}
