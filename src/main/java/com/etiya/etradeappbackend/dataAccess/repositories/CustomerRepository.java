package com.etiya.etradeappbackend.dataAccess.repositories;

import com.etiya.etradeappbackend.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

/**
 * Customer Repository - Müşteri veri erişim arayüzü
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    /**
     * Email adresine göre müşteri sorgula
     *
     * @param email müşteri email'i
     * @return Customer nesnesi varsa Optional içinde döner
     */
    Optional<Customer> findByEmail(String email);

    /**
     * Telefon numarasına göre müşteri sorgula
     *
     * @param phoneNumber müşteri telefon numarası
     * @return Customer nesnesi varsa Optional içinde döner
     */
    Optional<Customer> findByPhoneNumber(String phoneNumber);

    /**
     * Aktif müşterileri sorgula
     *
     * @return Aktif müşterilerin listesi
     */
    List<Customer> findByIsActiveTrue();

    /**
     * Status'una göre müşteri sorgula
     *
     * @param status müşteri durumu
     * @return Aynı statüdeki müşterilerin listesi
     */
    List<Customer> findByStatus(String status);

    /**
     * Email ile aktif müşteri var mı kontrol et
     *
     * @param email müşteri email'i
     * @return var ise true, yoksa false
     */
    boolean existsByEmail(String email);

    /**
     * Telefon numarası ile aktif müşteri var mı kontrol et
     *
     * @param phoneNumber müşteri telefon numarası
     * @return var ise true, yoksa false
     */
    boolean existsByPhoneNumber(String phoneNumber);

    /**
     * Müşteri adı ve soyadına göre ara
     *
     * @param firstName müşteri adı
     * @param lastName müşteri soyadı
     * @return eşleşen müşteriler
     */
    @Query("SELECT c FROM Customer c WHERE c.firstName LIKE %:firstName% OR c.lastName LIKE %:lastName%")
    List<Customer> searchByName(@Param("firstName") String firstName, @Param("lastName") String lastName);
}
