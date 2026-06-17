# 📋 ETrade App Backend - Fonksiyonel Gereksinimler & Requirements

## 📌 Proje Kapsamı

Bu dokument **E-Ticaret Platformu Backend Uygulaması** için detaylı fonksiyonel gereksinimler, entity yapıları, ilişkiler ve iş kurallarını tanımlar.

**Ana Modüller**: 
- 👥 Customer (Müşteri)
- 📦 Product (Ürün)
- 🏷️ Category (Kategori)
- 🛒 Cart (Sepet)
- 📋 Order (Sipariş)
- 🎁 OrderItem (Sipariş Detayı)

---

## 🏗️ Entity İlişkileri (ER Diagram)

```mermaid
erDiagram
    CUSTOMER ||--o{ CART : has
    CUSTOMER ||--o{ ORDER : creates
    CART ||--o{ CART_ITEM : contains
    PRODUCT ||--o{ CART_ITEM : added
    CATEGORY ||--o{ PRODUCT : contains
    PRODUCT ||--o{ ORDER_ITEM : "ordered in"
    ORDER ||--o{ ORDER_ITEM : contains
    ORDER_ITEM ||--o{ PRODUCT : references
```

---

---

## 1️⃣ CUSTOMER (Müşteri) Modülü

### 📊 Entity Yapısı

```java
Customer {
    Long customerId                    // Primary Key, Auto-Generated
    String email                       // Email (Unique)
    String password                    // Encrypted password
    String firstName                   // Ad
    String lastName                    // Soyadı
    String phoneNumber                 // Telefon (Unique)
    String address                     // Adres
    String city                        // Şehir
    String district                    // İlçe
    Integer postalCode                 // Posta Kodu
    String country                     // Ülke
    LocalDateTime createdDate          // Oluşturma tarihi
    LocalDateTime updatedDate          // Güncelleme tarihi
    LocalDateTime lastLoginDate        // Son giriş tarihi
    Boolean isActive                   // Aktif/Pasif durumu
    String status                      // ACTIVE, INACTIVE, SUSPENDED
    Double totalSpent                  // Toplam harcama
}
```

### 🎯 Fonksiyonel Gereksinimler

| ID | Gereksinim | Açıklama |
|----|-----------|---------| 
| FR-CUST-001 | Müşteri Kaydı | Email ve telefon numarası ile yeni müşteri kaydı |
| FR-CUST-002 | Müşteri Girişi | Email/şifre kombinasyonu ile giriş |
| FR-CUST-003 | Profil Güncelleme | Müşteri kendi bilgilerini güncelleyebilir |
| FR-CUST-004 | Şifre Değiştirme | Eski şifre doğrulaması ile şifre değiştirme |
| FR-CUST-005 | Müşteri Listesi | Admin tarafından müşteri listesi görüntüleme (Pagination) |
| FR-CUST-006 | Müşteri Detayları | Belirli müşterinin detaylarını görüntüleme |
| FR-CUST-007 | Hesap Silme | Müşteri kendi hesabını silebilir (Soft Delete) |

### ✅ Validasyon Kuralları

| Alan | Validasyon | Hata Mesajı |
|------|------------|-------------|
| email | Email formatı (RFC 5322) + Unique | "Geçerli bir email giriniz" / "Bu email zaten kullanılıyor" |
| password | Min 8 karakter, en az 1 büyük, 1 küçük, 1 rakam, 1 özel karakter | "Şifre güvenlik standartını sağlamıyor" |
| firstName | Max 50 karakter, Boş olamaz | "Ad boş olamaz, max 50 karakter" |
| lastName | Max 50 karakter, Boş olamaz | "Soyad boş olamaz, max 50 karakter" |
| phoneNumber | 10-15 rakam, Unique | "Geçerli telefon numarası giriniz" |
| address | Max 255 karakter, Boş olamaz | "Adres boş olamaz, max 255 karakter" |
| postalCode | 5 rakam | "Posta kodu 5 rakam olmalıdır" |

### 📋 İş Kuralları

