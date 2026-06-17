# E-Ticaret Uygulaması - Kurulum ve Çalıştırma Rehberi

## 📋 İçindekiler
- [Sistem Gereksinimleri](#sistem-gereksinimleri)
- [Kurulum](#kurulum)
- [Çalıştırma](#çalıştırma)
- [Erişim Adresleri](#erişim-adresleri)
- [API Örnekleri](#api-örnekleri)
- [Database Yönetimi](#database-yönetimi)

---

## 🔧 Sistem Gereksinimleri

- **Java**: JDK 17 veya üzeri
- **Maven**: 3.8.1 veya üzeri
- **Git**: Son sürüm
- **Terminal/CMD**: İsteğe bağlı

---

## 📥 Kurulum

### 1. Projeyi Klonlayın

```bash
cd c:\EtiyaAkademi\etradeappbackend\etradeappbackend
```

### 2. Maven Dependency'lerini İndirin

```bash
mvn clean install
```

Bu komut:
- Tüm bağımlılıkları indirir
- Projeyi compile eder
- Test'leri çalıştırır (varsa)
- JAR dosyası oluşturur

### 3. Veritabanı Dizinini Oluşturun

Proje otomatik olarak veritabanı dosyasını oluşturacaktır:
```
./data/etradedb.mv.db
```

Manual olarak oluşturmak için:
```bash
mkdir data
```

---

## ▶️ Çalıştırma

### Seçenek 1: IDE (VS Code / IntelliJ) İle

**VS Code:**
1. VS Code'u açın
2. Proje klasörünü açın: `File → Open Folder`
3. `EtradeappbackendApplication.java` dosyasını bulun
4. `Run` düğmesine basın veya `F5` tuşuna basın

**IntelliJ:**
1. Projeyi açın
2. `EtradeappbackendApplication` sınıfına sağ tıklayın
3. `Run 'EtradeappbackendApplication'` seçeneğini tıklayın

### Seçenek 2: Terminal İle (Maven)

```bash
mvn spring-boot:run
```

### Seçenek 3: JAR Dosyası İle

```bash
# Oluştur
mvn clean package

# Çalıştır
java -jar target/etradeappbackend-0.0.1-SNAPSHOT.jar
```

### Seçenek 4: PowerShell İle

```powershell
# PowerShell'i yönetici olarak açın, sonra:
mvn spring-boot:run
```

---

## 🌐 Erişim Adresleri

### 1. **Swagger/OpenAPI Dokümantasyonu**

```
http://localhost:8080/swagger-ui.html
```

✨ **Özellikler:**
- Tüm API endpoints'lerinin dokümantasyonu
- Try it out butonları ile live test
- Request/Response şemaları
- Error kodları ve açıklamaları

### 2. **OpenAPI JSON Spec**

```
http://localhost:8080/v3/api-docs
```

### 3. **H2 Database Console**

```
http://localhost:8080/h2-console
```

**Bağlantı Bilgileri:**
```
JDBC URL    : jdbc:h2:file:./data/etradedb
Username    : sa
Password    : (boş - enter tuşuna basın)
```

✨ **Yapabilecekleriniz:**
- SQL sorguları yazma ve çalıştırma
- Tablo yapısını görme
- Verileri görüntüleme/değiştirme
- Backup alma

### 4. **API Root Endpoint**

```
http://localhost:8080/api/v1/
```

---

## 📡 API Örnekleri

### Müşteri Modülü

#### 1. Yeni Müşteri Kaydı

```bash
POST /api/v1/customers/register
Content-Type: application/json

{
  "firstName": "Ahmet",
  "lastName": "Yilmaz",
  "email": "ahmet@example.com",
  "password": "SecurePass123",
  "phoneNumber": "5551234567",
  "address": "Bağdat Cad. No:123",
  "city": "Istanbul",
  "district": "Kadikoy",
  "postalCode": "34700",
  "country": "Turkey"
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "Müşteri başarıyla kaydedildi",
  "data": {
    "customerId": 1,
    "firstName": "Ahmet",
    "email": "ahmet@example.com",
    "isActive": true,
    "createdDate": "2026-06-17T10:30:00"
  },
  "timestamp": "2026-06-17T10:30:00",
  "statusCode": 201
}
```

#### 2. Müşteri Girişi

```bash
POST /api/v1/customers/login?email=ahmet@example.com&password=SecurePass123
```

#### 3. Müşteri Bilgisini Getir

```bash
GET /api/v1/customers/1
```

---

### Kategori Modülü

#### 1. Kategori Oluştur

```bash
POST /api/v1/categories
Content-Type: application/json

{
  "categoryName": "Elektronik",
  "description": "Elektronik ürünleri",
  "displayOrder": 1
}
```

#### 2. Ana Kategorileri Getir

```bash
GET /api/v1/categories/main
```

#### 3. Altcategorileri Getir

```bash
GET /api/v1/categories/1/subcategories
```

---

### Ürün Modülü

#### 1. Ürün Oluştur

```bash
POST /api/v1/products
Content-Type: application/json

{
  "productName": "Samsung 55\" 4K TV",
  "productCode": "SAMSUNG-55-4K-2026",
  "description": "Yüksek çözünürlüklü akıllı TV",
  "categoryId": 1,
  "price": 8999.99,
  "discountPrice": 7999.99,
  "brand": "Samsung",
  "stockQuantity": 50,
  "minStockLevel": 10
}
```

#### 2. Ürün Ara

```bash
GET /api/v1/products/search?name=Samsung
```

#### 3. Öne Çıkan Ürünleri Getir

```bash
GET /api/v1/products/featured
```

#### 4. Kategoriye Göre Ürünleri Getir

```bash
GET /api/v1/products/category/1
```

---

### Sipariş Modülü

#### 1. Sepet Oluştur/Al

```bash
GET /api/v1/carts/customer/1
```

#### 2. Sepete Ürün Ekle

```bash
POST /api/v1/carts/1/items
Content-Type: application/json

{
  "productId": 1,
  "quantity": 2
}
```

#### 3. Sepet Özetini Getir

```bash
GET /api/v1/carts/1/summary
```

Response:
```json
{
  "success": true,
  "message": "Sepet özeti başarıyla getirildi",
  "data": {
    "subtotal": 15999.98,
    "tax": 2879.99,
    "discount": 0.0,
    "total": 18879.97,
    "itemCount": 2
  },
  "statusCode": 200
}
```

#### 4. Sipariş Oluştur

```bash
POST /api/v1/orders?customerId=1
Content-Type: application/json

{
  "cartId": 1,
  "shippingAddress": "Bağdat Cad. No:123",
  "shippingCity": "Istanbul",
  "shippingDistrict": "Kadikoy",
  "shippingPostalCode": 34700,
  "shippingCountry": "Turkey",
  "recipientName": "Ahmet Yilmaz",
  "recipientPhone": "5551234567"
}
```

#### 5. Siparişi Onayla

```bash
POST /api/v1/orders/1/confirm
```

#### 6. Ödeme Statüsünü Güncelle

```bash
PUT /api/v1/orders/1/payment-status?paymentStatus=PAID
```

#### 7. Müşterinin Siparişlerini Getir

```bash
GET /api/v1/orders/customer/1
```

---

## 💾 Database Yönetimi

### H2 Console Kullanarak

1. **H2 Console'a Erişin:**
   ```
   http://localhost:8080/h2-console
   ```

2. **Tüm Müşterileri Görüntüle:**
   ```sql
   SELECT * FROM CUSTOMER;
   ```

3. **Tüm Ürünleri Görüntüle:**
   ```sql
   SELECT * FROM PRODUCT;
   ```

4. **Tüm Siparişleri Görüntüle:**
   ```sql
   SELECT * FROM "ORDER";
   ```

5. **Müşteri Sayısını Kontrol Et:**
   ```sql
   SELECT COUNT(*) as total_customers FROM CUSTOMER;
   ```

6. **Tüm Verileri Temizle (Test için):**
   ```sql
   TRUNCATE TABLE ORDER_ITEM;
   TRUNCATE TABLE "ORDER";
   TRUNCATE TABLE CART_ITEM;
   TRUNCATE TABLE CART;
   TRUNCATE TABLE PRODUCT;
   TRUNCATE TABLE CATEGORY;
   TRUNCATE TABLE CUSTOMER;
   ```

### Veritabanı Dosyasını Sıfırla

Veritabanını tamamen sıfırlamak için:

```bash
# Proje çalışmıyor durumdaysa
rm -r data/

# Veya Windows CMD'de
rmdir /s data

# Sonra yeniden başlatın - otomatik oluşturulacak
mvn spring-boot:run
```

---

## 🧪 Hızlı Test

### 1. Tüm Endpoints'leri Kontrol Etme

Swagger'a gidip "Try it out" düğmesini kullanarak:
- POST, GET, PUT, DELETE işlemleri test edin
- Request body'leri girin
- Response'ları görün

### 2. cURL İle Test

```bash
# Müşteri kaydı
curl -X POST http://localhost:8080/api/v1/customers/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Test",
    "lastName": "User",
    "email": "test@example.com",
    "password": "Test123456",
    "phoneNumber": "5551234567",
    "address": "Test Address",
    "city": "Istanbul",
    "district": "Test",
    "postalCode": "34000",
    "country": "Turkey"
  }'
```

### 3. Postman İle Test

1. Postman'i açın
2. `Import` → `Link` seçeneğini tıklayın
3. URL'ye yazın: `http://localhost:8080/v3/api-docs`
4. Import edin
5. Tüm endpoints otomatik olarak yüklenecek

---

## 🔍 Sorun Giderme

### Hata: "Port 8080 Already in Use"

```bash
# Port'u değiştir
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=9090"
```

### Hata: "H2 Connection Failed"

```bash
# Veritabanı dosyasını sıfırla
rm -r data/
```

### Swagger Sayfası Açılmıyor

1. `http://localhost:8080/swagger-ui.html` adresini kontrol edin
2. Tarayıcı cache'ini temizleyin (Ctrl+Shift+Delete)
3. Projeyi yeniden başlatın

### Veritabanı Tabloları Oluşturulmadı

```bash
# application.properties'de kontrol edin
spring.jpa.hibernate.ddl-auto=update

# DDL debug'u etkinleştirin
logging.level.org.hibernate.SQL=DEBUG
```

---

## 📚 Önemli Dosyalar

| Dosya | Açıklama |
|-------|----------|
| `src/main/resources/application.properties` | Ana konfigürasyon |
| `pom.xml` | Maven bağımlılıkları |
| `src/main/java/com/etiya/etradeappbackend/` | Kaynak kod |
| `data/etradedb.mv.db` | Veritabanı dosyası |

---

## 🚀 Deployment Tavsiyeler

### Production İçin

1. **DDL'i disable edin:**
   ```properties
   spring.jpa.hibernate.ddl-auto=validate
   ```

2. **H2 Console'u disable edin:**
   ```properties
   spring.h2.console.enabled=false
   ```

3. **SQL Logging'i disable edin:**
   ```properties
   spring.jpa.show-sql=false
   logging.level.org.hibernate.SQL=INFO
   ```

4. **Password'u güçlendir:**
   ```properties
   spring.datasource.password=YourSecurePassword
   ```

5. **Production Database Kullan:**
   ```properties
   # MySQL, PostgreSQL vb. yerine H2 kullanabilirsiniz
   # ama Production ortamında başka veritabanı önerilir
   ```

---

## 📞 Destek

Sorun yaşarsanız:

1. Swagger sayfasında API'nin çalıştığını kontrol edin
2. H2 Console'de veritabanı bağlantısını test edin
3. Logs'u kontrol edin (application.properties'de logging level'ı DEBUG'a ayarlayın)
4. Maven cache'ini temizleyin: `mvn clean install`

---

## 📝 Notlar

- **Tüm API'ler REST standartlarına uygun çalışır**
- **Tüm response'lar JSON formatındadır**
- **Error handling global olarak yapılır**
- **Authentication: Şu an basit email/password ile yapılır**
- **Database: Development ortamı için H2 kullanılır**

---

**Son Güncelleme:** 2026-06-17  
**Versiyon:** 1.0.0  
**Geliştirici:** Senior Java Developer @ Etiya Akademi
