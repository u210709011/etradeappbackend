package com.etiya.etradeappbackend.business.concretes;

import com.etiya.etradeappbackend.business.abstracts.IProductService;
import com.etiya.etradeappbackend.dataAccess.repositories.ProductRepository;
import com.etiya.etradeappbackend.dataAccess.repositories.CategoryRepository;
import com.etiya.etradeappbackend.entities.Product;
import com.etiya.etradeappbackend.entities.Category;
import com.etiya.etradeappbackend.exceptions.BusinessException;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

/**
 * ProductManager - Ürün Business Logic Implementation
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ProductManager implements IProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public Product create(Product product) {
        log.info("Ürün oluşturuluyor: {}", product.getProductName());

        // Ürün adı kontrol
        if (productRepository.existsByProductName(product.getProductName())) {
            throw new BusinessException("Bu ürün adı zaten kullanılıyor");
        }

        // Ürün kodu kontrol
        if (productRepository.existsByProductCode(product.getProductCode())) {
            throw new BusinessException("Bu ürün kodu zaten kullanılıyor");
        }

        // Kategori kontrolü
        if (product.getCategory() == null || product.getCategory().getCategoryId() == null) {
            throw new BusinessException("Ürün mutlaka bir kategoriye ait olmalıdır");
        }

        Category category = categoryRepository.findById(product.getCategory().getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Kategori bulunamadı"));

        // Fiyat kontrolü
        if (product.getPrice() == null || product.getPrice() <= 0) {
            throw new BusinessException("Ürün fiyatı 0'dan büyük olmalıdır");
        }

        // İndirimli fiyat kontrolü
        if (product.getDiscountPrice() != null && (product.getDiscountPrice() < 0 || product.getDiscountPrice() > product.getPrice())) {
            throw new BusinessException("İndirimli fiyat 0 ile normal fiyat arasında olmalıdır");
        }

        product.setCategory(category);
        product.setIsActive(true);
        product.setRating(0.0);
        product.setReviewCount(0);
        product.setViewCount(0);
        product.setIsFeatured(false);
        product.setStockQuantity(product.getStockQuantity() != null ? product.getStockQuantity() : 0);
        product.setMinStockLevel(product.getMinStockLevel() != null ? product.getMinStockLevel() : 0);

        Product savedProduct = productRepository.save(product);
        log.info("Ürün başarıyla oluşturuldu: {} (ID: {})", savedProduct.getProductName(), savedProduct.getProductId());

        return savedProduct;
    }

    @Override
    @Transactional
    public Product update(Long productId, Product product) {
        log.info("Ürün güncelleniyor: {}", productId);

        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productId));

        if (!existingProduct.getProductName().equals(product.getProductName()) &&
            productRepository.existsByProductName(product.getProductName())) {
            throw new BusinessException("Bu ürün adı zaten kullanılıyor");
        }

        if (!existingProduct.getProductCode().equals(product.getProductCode()) &&
            productRepository.existsByProductCode(product.getProductCode())) {
            throw new BusinessException("Bu ürün kodu zaten kullanılıyor");
        }

        existingProduct.setProductName(product.getProductName());
        existingProduct.setProductCode(product.getProductCode());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDiscountPrice(product.getDiscountPrice());
        existingProduct.setImageUrl(product.getImageUrl());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setStockQuantity(product.getStockQuantity());
        existingProduct.setMinStockLevel(product.getMinStockLevel());

        Product updatedProduct = productRepository.save(existingProduct);
        log.info("Ürün başarıyla güncellendi: {}", productId);

        return updatedProduct;
    }

    @Override
    @Transactional
    public void delete(Long productId) {
        log.info("Ürün siliniyor: {}", productId);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productId));

        product.setIsActive(false);
        product.setDeletedDate(LocalDateTime.now());

        productRepository.save(product);
        log.info("Ürün başarıyla silindi: {}", productId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getById(Long productId) {
        return productRepository.findById(productId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getByName(String productName) {
        return productRepository.findByProductName(productName);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getByCode(String productCode) {
        return productRepository.findByProductCode(productCode);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategory_CategoryIdAndIsActiveTrue(categoryId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> searchByName(String productName, Pageable pageable) {
        return productRepository.searchByProductName(productName, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> searchByPriceRange(Double minPrice, Double maxPrice, Pageable pageable) {
        return productRepository.findByPriceRange(minPrice, maxPrice, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> searchByBrand(String brand, Pageable pageable) {
        return productRepository.findByBrandAndIsActiveTrue(brand, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Product> searchByMinRating(Double minRating, Pageable pageable) {
        return productRepository.findByMinRating(minRating, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getFeaturedProducts() {
        return productRepository.findFeaturedProducts();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasEnoughStock(Long productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productId));

        return product.getStockQuantity() >= quantity;
    }

    @Override
    @Transactional
    public void decreaseStock(Long productId, Integer quantity) {
        log.info("Ürün stoku azaltılıyor: {} miktar: {}", productId, quantity);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productId));

        if (!hasEnoughStock(productId, quantity)) {
            throw new BusinessException("Yeterli stok bulunmamaktadır");
        }

        product.setStockQuantity(product.getStockQuantity() - quantity);
        productRepository.save(product);

        log.info("Ürün stoku başarıyla azaltıldı: {}", productId);
    }

    @Override
    @Transactional
    public void increaseStock(Long productId, Integer quantity) {
        log.info("Ürün stoku artırılıyor: {} miktar: {}", productId, quantity);

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productId));

        product.setStockQuantity(product.getStockQuantity() + quantity);
        productRepository.save(product);

        log.info("Ürün stoku başarıyla artırıldı: {}", productId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> getLowStockProducts() {
        return productRepository.findLowStockProducts();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByName(String productName) {
        return productRepository.existsByProductName(productName);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByCode(String productCode) {
        return productRepository.existsByProductCode(productCode);
    }

    @Override
    @Transactional
    public void incrementViewCount(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Ürün bulunamadı: " + productId));

        product.setViewCount(product.getViewCount() + 1);
        productRepository.save(product);
    }
}