1. **Unique Email & Phone**: Aynı email veya telefon numarası ile iki müşteri kaydı yapılamaz
2. **Şifre Hashing**: Tüm şifreler bcrypt ile şifrelenmiş halde saklanır
3. **Soft Delete**: Müşteri silindiğinde kaysıt DB'den silinmez, `isActive = false` ve `status = INACTIVE` yapılır
4. **Son Giriş Takibi**: Her giriş işleminde `lastLoginDate` güncellenir
5. **Toplam Harcama**: Başarılı sipariş tamamlandığında `totalSpent` artırılır
6. **Email Doğrulama**: Gerekirse kayıt sonrasında email verification gönderilmesi desteklenebilir
7. **Hesap Kilitlemesi**: 5 başarısız giriş denemesinden sonra hesap 30 dakika için kilitlenir

### 🔗 İlişkiler

- **1-to-Many**: 1 Customer → Many Orders
- **1-to-Many**: 1 Customer → 1 Cart
- **Referential Integrity**: Müşteri silindiğinde (soft delete), siparişleri etkilenmez

### 📌 Request/Response DTO'ları

**CreateCustomerRequest**:
```json
{
  "email": "john@example.com",
  "password": "SecurePass123!",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "5551234567",
  "address": "123 Main St",
  "city": "Istanbul",
  "district": "Besiktas",
  "postalCode": "34340",
  "country": "Turkey"
}
```

**UpdateCustomerRequest**:
```json
{
  "firstName": "Jane",
  "lastName": "Doe",
  "address": "456 Side St",
  "city": "Ankara",
  "phoneNumber": "5559876543"
}
```

**CustomerResponse**:
```json
{
  "customerId": 1,
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe",
  "phoneNumber": "5551234567",
  "address": "123 Main St",
  "city": "Istanbul",
  "totalSpent": 2500.00,
  "isActive": true,
  "createdDate": "2026-06-17T10:00:00"
}
```

---

---

## 2️⃣ CATEGORY (Kategori) Modülü

### 📊 Entity Yapısı

```java
Category {
    Long categoryId                    // Primary Key, Auto-Generated
    String categoryName                // Kategori adı (Unique)
    String description                 // Kategori açıklaması
    String imageUrl                    // Kategori resmi URL'si
    Boolean isActive                   // Aktif/Pasif
    LocalDateTime createdDate          // Oluşturma tarihi
    LocalDateTime updatedDate          // Güncelleme tarihi
    Integer displayOrder               // Görüntüleme sırası (1-100)
    Long parentCategoryId              // Parent kategori (Sub-category için)
}
```

### 🎯 Fonksiyonel Gereksinimler

| ID | Gereksinim | Açıklama |
|----|-----------|---------| 
| FR-CAT-001 | Kategori Oluşturma | Admin tarafından yeni kategori oluşturma |
| FR-CAT-002 | Kategori Güncelleme | Kategori bilgilerini güncelleme |
| FR-CAT-003 | Kategori Silme | Kategori silme (Soft Delete) |
| FR-CAT-004 | Tüm Kategoriler | Aktif kategorilerin listesini getirme |
| FR-CAT-005 | Alt Kategoriler | Belirli kategoriye ait alt kategorileri listeleme |
| FR-CAT-006 | Kategori Detayları | Kategori detaylarını görüntüleme |
| FR-CAT-007 | Sıralama | Kategorileri görüntüleme sırasına göre listeleme |

### ✅ Validasyon Kuralları

| Alan | Validasyon | Hata Mesajı |
|------|------------|-------------|
| categoryName | Max 100 karakter, Unique, Boş olamaz | "Kategori adı boş olamaz, max 100 karakter" / "Bu kategori adı zaten kullanılıyor" |
| description | Max 500 karakter, Optional | "Açıklama max 500 karakter olmalıdır" |
| imageUrl | Valid URL formatı, Optional | "Geçerli bir URL giriniz" |
| displayOrder | 1-100 arasında, Integer | "Sıra 1-100 arasında olmalıdır" |
| parentCategoryId | Var olan kategori ID'si veya null | "Geçersiz parent kategori" |

### 📋 İş Kuralları

1. **Unique Kategori Adı**: Aynı adla iki kategori olamaz
2. **Soft Delete**: Kategori silindiğinde `isActive = false` yapılır, ürünler etkilenmez
3. **Parent-Child İlişkisi**: Bir kategori kendisinin parent'ı olamaz
4. **Sıralama**: Kategoriler `displayOrder` değerine göre sıralanır (ascending)
5. **Kategori Silinme Kontrolü**: Silinmek istenen kategorinin ürünleri varsa, önce uyarı verilir
6. **Alt Kategori Limiti**: Maximum 3 seviye derinlik (Category → SubCategory → SubSubCategory)

