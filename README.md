# Iris Veri Seti Üzerinde PCA ve Aspect-Oriented Programming (AOP) Entegrasyonu

Bu proje, **Java**, **Maven**, **Apache Commons Math** (PCA hesaplamaları için) ve **AspectJ** (AOP loglama ve performans metrikleri için) kullanılarak geliştirilmiş bir akademik yazılım mühendisliği ödevidir.

---

## 🚀 Projenin Amacı ve Özellikleri

1. **Principal Component Analysis (PCA):** 
   - `Iris` veri setinin yüklenmesi ve ön işleme (veri standardizasyonu ve ortalama merkezleme) tabi tutulması.
   - Apache Commons Math kütüphanesi yardımıyla Kovaryans matrisinin hesaplanması.
2. **Aspect-Oriented Programming (AOP - Yönelimli Programlama):**
   - AspectJ kullanılarak servis katmanındaki metotların çalışma sürelerinin (`execution time`) ölçülmesi.
   - Metotların başarı veya hata durumlarının merkezi bir log dosyasına (`pca_aop_project.log`) otomatik olarak kaydedilmesi.

---

## 🛠️ Kullanılan Teknolojiler
* **Dil:** Java (JDK 17+)
* **Proje Yönetimi ve Derleme:** Apache Maven
* **Matematik Kütüphanesi:** Apache Commons Math 3 (`org.apache.commons:commons-math3`)
* **AOP Altyapısı:** AspectJ Runtime (`org.aspectj:aspectjrt`)
* **Geliştirme Ortamı:** Visual Studio Code

---

## 📁 Proje Klasör Yapısı

```text
iris-pca-aop-java/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── meryem/
│                   ├── aop/
│                   │   └── LoggingAndPerformanceAspect.java  # AOP Loglama ve Süre Ölçüm Sınıfı
│                   └── service/
│                       └── IrisPCAProcessor.java             # PCA İşlemleri ve Main Sınıfı
│
├── pca_aop_project.log                                       # Otomatik Oluşan Log Dosyası
└── pom.xml                                                   # Maven Konfigürasyon Dosyası
