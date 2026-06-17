package com.etiya.etradeappbackend.business.concretes;

import com.etiya.etradeappbackend.business.abstracts.ICustomerService;
import com.etiya.etradeappbackend.dataAccess.repositories.CustomerRepository;
import com.etiya.etradeappbackend.entities.Customer;
import com.etiya.etradeappbackend.exceptions.BusinessException;
import com.etiya.etradeappbackend.exceptions.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.etiya.etradeappbackend.utilities.PasswordHashUtil;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

/**
 * CustomerManager - Müşteri Business Logic Implementation
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerManager implements ICustomerService {

    private final CustomerRepository customerRepository;

    @Override
    @Transactional
    public Customer register(Customer customer) {
        log.info("Müşteri kaydı başlatılıyor: {}", customer.getEmail());

        // Email kontrol
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new BusinessException("Bu email adresi zaten kayıtlı");
        }

        // Telefon kontrol
        if (customerRepository.existsByPhoneNumber(customer.getPhoneNumber())) {
            throw new BusinessException("Bu telefon numarası zaten kayıtlı");
        }

        // Şifre şifreleme
        customer.setPassword(PasswordHashUtil.hash(customer.getPassword()));
        customer.setStatus("ACTIVE");
        customer.setIsActive(true);
        customer.setTotalSpent(0.0);

        Customer savedCustomer = customerRepository.save(customer);
        log.info("Müşteri başarıyla kaydedildi: {} (ID: {})", savedCustomer.getEmail(), savedCustomer.getCustomerId());

        return savedCustomer;
    }

    @Override
    @Transactional(readOnly = true)
    public Customer login(String email, String password) {
        log.info("Müşteri giriş denemesi: {}", email);

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + email));

        if (!customer.getIsActive()) {
            throw new BusinessException("Bu hesap deaktif edilmiştir");
        }

        if (!PasswordHashUtil.matches(password, customer.getPassword())) {
            throw new BusinessException("Email veya şifre hatalı");
        }

        customer.setLastLoginDate(LocalDateTime.now());
        customerRepository.save(customer);

        log.info("Müşteri başarıyla girişi yapıldı: {}", email);
        return customer;
    }

    @Override
    @Transactional
    public Customer updateProfile(Long customerId, Customer customer) {
        log.info("Müşteri profili güncelleniyor: {}", customerId);

        Customer existingCustomer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + customerId));

        if (!existingCustomer.getEmail().equals(customer.getEmail()) && 
            customerRepository.existsByEmail(customer.getEmail())) {
            throw new BusinessException("Bu email adresi zaten kullanılıyor");
        }

        if (!existingCustomer.getPhoneNumber().equals(customer.getPhoneNumber()) && 
            customerRepository.existsByPhoneNumber(customer.getPhoneNumber())) {
            throw new BusinessException("Bu telefon numarası zaten kullanılıyor");
        }

        existingCustomer.setFirstName(customer.getFirstName());
        existingCustomer.setLastName(customer.getLastName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPhoneNumber(customer.getPhoneNumber());
        existingCustomer.setAddress(customer.getAddress());
        existingCustomer.setCity(customer.getCity());
        existingCustomer.setDistrict(customer.getDistrict());
        existingCustomer.setPostalCode(customer.getPostalCode());
        existingCustomer.setCountry(customer.getCountry());

        Customer updatedCustomer = customerRepository.save(existingCustomer);
        log.info("Müşteri profili güncellendi: {}", customerId);

        return updatedCustomer;
    }

    @Override
    @Transactional
    public Customer changePassword(Long customerId, String oldPassword, String newPassword) {
        log.info("Müşteri şifresi değiştiriliyor: {}", customerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + customerId));

        if (!PasswordHashUtil.matches(oldPassword, customer.getPassword())) {
            throw new BusinessException("Mevcut şifre yanlış");
        }

        if (PasswordHashUtil.matches(newPassword, customer.getPassword())) {
            throw new BusinessException("Yeni şifre eski şifreden farklı olmalıdır");
        }

        customer.setPassword(PasswordHashUtil.hash(newPassword));
        customerRepository.save(customer);

        log.info("Müşteri şifresi başarıyla değiştirildi: {}", customerId);
        return customer;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Customer> getById(Long customerId) {
        return customerRepository.findById(customerId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Customer> getByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Customer> getAllActiveCustomers(Pageable pageable) {
        return customerRepository.findByIsActiveTrue().stream()
                .collect(java.util.stream.Collectors.toList())
                .stream()
                .skip(pageable.getOffset())
                .limit(pageable.getPageSize())
                .collect(java.util.stream.Collectors.collectingAndThen(
                    java.util.stream.Collectors.toList(),
                    list -> new org.springframework.data.domain.PageImpl<>(list, pageable, 
                        customerRepository.findByIsActiveTrue().size())
                ));
    }

    @Override
    @Transactional
    public void deactivateAccount(Long customerId) {
        log.info("Müşteri hesabı deaktif ediliyor: {}", customerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Müşteri bulunamadı: " + customerId));

        customer.setIsActive(false);
        customer.setStatus("INACTIVE");
        customer.setDeletedDate(LocalDateTime.now());

        customerRepository.save(customer);
        log.info("Müşteri hesabı başarıyla deaktif edildi: {}", customerId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return customerRepository.existsByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByPhoneNumber(String phoneNumber) {
        return customerRepository.existsByPhoneNumber(phoneNumber);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Customer> searchCustomerByName(String firstName, String lastName) {
        return customerRepository.searchByName(firstName, lastName);
    }
}