### 🔗 İlişkiler

- **1-to-Many**: 1 Category → Many Products
- **0-to-Many**: 1 Category → Many SubCategories (Self-Referencing)
- **Cascade Soft Delete**: Kategori pasif hale geldiğinde, ürünler etkilenmez

### 📌 Request/Response DTO'ları

**CreateCategoryRequest**:
```json
{
  "categoryName": "Electronics",
  "description": "Electronic products and gadgets",
  "imageUrl": "https://cdn.example.com/electronics.jpg",
  "displayOrder": 1,
  "parentCategoryId": null
}
```

**CategoryResponse**:
```json
{
  "categoryId": 1,
  "categoryName": "Electronics",
  "description": "Electronic products and gadgets",
  "imageUrl": "https://cdn.example.com/electronics.jpg",
  "displayOrder": 1,
  "isActive": true,
  "createdDate": "2026-06-17T10:00:00"
}
```

---

---

## 3️⃣ PRODUCT (Ürün) Modülü

### 📊 Entity Yapısı

```java
Product {
    Long productId                     // Primary Key, Auto-Generated
    String productName                 // Ürün adı (Unique)
    String productCode                 // Ürün kodu (Unique)
    String description                 // Ürün açıklaması
    Double price                       // Ürün fiyatı
    Double discountPrice               // İndirimli fiyat (Optional)
    Integer stockQuantity              // Stok miktarı
    Integer minStockLevel              // Minimum stok seviyesi
    String imageUrl                    // Ürün resmi URL'si
    String brand                       // Marka
    Double rating                      // Ortalama puanlama (0-5)
    Integer reviewCount                // Yorum sayısı
    Boolean isActive                   // Aktif/Pasif
    Long categoryId                    // Foreign Key → Category
    LocalDateTime createdDate          // Oluşturma tarihi
    LocalDateTime updatedDate          // Güncelleme tarihi
    Integer viewCount                  // Görüntülenme sayısı
    Boolean isFeatured                 // Öne çıkan ürün mi?
}
```

### 🎯 Fonksiyonel Gereksinimler

| ID | Gereksinim | Açıklama |
|----|-----------|---------| 
| FR-PROD-001 | Ürün Oluşturma | Admin tarafından yeni ürün oluşturma |
| FR-PROD-002 | Ürün Güncelleme | Ürün bilgilerini güncelleme |
| FR-PROD-003 | Ürün Silme | Ürün silme (Soft Delete) |
| FR-PROD-004 | Tüm Ürünleri Listeleme | Kategoriye göre filtrelenmiş ürün listesi (Pagination) |
| FR-PROD-005 | Ürün Detayları | Tek ürünün detaylarını görüntüleme |
| FR-PROD-006 | Arama | Ürün adı/kodu ile arama |
| FR-PROD-007 | Filtreleme | Fiyat aralığı, marka, rating'e göre filtreleme |
| FR-PROD-008 | Sıralama | Fiyat, rating, yeni-eski'ye göre sıralama |
| FR-PROD-009 | Stok Kontrolü | Ürün stokunun yeterliliğini kontrol etme |
| FR-PROD-010 | Öne Çıkan Ürünler | Öne çıkan ürünlerin listesini getirme |
| FR-PROD-011 | İlgili Ürünler | Aynı kategori içindeki ilgili ürünleri gösterme |

### ✅ Validasyon Kuralları

| Alan | Validasyon | Hata Mesajı |
|------|------------|-------------|
| productName | Max 150 karakter, Unique, Boş olamaz | "Ürün adı boş olamaz, max 150 karakter" |
| productCode | Max 50 karakter, Unique, Boş olamaz | "Ürün kodu boş olamaz, unique olmalıdır" |
| price | > 0, 2 decimal | "Fiyat 0'dan büyük olmalıdır" |
| discountPrice | 0-price arasında, Optional | "İndirimli fiyat 0 ile fiyat arasında olmalıdır" |
| stockQuantity | >= 0, Integer | "Stok miktarı 0 veya daha fazla olmalıdır" |
| minStockLevel | >= 0, Integer | "Minimum stok seviyesi 0 veya daha fazla olmalıdır" |
| imageUrl | Valid URL, Optional | "Geçerli URL giriniz" |
| categoryId | Var olan kategori | "Geçersiz kategori" |
| rating | 0-5 arası float | "Rating 0-5 arasında olmalıdır" |

