# Proyek Demonstrasi: E-commerce Backend dengan Microservices

## Tujuan Proyek

Proyek ini dibuat sebagai **studi kasus dan portofolio** untuk proses seleksi kerja. Tujuannya adalah untuk mendemonstrasikan pemahaman dalam merancang dan mengimplementasikan sistem backend yang tangguh dan skalabel menggunakan arsitektur microservices dengan Java dan Spring Boot.

## Deskripsi Singkat

Proyek ini adalah implementasi backend untuk aplikasi e-commerce. Fungsionalitas dibagi menjadi beberapa layanan yang independen, di mana setiap layanan bertanggung jawab atas domain bisnis yang spesifik.

## Arsitektur & Desain

Arsitektur proyek ini mengadopsi pola **Microservices**. Terdapat tiga layanan utama:

1.  **`userservice`**: Mengelola data dan otentikasi pengguna.
2.  **`productservice`**: Mengelola katalog produk dan kategori.
3.  **`orderservice`**: Mengelola pesanan, yang berinteraksi dengan layanan lain untuk validasi data.

Setiap layanan mengekspos **RESTful API** untuk komunikasi dan menerapkan **Layered Architecture** (Controller, Service, Repository) untuk pemisahan tanggung jawab yang jelas.

## Kemampuan yang Didemonstrasikan

-   **Desain Arsitektur Microservices**: Memecah aplikasi monolitik menjadi layanan-layanan yang lebih kecil dan terfokus.
-   **Pengembangan RESTful API**: Merancang endpoint API yang bersih dan intuitif untuk interaksi antar-layanan.
-   **Object-Relational Mapping (ORM)**: Menggunakan Spring Data JPA untuk berinteraksi dengan database secara efisien.
-   **Prinsip Desain**: Menerapkan prinsip *Separation of Concerns* melalui arsitektur berlapis.
-   **Manajemen Proyek & Dependensi**: Menggunakan Maven untuk mengelola dependensi dan siklus hidup build proyek.

## Teknologi yang Digunakan

-   **Java 17**
-   **Spring Boot 3**
-   **Spring Web** (untuk RESTful API)
-   **Spring Data JPA** (untuk interaksi database)
-   **Maven**

## Prasyarat

-   JDK (Java Development Kit) versi 17 atau yang lebih baru.
-   Apache Maven.
-   Database (misalnya PostgreSQL, MySQL, atau H2).

## Cara Menjalankan Proyek

Setiap layanan harus dijalankan secara independen di terminal yang berbeda.

1.  **Clone Repositori**:
    ```bash
    git clone <URL_REPOSITORI_ANDA>
    cd e-commerce
    ```

2.  **Jalankan UserService**:
    ```bash
    cd userservice
    mvn spring-boot:run
    ```

3.  **Jalankan ProductService** (di terminal baru):
    ```bash
    cd productservice
    mvn spring-boot:run
    ```

4.  **Jalankan OrderService** (di terminal baru):
    ```bash
    cd orderservice
    mvn spring-boot:run
    ```

## Konfigurasi

File konfigurasi untuk setiap layanan berada di `src/main/resources/application.properties`.

-   **Koneksi Database**: Sesuaikan `spring.datasource.url`, `username`, dan `password`.
-   **Port Server**: Pastikan setiap layanan menggunakan `server.port` yang unik untuk menghindari konflik (misalnya, 8081, 8082, 8083).

Contoh:
```properties
# Untuk userservice
server.port=8081
```
