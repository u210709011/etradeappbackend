# 🏗️ ETrade App Backend - Project Brain & Architecture Guide

## 📋 N-Layered Architecture Mimarisi

Bu proje **4-katmanlı (N-Layered) mimari** ile kurulmuştur. Her katman belirli sorumluluklara sahiptir ve sadece aşağıdaki katmanla iletişim kurar.

### 1. **API Katmanı** (`com.etiya.etradeappbackend.api`)
**Sorumluluk**: HTTP isteklerini almak, yanıtları göndermek, input validasyonu yapılmışsa kontrol etmek.

**Alt Katmanlar**:
- **controllers/**: REST endpoint'leri (Controller sınıfları)
- **requests/**: İstemci tarafından gelen request DTO'ları
- **responses/**: Sunucudan gönderilen response DTO'ları  
- **dto/**: Diğer DTO'lar (gerekirse)

**Kurallar**:
- DTO'ları kullanarak veri alış-verişi yapılır
- Entity'ler asla dışarıya (client'a) döndürülmez
- Business logic ASLA burada yazılmaz
- Tüm request/response DTO'ları BaseResponse içinde paketlenir

---

### 2. **Business Katmanı** (`com.etiya.etradeappbackend.business`)
**Sorumluluk**: Tüm iş mantığı, validasyonlar, hesaplamalar ve iş kuralları.

**Alt Katmanlar**:
- **abstracts/**: Service interface'leri (contracts)
- **concretes/**: Service implementasyonları

**Kurallar**:
- Service'ler `*Service` adı taşır (örn: `ProductService`, `OrderService`)
- Service interface'leri `I*Service` adı taşır (örn: `IProductService`)
- HTTP'den bağımsızdır (request/response DTO'larını kullanmaz)
- Entity'leri manipüle eder ve Repository'leri çağırır
- Transaction yönetimi burada yapılır

---

### 3. **Data Access Katmanı** (`com.etiya.etradeappbackend.dataAccess`)
**Sorumluluk**: Veritabanı işlemleri, veri persisatansı, sorgu yönetimi.

**Alt Katmanlar**:
- **repositories/**: Repository interface'leri ve implementasyonları
- **abstracts/**: Base repository interface'leri

**Kurallar**:
- Repository'ler `*Repository` adı taşır (örn: `ProductRepository`)
- Repository interface'leri Spring Data JPA interface'lerini extend eder
- Queries burada yazılır (@Query annotations)
- Entity'lerle doğrudan çalışılır
- Transaction details burada yönetilir

---

### 4. **Entities Katmanı** (`com.etiya.etradeappbackend.entities`)
**Sorumluluk**: Domain model'ler, veritabanı şeması eşlemeleri.

**Kurallar**:
- `@Entity` annotasyonu ile işaretlenir
- `@Table` ile tablo adı tanımlanır
- `@Id @GeneratedValue` ile primary key
- Tüm alan'lar `private` olmalı, getter/setter'lar Lombok ile
- Database column'ları `@Column` ile tanımlanır
- Relationship'ler `@OneToMany`, `@ManyToOne`, `@ManyToMany` ile yapılır
- İş mantığı ASLA Entity içinde yazılmaz

---

## 🏢 Destekleyici Katmanlar

### **Exceptions** (`com.etiya.etradeappbackend.exceptions`)
- Custom exception class'ları
- Global exception handling
- Error response'ları standardize etme

### **Config** (`com.etiya.etradeappbackend.config`)
- Spring konfigürasyonları
- Database konfigürasyonu
- Bean tanımlamaları

### **Utilities** (`com.etiya.etradeappbackend.utilities`)
- Helper method'ları
- Utility fonksiyonları
- Constant'lar

---

## 📝 Java Isimlendirme Standartları (Naming Conventions)

| Eleman | Kural | Örnek |
|--------|-------|-------|
| **Class** | PascalCase | `ProductService`, `UserController`, `OrderEntity` |
| **Interface** | `I` prefix + PascalCase | `IProductService`, `IOrderRepository` |
| **Method** | camelCase, fiil ile başla | `getProductById()`, `updateProduct()`, `deleteOrder()` |
| **Constant** | UPPER_SNAKE_CASE | `MAX_PRODUCT_NAME_LENGTH`, `DEFAULT_PAGE_SIZE` |
| **Variable** | camelCase | `productId`, `userName`, `isActive` |
| **Package** | lowercase, hierarchical | `com.etiya.etradeappbackend.business.abstracts` |
| **Entity** | PascalCase (singular) | `Product`, `User`, `Order` (NOT `Products`) |
| **Repository** | *Entity*Repository | `ProductRepository`, `UserRepository` |
| **Service Interface** | I*Entity*Service | `IProductService`, `IUserService` |
| **Service Impl** | *Entity*Manager (veya *Entity*ServiceImpl) | `ProductManager`, `UserManager` |
| **Controller** | *Entity*sController | `ProductsController`, `UsersController` |
| **Request DTO** | Create*Entity*Request, Update*Entity*Request | `CreateProductRequest`, `UpdateUserRequest` |
| **Response DTO** | *Entity*Response | `ProductResponse`, `UserResponse` |

---

## 📦 DTO Sistemi - Zorunlu Kurallar

**Temel Kural**: Her HTTP istek ve yanıt için **mutlaka ayrı DTO** kullanılması gerekir.

### Request DTO'ları
```
api/requests/
├── CreateProductRequest.java
├── UpdateProductRequest.java
├── CreateUserRequest.java
└── UpdateUserRequest.java
```

**Kurallar**:
- Entity'yi direkt olarak request body'de kabul etme
- Validation annotation'ları ekle (`@NotNull`, `@NotEmpty`, `@Size`, vb.)
- `@Validated` / `@Valid` ile Controller'da validat et

### Response DTO'ları
```
api/responses/
├── ProductResponse.java
├── UserResponse.java
└── BaseResponse.java (tüm response'ların wrapper'ı)
```

**Kurallar**:
- Entity'yi direkt olarak response body'de döndürme
- Sensitive veriler (password, token) asla response'ta döndürme
- BaseResponse ile standardize et

### DTO Mapping
- ModelMapper veya MapStruct kullanabilirsin
- Manual mapper method'ları yazabilirsin

---

## 🔥 Global Hata Yönetimi (Exception Handling)

### 1. Custom Exceptions
```
exceptions/
├── BusinessException.java      // İş kuralı ihlali
├── ResourceNotFoundException.java   // Kaynak bulunamadı
├── ValidationException.java    // Validasyon hatası
└── DuplicateResourceException.java  // Duplicate key
```

### 2. Global Exception Handler
- `@RestControllerAdvice` ile create et
- Tüm exception'ları yakala ve standardize response dön
- HTTP status code'ları uygun şekilde set et

### 3. Error Response Format
```json
{
  "success": false,
  "message": "Hata açıklaması",
  "statusCode": 400,
  "timestamp": "2026-06-17T10:30:00",
  "errors": [
    {
      "field": "productName",
      "message": "Ürün adı boş olamaz"
    }
  ]
}
```

### 4. Exception Handling Katmanları
- **Controller**: Framework exception'ları yakala
- **Service**: Business exception'ları fırla
- **Repository**: Database exception'ları sarı (wrap)

---

## 💾 H2 Database Persistent Storage

### Konfigürasyon (`application.properties` veya `application.yml`)

```properties
# H2 Console (Development)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# H2 Database - PERSISTENT (in-memory değil!)
spring.datasource.url=jdbc:h2:file:./data/etradedb;MODE=MySQL;AUTO_SERVER=TRUE
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true
```

**Önemli Noktalar**:
- `file:./data/etradedb` = Kalıcı dosya tabanlı database
- `AUTO_SERVER=TRUE` = Birden fazla client bağlantısı
- `MODE=MySQL` = MySQL uyumlu SQL dialekti
- `./data/` dizini otomatik oluşur
- Database dosyası `data/etradedb.mv.db` ve `data/etradedb.trace.db` olarak saklanır

---

## 📊 İş Kuralları (Business Rules)

### Genel Kurallar
1. **Duplicate Kontrol**: Aynı kaynak iki defa kaydedilemez
2. **Veri Tutarlılığı**: İlişkili veri silinmeden önce kontrol edilir
3. **Audit Trail**: Oluşturma ve güncelleme tarihleri tutulur
4. **Soft Delete**: Kritik veriler silinmez, `isDeleted` flag'i ile işaretlenir
5. **Authorization**: Her operasyon için kullanıcı yetkisi kontrol edilir

### Entity Düzeyinde Kurallar
- Hiçbir Entity `public` constructor'u olmaz
- Tüm field'lar `private` olur
- Lombok ile getter/setter otomatik oluşturulur
- `@CreatedDate`, `@LastModifiedDate` ile audit tutulur

### Service Düzeyinde Kurallar
- Tüm public method'lar input parameter validasyonu yapar
- Business exception'lar fırlatılır (Repository exception'ları wrap edilir)
- Transaction yönetimi `@Transactional` ile yapılır
- Service'ler ayrı sorumluluk ilkesi (Single Responsibility) takip eder

### API Düzeyinde Kurallar
- Tüm response'lar `BaseResponse<T>` içinde paketlenir
- HTTP method'ları doğru kullanılır:
  - **GET**: Veri alma (veri değişikliği yok)
  - **POST**: Yeni kayıt oluşturma
  - **PUT**: Tam veri güncelleme
  - **PATCH**: Kısmi veri güncelleme
  - **DELETE**: Veri silme

---

## 🔄 Request-Response Akışı (Standart Flow)

```
1. Client → HTTP Request (JSON Body)
                ↓
2. API Layer
   ├─ Controller Method
   ├─ Request DTO (Validation ile)
   └─ Request DTO → Entity dönüştür
                ↓
3. Business Layer
   ├─ Service Interface'e çağrı
   ├─ İş mantığı çalış
   ├─ Repository çağrılarını yap
   └─ Response için Entity hazırla
                ↓
4. Data Access Layer
   ├─ Repository method'u çağır
   ├─ Database operasyonu
   └─ Entity döndür
                ↓
5. Response Hazırlama
   ├─ Entity → Response DTO
   ├─ BaseResponse<ResponseDTO> oluştur
   ├─ HTTP Status Code set et
   └─ JSON döndür
                ↓
6. Client ← HTTP Response (JSON Body + Status Code)
```

---

## 📁 Nihai Klasör Yapısı

```
etradeappbackend/
├── src/main/java/com/etiya/etradeappbackend/
│   ├── api/
│   │   ├── controllers/
│   │   │   ├── ProductsController.java
│   │   │   └── UsersController.java
│   │   ├── requests/
│   │   │   ├── CreateProductRequest.java
│   │   │   ├── UpdateProductRequest.java
│   │   │   └── ...
│   │   ├── responses/
│   │   │   ├── ProductResponse.java
│   │   │   ├── BaseResponse.java
│   │   │   └── ...
│   │   └── dto/
│   ├── business/
│   │   ├── abstracts/
│   │   │   ├── IProductService.java
│   │   │   └── IUserService.java
│   │   └── concretes/
│   │       ├── ProductManager.java
│   │       └── UserManager.java
│   ├── dataAccess/
│   │   ├── abstracts/
│   │   │   └── BaseRepository.java (optional)
│   │   └── repositories/
│   │       ├── ProductRepository.java
│   │       └── UserRepository.java
│   ├── entities/
│   │   ├── Product.java
│   │   ├── User.java
│   │   └── BaseEntity.java (optional)
│   ├── exceptions/
│   │   ├── BusinessException.java
│   │   ├── ResourceNotFoundException.java
│   │   ├── ValidationException.java
│   │   └── GlobalExceptionHandler.java
│   ├── config/
│   │   ├── DatabaseConfig.java
│   │   └── ApplicationConfig.java
│   ├── utilities/
│   │   ├── Constants.java
│   │   └── Utils.java
│   └── EtradeappbackendApplication.java
├── src/main/resources/
│   ├── application.properties
│   ├── application-dev.properties
│   └── application-prod.properties
└── pom.xml
```

---

## ✅ Checklist - Her Yeni Feature için

- [ ] Entity oluştur (entities/)
- [ ] Repository oluştur (dataAccess/repositories/)
- [ ] Service Interface oluştur (business/abstracts/)
- [ ] Service Implementation oluştur (business/concretes/)
- [ ] Request DTO oluştur (api/requests/)
- [ ] Response DTO oluştur (api/responses/)
- [ ] Controller oluştur (api/controllers/)
- [ ] Mapping logic'i ekle
- [ ] Exception handling ekle
- [ ] Unit test yaz
- [ ] API documentation ekle

---

## 🚀 Önemli Hatırlatıcılar

✋ **ASLA**:
- Entity'leri direkt request/response body'de kullanma
- Business logic'i Controller'a yazma
- Database query'lerini Service'te yazma
- Exception'ları sıl, documentation'ını yaz
- Hard-coded value'ları kod içine koy, Constants.java'a koy

✅ **HER ZAMAN**:
- DTO'ları kullan
- Global exception handling kullan
- Transaction yönetimini düşün
- Input validation yap
- Meaningful log mesajları yaz
- Javadoc yorum ekle (public method'lara)
- Naming convention'ı takip et

---

## 📚 Bağlantılar & Kaynaklar

- **Spring Boot Official**: https://spring.io/projects/spring-boot
- **Spring Data JPA**: https://spring.io/projects/spring-data-jpa
- **Java Naming Conventions**: https://www.oracle.com/java/technologies/javase/codeconventions-136091.html
- **RESTful Best Practices**: https://restfulapi.net/

---

**Son Güncelleme**: 2026-06-17
**Versiyon**: 1.0
**Yazar**: Senior Java Developer