### 📋 İş Kuralları

1. **Unique Ürün Adı & Kodu**: Aynı adla veya kodla iki ürün olamaz
2. **Fiyat Kontrolü**: İndirimli fiyat, normal fiyattan düşük olmalıdır
3. **Stok Uyarısı**: Stok `minStockLevel`'in altına düştüğünde uyarı verilir
4. **Soft Delete**: Ürün silindiğinde `isActive = false` yapılır
5. **Satış Hesaplaması**: Satış yapıldığında stok otomatik olarak azaltılır
6. **İndirimi Hesaplama**: İndirimli fiyat varsa, indirim yüzdesini otomatik hesapla
7. **Görüntülenme Sayısı**: Ürün detayı açıldığında `viewCount` artırılır
8. **Rating Güncelleme**: Yorum eklendiğinde ortalama rating otomatik hesaplanır
9. **Kategori Gerekli**: Ürün mutlaka bir kategori altında olmalıdır

### 🔗 İlişkiler

- **Many-to-One**: Many Products → 1 Category
- **1-to-Many**: 1 Product → Many OrderItems
- **1-to-Many**: 1 Product → Many CartItems
- **Cascade Delete Control**: Kategorisine ait ürün silinmez, sadece soft delete yapılır

### 📌 Request/Response DTO'ları

**CreateProductRequest**:
```json
{
  "productName": "iPhone 15 Pro",
  "productCode": "IPHONE15PRO",
  "description": "Latest Apple smartphone with advanced features",
  "price": 3500.00,
  "discountPrice": 3150.00,
  "stockQuantity": 50,
  "minStockLevel": 5,
  "imageUrl": "https://cdn.example.com/iphone15pro.jpg",
  "brand": "Apple",
  "categoryId": 1
}
```

**ProductResponse**:
```json
{
  "productId": 1,
  "productName": "iPhone 15 Pro",
  "productCode": "IPHONE15PRO",
  "description": "Latest Apple smartphone with advanced features",
  "price": 3500.00,
  "discountPrice": 3150.00,
  "stockQuantity": 50,
  "brand": "Apple",
  "rating": 4.8,
  "reviewCount": 245,
  "isActive": true,
  "isFeatured": true,
  "categoryId": 1,
  "createdDate": "2026-06-17T10:00:00"
}
```

---

---

## 4️⃣ CART (Sepet) Modülü

### 📊 Entity Yapısı

```java
Cart {
    Long cartId                        // Primary Key, Auto-Generated
    Long customerId                    // Foreign Key → Customer
    LocalDateTime createdDate          // Oluşturma tarihi
    LocalDateTime lastUpdatedDate      // Son güncelleme tarihi
    LocalDateTime abandonedDate        // Terk edilen tarih (Optional)
    CartStatus status                  // ACTIVE, ABANDONED, CONVERTED
}

CartItem {
    Long cartItemId                    // Primary Key, Auto-Generated
    Long cartId                        // Foreign Key → Cart
    Long productId                     // Foreign Key → Product
    Integer quantity                   // Ürün miktarı
    Double priceAtAddedTime            // Ürün eklendiğinde fiyatı (Snapshot)
    LocalDateTime addedDate            // Eklendiği tarih
}
```

### 🎯 Fonksiyonel Gereksinimler

| ID | Gereksinim | Açıklama |
|----|-----------|---------| 
| FR-CART-001 | Sepete Ürün Ekleme | Müşteri sepetine ürün ekler |
| FR-CART-002 | Sepet Görüntüleme | Müşteri sepetindeki ürünleri görüntüler |
| FR-CART-003 | Ürün Miktarı Güncelleme | Sepetteki ürün miktarını değiştirir |
| FR-CART-004 | Sepetten Ürün Çıkarma | Sepetten ürünü kaldırır |
| FR-CART-005 | Sepeti Temizleme | Tüm ürünleri sepetten kaldırır |
| FR-CART-006 | Sepet Toplamı Hesaplama | Toplam tutar, vergi, indirim hesaplar |
| FR-CART-007 | Terk Edilen Sepetler | Terk edilen sepetleri listeleme |
| FR-CART-008 | Sepetten Sipariş Oluşturma | Sepetteki ürünlerden sipariş oluşturma |

