package com.etiya.etradeappbackend.business.abstracts;

import com.etiya.etradeappbackend.entities.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

/**
 * ICustomerService - Müşteri Business Logic Interface
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
public interface ICustomerService {

    /**
     * Yeni müşteri kaydı oluştur
     * 
     * @param customer müşteri nesnesi
     * @return oluşturulan müşteri
     */
    Customer register(Customer customer);

    /**
     * Müşteri giriş işlemi (Authentication)
     * 
     * @param email müşteri email'i
     * @param password müşteri şifresi
     * @return giriş yapan müşteri
     */
    Customer login(String email, String password);

    /**
     * Müşteri profilini güncelle
     * 
     * @param customerId müşteri ID'si
     * @param customer güncellenecek müşteri verileri
     * @return güncellenmiş müşteri
     */
    Customer updateProfile(Long customerId, Customer customer);

    /**
     * Müşteri şifresini değiştir
     * 
     * @param customerId müşteri ID'si
     * @param oldPassword eski şifre
     * @param newPassword yeni şifre
     * @return güncellenmiş müşteri
     */
    Customer changePassword(Long customerId, String oldPassword, String newPassword);

    /**
     * Müşteri ID'sine göre getir
     * 
     * @param customerId müşteri ID'si
     * @return müşteri nesnesi varsa Optional içinde döner
     */
    Optional<Customer> getById(Long customerId);

    /**
     * Email'e göre müşteri getir
     * 
     * @param email müşteri email'i
     * @return müşteri nesnesi varsa Optional içinde döner
     */
    Optional<Customer> getByEmail(String email);

    /**
     * Tüm aktif müşterileri getir (Pagination ile)
     * 
     * @param pageable sayfalama parametreleri
     * @return sayfalanmış müşteri listesi
     */
    Page<Customer> getAllActiveCustomers(Pageable pageable);

    /**
     * Müşteri hesabını sil (Soft Delete)
     * 
     * @param customerId müşteri ID'si
     */
    void deactivateAccount(Long customerId);

    /**
     * Email ile müşteri var mı kontrol et
     * 
     * @param email müşteri email'i
     * @return var ise true, yoksa false
     */
    boolean existsByEmail(String email);

    /**
     * Telefon numarası ile müşteri var mı kontrol et
     * 
     * @param phoneNumber telefon numarası
     * @return var ise true, yoksa false
     */
    boolean existsByPhoneNumber(String phoneNumber);

    /**
     * Müşteri adı/soyadına göre ara
     * 
     * @param firstName müşteri adı
     * @param lastName müşteri soyadı
     * @return eşleşen müşteriler
     */
    java.util.List<Customer> searchCustomerByName(String firstName, String lastName);
}
