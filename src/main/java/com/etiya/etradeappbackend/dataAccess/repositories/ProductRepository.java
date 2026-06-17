package com.etiya.etradeappbackend.dataAccess.repositories;

import com.etiya.etradeappbackend.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

/**
 * Product Repository - Ürün veri erişim arayüzü
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Ürün adına göre sorgula
     *
     * @param productName ürün adı
     * @return Product nesnesi varsa Optional içinde döner
     */
    Optional<Product> findByProductName(String productName);

    /**
     * Ürün koduna göre sorgula
     *
     * @param productCode ürün kodu
     * @return Product nesnesi varsa Optional içinde döner
     */
    Optional<Product> findByProductCode(String productCode);

    /**
     * Kategoriye göre aktif ürünleri sorgula (Pagination ile)
     *
     * @param categoryId kategori ID'si
     * @param pageable sayfalama parametreleri
     * @return Sayfalanmış ürün listesi
     */
    Page<Product> findByCategory_CategoryIdAndIsActiveTrue(Long categoryId, Pageable pageable);

    /**
     * Aktif ürünleri sorgula
     *
     * @return Aktif ürünlerin listesi
     */
    List<Product> findByIsActiveTrue();

    /**
     * Öne çıkan ürünleri sorgula
     *
     * @return Öne çıkan ürünlerin listesi
     */
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND p.isFeatured = true")
    List<Product> findFeaturedProducts();

    /**
     * Ürün adına göre ara (Case-insensitive)
     *
     * @param productName ürün adı (arama terimi)
     * @param pageable sayfalama parametreleri
     * @return Sayfalanmış arama sonuçları
     */
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND LOWER(p.productName) LIKE LOWER(CONCAT('%', :productName, '%'))")
    Page<Product> searchByProductName(@Param("productName") String productName, Pageable pageable);

    /**
     * Fiyat aralığına göre ürün ara
     *
     * @param minPrice minimum fiyat
     * @param maxPrice maksimum fiyat
     * @param pageable sayfalama parametreleri
     * @return Sayfalanmış ürün listesi
     */
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND p.price BETWEEN :minPrice AND :maxPrice")
    Page<Product> findByPriceRange(@Param("minPrice") Double minPrice, @Param("maxPrice") Double maxPrice, Pageable pageable);

    /**
     * Markaya göre ürün sorgula
     *
     * @param brand marka adı
     * @param pageable sayfalama parametreleri
     * @return Sayfalanmış ürün listesi
     */
    Page<Product> findByBrandAndIsActiveTrue(String brand, Pageable pageable);

    /**
     * Rating'i belirli değerden yüksek olan ürünleri sorgula
     *
     * @param minRating minimum rating
     * @param pageable sayfalama parametreleri
     * @return Sayfalanmış ürün listesi
     */
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND p.rating >= :minRating ORDER BY p.rating DESC")
    Page<Product> findByMinRating(@Param("minRating") Double minRating, Pageable pageable);

    /**
     * Stok seviyesi düşük olan ürünleri sorgula
     *
     * @return Düşük stoklu ürünlerin listesi
     */
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= p.minStockLevel AND p.isActive = true")
    List<Product> findLowStockProducts();

    /**
     * Ürün kodu ile aktif ürün var mı kontrol et
     *
     * @param productCode ürün kodu
     * @return var ise true, yoksa false
     */
    boolean existsByProductCode(String productCode);

    /**
     * Ürün adı ile aktif ürün var mı kontrol et
     *
     * @param productName ürün adı
     * @return var ise true, yoksa false
     */
    boolean existsByProductName(String productName);
}