### ✅ Validasyon Kuralları

| Alan | Validasyon | Hata Mesajı |
|------|------------|-------------|
| quantity | 1-999 arasında, Integer | "Miktar 1-999 arasında olmalıdır" |
| productId | Var olan ürün, Aktif | "Geçersiz veya pasif ürün" |
| customerId | Var olan müşteri | "Geçersiz müşteri" |
| stock kontrolü | Sepet ürün miktarı <= stok | "Yeterli stok bulunmamaktadır" |

### 📋 İş Kuralları

1. **Müşteri Başına Bir Sepet**: Aktif müşterinin sadece bir aktif sepeti olabilir
2. **Stok Kontrolü**: Sepete eklenecek ürün miktarı, stoktaki miktardan fazla olamaz
3. **Fiyat Snapshot**: Ürün sepete eklendiğinde o anki fiyat kaydedilir
4. **Duplicate Kontrol**: Aynı ürün sepete iki defa eklenirse, miktarı artırılır
5. **Terk Edilen Sepet Belirleme**: 30 gün hiç güncellenmeyen sepet "Abandoned" olur
6. **Siparişe Dönüştürme**: Checkout işleminde sepet "CONVERTED" statüsüne geçer
7. **Toplam Hesaplar**: 
   - Subtotal = Σ(quantity × priceAtAddedTime)
   - Tax = Subtotal × 0.18 (KDV)
   - Discount = Applicable (varsa)
   - **Total = Subtotal + Tax - Discount**
8. **Maksimum Sepet Ürünü**: Bir sepette maksimum 100 adet ürün olabilir

### 🔗 İlişkiler

- **1-to-Many**: 1 Cart → Many CartItems
- **Many-to-One**: 1 CartItem → 1 Product
- **1-to-1**: 1 Customer → 1 Active Cart
- **Cascade Delete**: Cart silindiğinde, CartItems de silinir

### 📌 Request/Response DTO'ları

**AddToCartRequest**:
```json
{
  "productId": 1,
  "quantity": 2
}
```

**UpdateCartItemRequest**:
```json
{
  "cartItemId": 1,
  "quantity": 5
}
```

**CartItemResponse**:
```json
{
  "cartItemId": 1,
  "productId": 1,
  "productName": "iPhone 15 Pro",
  "quantity": 2,
  "priceAtAddedTime": 3150.00,
  "subtotal": 6300.00
}
```

**CartResponse**:
```json
{
  "cartId": 1,
  "customerId": 1,
  "items": [
    {
      "cartItemId": 1,
      "productId": 1,
      "productName": "iPhone 15 Pro",
      "quantity": 2,
      "priceAtAddedTime": 3150.00,
      "subtotal": 6300.00
    }
  ],
  "subtotal": 6300.00,
  "tax": 1134.00,
  "discount": 0.00,
  "total": 7434.00,
  "lastUpdatedDate": "2026-06-17T15:30:00"
}
```

---

---

## 5️⃣ ORDER (Sipariş) Modülü

### 📊 Entity Yapısı

```java
Order {
    Long orderId                       // Primary Key, Auto-Generated
    String orderNumber                 // Unique sipariş numarası (ORD-20260617-001)
    Long customerId                    // Foreign Key → Customer
    OrderStatus status                 // PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    PaymentStatus paymentStatus        // PENDING, PAID, FAILED, REFUNDED
    Double subtotal                    // Alt toplam
    Double taxAmount                   // Vergi miktarı
    Double discountAmount              // İndirim miktarı
    Double totalAmount                 // Toplam tutar
    String shippingAddress             // Kargo adresi
    String shippingCity                // Kargo şehir
    String shippingDistrict            // Kargo ilçe
    Integer shippingPostalCode         // Kargo posta kodu
    String shippingCountry             // Kargo ülke
    String recipientName               // Alıcı adı
    String recipientPhone              // Alıcı telefonu
    LocalDateTime orderDate            // Sipariş tarihi
    LocalDateTime expectedDeliveryDate // Beklenen teslim tarihi
    LocalDateTime deliveryDate         // Gerçek teslim tarihi
    String notes                       // Sipariş notları
    String cancellationReason          // İptal nedeni (varsa)
}
```

