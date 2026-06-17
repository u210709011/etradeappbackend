package com.etiya.etradeappbackend.business.abstracts;

import com.etiya.etradeappbackend.entities.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;
import java.util.List;

/**
 * IProductService - Ürün Business Logic Interface
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public interface IProductService {

    /**
     * Yeni ürün oluştur
     * 
     * @param product ürün nesnesi
     * @return oluşturulan ürün
     */
    Product create(Product product);

    /**
     * Ürünü güncelle
     * 
     * @param productId ürün ID'si
     * @param product güncellenecek ürün verileri
     * @return güncellenmiş ürün
     */
    Product update(Long productId, Product product);

    /**
     * Ürünü sil (Soft Delete)
     * 
     * @param productId ürün ID'si
     */
    void delete(Long productId);

    /**
     * Ürün ID'sine göre getir
     * 
     * @param productId ürün ID'si
     * @return ürün nesnesi varsa Optional içinde döner
     */
    Optional<Product> getById(Long productId);

    /**
     * Ürün adına göre getir
     * 
     * @param productName ürün adı
     * @return ürün nesnesi varsa Optional içinde döner
     */
    Optional<Product> getByName(String productName);

    /**
     * Ürün koduna göre getir
     * 
     * @param productCode ürün kodu
     * @return ürün nesnesi varsa Optional içinde döner
     */
    Optional<Product> getByCode(String productCode);

    /**
     * Kategoriye göre ürünleri listele (Pagination ile)
     * 
     * @param categoryId kategori ID'si
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış ürün listesi
     */
    Page<Product> getProductsByCategory(Long categoryId, Pageable pageable);

    /**
     * Ürün adına göre ara
     * 
     * @param productName ürün adı (arama terimi)
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış arama sonuçları
     */
    Page<Product> searchByName(String productName, Pageable pageable);

    /**
     * Fiyat aralığına göre ürün ara
     * 
     * @param minPrice minimum fiyat
     * @param maxPrice maksimum fiyat
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış ürün listesi
     */
    Page<Product> searchByPriceRange(Double minPrice, Double maxPrice, Pageable pageable);

    /**
     * Markaya göre ürün ara
     * 
     * @param brand marka adı
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış ürün listesi
     */
    Page<Product> searchByBrand(String brand, Pageable pageable);

    /**
     * Rating'e göre ürün ara
     * 
     * @param minRating minimum rating
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış ürün listesi
     */
    Page<Product> searchByMinRating(Double minRating, Pageable pageable);

    /**
     * Öne çıkan ürünleri getir
     * 
     * @return öne çıkan ürünlerin listesi
     */
    List<Product> getFeaturedProducts();

    /**
     * Stok miktarını kontrol et
     * 
     * @param productId ürün ID'si
     * @param quantity sorgulanacak miktar
     * @return yeterli stok varsa true
     */
    boolean hasEnoughStock(Long productId, Integer quantity);

    /**
     * Stok azalt
     * 
     * @param productId ürün ID'si
     * @param quantity azaltılacak miktar
     */
    void decreaseStock(Long productId, Integer quantity);

    /**
     * Stok artır
     * 
     * @param productId ürün ID'si
     * @param quantity artırılacak miktar
     */
    void increaseStock(Long productId, Integer quantity);

    /**
     * Düşük stoklu ürünleri getir
     * 
     * @return düşük stoklu ürünlerin listesi
     */
    List<Product> getLowStockProducts();

    /**
     * Ürün adı ile ürün var mı kontrol et
     * 
     * @param productName ürün adı
     * @return var ise true, yoksa false
     */
    boolean existsByName(String productName);

    /**
     * Ürün kodu ile ürün var mı kontrol et
     * 
     * @param productCode ürün kodu
     * @return var ise true, yoksa false
     */
    boolean existsByCode(String productCode);

    /**
     * Ürün görüntülenme sayısını artır
     * 
     * @param productId ürün ID'si
     */
    void incrementViewCount(Long productId);
}
