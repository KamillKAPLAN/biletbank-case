# ✈️ BiletBank Task Çalışması

Bu proje, uçuş verilerini sağlayan harici **SOAP servislerini** (FlightProviderA ve FlightProviderB) entegre eden ve bu verileri **REST API** üzerinden sunan bir **Spring Boot** uygulamasıdır.

Amaç; birden fazla uçuş sağlayıcısından gelen sonuçları tek bir noktadan toplamak, loglamak ve istemcilere standart bir REST arayüzü sunmaktır.

---

## 🚀 Başlangıç

Uygulamayı yerel ortamınızda (**local**) çalıştırmak için aşağıdaki adımları takip edebilirsiniz.

---

## 📋 Ön Gereksinimler

Aşağıdaki araçların sisteminizde kurulu olması gerekmektedir:

* **Java JDK 11+**
* **Maven**
* **PostgreSQL**

---

## 🛠 Kurulum ve Çalıştırma

### 1️⃣ Projeyi Klonlayın

```bash
git clone <repo-adresi>
cd <proje-klasoru>
```

---

### 2️⃣ Veritabanı Ayarları

Aşağıdaki dosyada kendi **local PostgreSQL** bilgilerinizi güncelleyiniz:

```
/bilet-bank/src/main/resources/application.properties
```

Örnek ayarlar:

```properties
spring.datasource.username=postgres
spring.datasource.password=1
```

> ⚠️ **Not:** PostgreSQL servisinizin çalışır durumda olduğundan emin olun.

---

### 3️⃣ Bağımlılıkları Yükleyin ve Derleyin

```bash
mvn clean install
```

---

### 4️⃣ Uygulamayı Başlatın

IDE üzerinden veya terminal aracılığıyla aşağıdaki komut ile uygulamayı başlatabilirsiniz:

```bash
mvn spring-boot:run
```

Uygulama varsayılan olarak **8080** portunda ayağa kalkacaktır.

---

## 📡 API Kullanımı

Uygulama çalıştığında aşağıdaki **2 adet REST endpoint** aktif hale gelir.

---

### 🔍 1. Uçuş Arama

Tüm uçuş sağlayıcılarından (FlightProviderA & FlightProviderB) gelen sonuçları listeler.

* **URL:**

```
POST http://localhost:8080/api/flights/search
```

* **Request Body:**

```json
{
  "origin": "IST",
  "destination": "COV",
  "departuredatetime": "2025-12-25T22:10:00"
}
```

---

### 💰 2. En Ucuz Uçuşu Bulma

Sağlayıcılardan dönen uçuşlar arasından **en uygun fiyatlı** olanı filtreler.

* **URL:**

```
POST http://localhost:8080/api/flights/search/cheapest
```

* **Request Body:**

```json
{
  "origin": "IST",
  "destination": "COV",
  "departuredatetime": "2025-12-25T22:10:00"
}
```

---

## 🏗 Veritabanı ve Loglama

Uygulama, veritabanı işlemlerini otomatik olarak yönetmektedir.

### 🗄 Otomatik Veritabanı Oluşturma

* Uygulama ilk kez ayağa kalktığında
* PostgreSQL üzerinde **bilet_bank_db** adında bir veritabanı yoksa
* Otomatik olarak oluşturulur.

### 🧾 Loglama Yapısı

* **flight_logs** adlı tablo oluşturulur
* Her gelen **Request** ve dönen **Response**
* İşlem takibi ve izlenebilirlik amacıyla bu tabloda saklanır

### 🔄 Veri Kaynağı

* Uçuş verileri
* **FlightProviderA** ve **FlightProviderB** SOAP servislerinden
* **Eş zamanlı (concurrent)** olarak alınmaktadır.

---

## 🧰 Kullanılan Teknolojiler

* **Java**
* **Spring Boot**
* **Maven** (Bağımlılık Yönetimi)
* **PostgreSQL** (Veritabanı)
* **SOAP & REST** (Servis Entegrasyonları)

---

## ✅ Notlar

* Proje, genişletilebilir servis mimarisi göz önünde bulundurularak tasarlanmıştır.
* Yeni uçuş sağlayıcıları kolayca eklenebilir.
* Loglama sayesinde tüm entegrasyon süreçleri izlenebilir durumdadır.

---

✉️ Herhangi bir sorunuz veya geliştirme öneriniz için iletişime geçebilirsiniz.

**İyi çalışmalar! 🚀**