### 🎯 Fonksiyonel Gereksinimler

| ID | Gereksinim | Açıklama |
|----|-----------|---------| 
| FR-ORD-001 | Sipariş Oluşturma | Sepetten sipariş oluşturma (Checkout) |
| FR-ORD-002 | Sipariş Onaylama | Ödeme sonrası sipariş onaylama |
| FR-ORD-003 | Sipariş Detayları | Müşteri siparişinin detaylarını görüntüleme |
| FR-ORD-004 | Sipariş Listesi | Müşterinin tüm siparişlerini listeleme |
| FR-ORD-005 | Sipariş Takibi | Sipariş statüsünü ve tahmini teslim tarihini görüntüleme |
| FR-ORD-006 | Sipariş İptali | Müşteri gönderimden önce siparişi iptal edebilir |
| FR-ORD-007 | Admin Sipariş Yönetimi | Admin tüm siparişleri görebilir ve yönetebilir |
| FR-ORD-008 | Gönderim Bilgisi | Kargo takibi ve tahmini teslim tarihi |
| FR-ORD-009 | Faturalama | Sipariş için fatura oluşturma |
| FR-ORD-010 | Ödeme Geçmişi | Sipariş ödeme bilgilerini görüntüleme |

### ✅ Validasyon Kuralları

| Alan | Validasyon | Hata Mesajı |
|------|------------|-------------|
| customerId | Var olan müşteri | "Geçersiz müşteri" |
| shippingAddress | Boş olamaz, Max 255 kar. | "Kargo adresi boş olamaz" |
| recipientName | Boş olamaz, Max 100 kar. | "Alıcı adı boş olamaz" |
| recipientPhone | Valid telefon formatı | "Geçerli telefon numarası giriniz" |
| shippingPostalCode | 5 rakam | "Posta kodu 5 rakam olmalıdır" |
| totalAmount | > 0 | "Toplam tutar 0'dan büyük olmalıdır" |

### 📋 İş Kuralları

1. **Sipariş Numarası Oluşturma**: Otomatik olarak "ORD-YYYYMMDD-XXXX" formatında
2. **İlk Statüs**: Yeni sipariş "PENDING" ile oluşturulur
3. **Ödeme Onaylı Sipariş**: Ödeme başarılı olunca `paymentStatus = PAID`, `status = CONFIRMED`
4. **Stok Azaltma**: Sipariş onaylandığında ürün stokları azaltılır
5. **İptal Kuralları**:
   - "PENDING" ve "CONFIRMED" sipariş iptal edilebilir
   - "SHIPPED", "DELIVERED" iptal edilemez
   - İptal edilince stok geri eklenir
6. **Teslim Tarihi**: Sipariş onaylandığında `expectedDeliveryDate = orderDate + 7 gün`
7. **Soft Delete**: Sipariş asla DB'den silinmez
8. **Müşteri Adresi Güncelleme**: Gönderimde müşteri adresinde değişiklik yapılabilir

### 🔗 İlişkiler

- **Many-to-One**: Many Orders → 1 Customer
- **1-to-Many**: 1 Order → Many OrderItems
- **Referential Integrity**: Sipariş silinen müşteri kayıtla kalır

### 📌 Request/Response DTO'ları

**CreateOrderRequest**:
```json
{
  "cartId": 1,
  "shippingAddress": "789 Oak Ave",
  "shippingCity": "Istanbul",
  "shippingDistrict": "Besiktas",
  "shippingPostalCode": "34340",
  "shippingCountry": "Turkey",
  "recipientName": "Jane Doe",
  "recipientPhone": "5559876543",
  "notes": "Please ring the bell twice"
}
```

**OrderResponse**:
```json
{
  "orderId": 1,
  "orderNumber": "ORD-20260617-0001",
  "customerId": 1,
  "status": "PENDING",
  "paymentStatus": "PENDING",
  "subtotal": 6300.00,
  "taxAmount": 1134.00,
  "discountAmount": 0.00,
  "totalAmount": 7434.00,
  "shippingAddress": "789 Oak Ave",
  "shippingCity": "Istanbul",
  "recipientName": "Jane Doe",
  "orderDate": "2026-06-17T16:00:00",
  "expectedDeliveryDate": "2026-06-24T00:00:00",
  "items": [
    {
      "orderItemId": 1,
      "productId": 1,
      "productName": "iPhone 15 Pro",
      "quantity": 2,
      "unitPrice": 3150.00,
      "total": 6300.00
    }
  ]
}
```

**CancelOrderRequest**:
```json
{
  "cancellationReason": "Changed my mind"
}
```

---

---

## 6️⃣ ORDER ITEM (Sipariş Detayı) Modülü

### 📊 Entity Yapısı

```java
OrderItem {
    Long orderItemId                   // Primary Key, Auto-Generated
    Long orderId                       // Foreign Key → Order
    Long productId                     // Foreign Key → Product
    String productName                 // Ürün adı (Snapshot)
    String productCode                 // Ürün kodu (Snapshot)
    Integer quantity                   // Satın alınan miktar
    Double unitPrice                   // Birim fiyat (Snapshot)
    Double totalPrice                  // quantity × unitPrice
    String notes                       // Ürün özel notları
}
```

### 🎯 Fonksiyonel Gereksinimler

| ID | Gereksinim | Açıklama |
|----|-----------|---------| 
| FR-OI-001 | Sipariş Detayı Oluşturma | Sipariş oluşturulurken ürünler detay olarak kaydedilir |
| FR-OI-002 | Detayları Görüntüleme | Siparişin tüm ürünleriyle detaylarını görmek |

### ✅ Validasyon Kuralları

| Alan | Validasyon | Hata Mesajı |
|------|------------|-------------|
| orderId | Var olan sipariş | "Geçersiz sipariş" |
| productId | Var olan ürün | "Geçersiz ürün" |
| quantity | 1-999, Integer | "Miktar 1-999 arasında olmalıdır" |
| unitPrice | > 0 | "Birim fiyat 0'dan büyük olmalıdır" |

### 📋 İş Kuralları

1. **Snapshot Kaydı**: Ürün bilgileri ve fiyat sipariş oluşturulurken kayıt altına alınır
2. **Tarihsel Veri**: OrderItem ürün fiyatındaki değişikliklerden etkilenmez
3. **Miktar Kontrolü**: Sipariş detayındaki miktar, stok miktarıyla eşleşmelidir
4. **Sırasıyla Ekleme**: OrderItem'ler sipariş oluşturulduğunda otomatik eklenir

### 🔗 İlişkiler

- **Many-to-One**: Many OrderItems → 1 Order
- **Many-to-One**: Many OrderItems → 1 Product
- **No Cascade Delete**: OrderItem silinmez, sipariş tarihi korunur

### 📌 Request/Response DTO'ları

**OrderItemResponse**:
```json
{
  "orderItemId": 1,
  "productId": 1,
  "productName": "iPhone 15 Pro",
  "productCode": "IPHONE15PRO",
  "quantity": 2,
  "unitPrice": 3150.00,
  "totalPrice": 6300.00
}
```

---

---

## 📊 Enum Tanımları

### OrderStatus
```java
PENDING       // Ödeme bekleniyor
CONFIRMED     // Ödeme alındı, hazırlanıyor
SHIPPED       // Kargo gönderimi yapıldı
DELIVERED     // Teslim edildi
CANCELLED     // İptal edildi
```

### PaymentStatus
```java
PENDING       // Ödeme bekleniyor
PAID          // Ödeme yapıldı
FAILED        // Ödeme başarısız
REFUNDED      // Para iade edildi
```

### CartStatus
```java
ACTIVE        // Aktif sepet
ABANDONED     // Terk edilen sepet (30 gün hiç güncellenmeyen)
CONVERTED     // Sipariş haline dönüştürülen sepet
```

---

---

## 🔐 Güvenlik & Authorization Kuralları

| İşlem | Kural |
|-------|-------|
| **Ürün Görüntülemek** | Aktif ürünleri herkes görebilir |
| **Kategori Görüntülemek** | Aktif kategorileri herkes görebilir |
| **Müşteri Profil** | Sadece kendi profil bilgisini görebilir (AUTH gerekli) |
| **Sepet Yönetimi** | Sadece oturum açmış müşteri (AUTH gerekli) |
| **Sipariş Oluşturma** | Sadece oturum açmış müşteri (AUTH gerekli) |
| **Sipariş Görüntüleme** | Müşteri sadece kendi siparişini görebilir |
| **Admin İşlemleri** | Sadece ADMIN rolü (Ürün/Kategori CRUD) |
| **Müşteri Silme** | Müşteri kendi hesabını silebilir, ADMIN da silebilir |

---

---

## 📈 Pagination & Filtering Standartları

### Pagination
```json
{
  "page": 1,
  "size": 20,
  "totalElements": 500,
  "totalPages": 25,
  "hasNextPage": true,
  "hasPreviousPage": false
}
```

### Default Values
- **Page Size**: 20 (Max: 100)
- **Sort**: Ascending by createdDate (descending'e değişebilir)
- **Search**: Case-insensitive substring match

---

---

## 🎯 Hata Kodları & Mesajları

| Kod | HTTP Status | Mesaj | Çözüm |
|-----|-------------|-------|-------|
| ERR-CUST-001 | 409 | Email already exists | Başka bir email kullanın |
| ERR-CUST-002 | 401 | Invalid credentials | Email/şifre kontrol edin |
| ERR-PROD-001 | 404 | Product not found | Ürün ID'sini kontrol edin |
| ERR-PROD-002 | 400 | Insufficient stock | Stok yeterliliğini kontrol edin |
| ERR-CART-001 | 400 | Cart is empty | Sepete ürün ekleyin |
| ERR-ORD-001 | 400 | Order cannot be cancelled | Sipariş statüsünü kontrol edin |
| ERR-COMMON-001 | 400 | Validation failed | İstek verisini kontrol edin |
| ERR-COMMON-002 | 500 | Internal server error | Tekrar deneyin |
| ERR-AUTH-001 | 401 | Unauthorized | Oturum açın |
| ERR-AUTH-002 | 403 | Forbidden | Yetkiniz yok |

---

---

## 📋 Veri Tiperleri & Boyutları

| Tip | Boyut | Açıklama |
|-----|-------|---------|
| Long | 8 bytes | Entity ID'leri |
| String | Variable | Email (max 255), Telefon (10-15) |
| Double | 8 bytes | Parasal değerler (price, total) |
| Integer | 4 bytes | Sayısal değerler (quantity, stock) |
| Boolean | 1 bit | Flag'ler (isActive, isFeatured) |
| LocalDateTime | - | Tarih-saat bilgileri |
| Enum | - | Statüs bilgileri |

---

---

## 🔄 İş Akışı (Business Workflows)

### 1. Müşteri Kaydı → Ürün Satın Alma → Sipariş

```
1. Müşteri Kaydı
   ├─ Email/Şifre validasyonu
   ├─ Müşteri oluşturma
   └─ Otomatik Sepet oluşturma

2. Ürün Seçimi
   ├─ Kategori/Ürün görüntüleme
   ├─ Stok kontrolü
   └─ Sepete ekleme

3. Checkout
   ├─ Sevkiyat adresi girişi
   ├─ Siparişe dönüştürme
   ├─ Ödeme işlemi
   └─ Sipariş onaylama

4. Sipariş Yönetimi
   ├─ Stok azaltma
   ├─ Sipariş statüsü güncelleme
   ├─ Müşteri bilgilendirme
   └─ Gönderim takibi
```

---

---

## 📝 Dokümantasyon Notları

- **Tarih Formatı**: ISO 8601 (YYYY-MM-DDTHH:MM:SS)
- **Para Birimi**: Türk Lirası (₺) - 2 decimal point
- **Dil**: Türkçe (UI), Bilgisayar kısımları İngilizce
- **Zaman Dilimi**: Europe/Istanbul (UTC+03:00)
- **Şifre Hashing**: BCrypt (Spring Security)
- **Database**: H2 (Development), PostgreSQL (Production önerilir)

---

---

**Son Güncelleme**: 2026-06-17
**Versiyon**: 1.0
**Hazırlayan**: Senior Business Analyst
**Durum**: Onay Beklemede ✋
