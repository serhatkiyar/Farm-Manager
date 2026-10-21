# Çiftlik Yönetim Sistemi (Farm Manager)

Java ve JavaFX kullanılarak geliştirilmiş masaüstü çiftlik ve büyükbaş/küçükbaş hayvan takip uygulaması.

## Özellikler

- **Genel Bakış (Dashboard):** İnek, koyun ve keçi sayıları, sağlık durumu dağılım grafiği (PieChart) ve ağılların anlık doluluk oranları.
- **Hayvan Sorgulama ve Filtreleme:** Küpe numarası (`TR-CW-1000`, `TR-SP-1000`, `TR-GT-1000`), tür, cinsiyet, sağlık durumu, ağıl konumu ve canlı ağırlık aralığına göre çoklu filtreleme.
- **Hayvan Ekleme / Silme:** Tür bazlı otomatik küpe numarası üretimi, kapasite kontrolü ve küpe numarası ile önizlemeli kayıt silme.
- **Ağıl Yönetimi ve Transfer:** Yeni ağıl oluşturma, ağıl bazlı hayvan listesi ve ağıllar arası hayvan transferi.
- **Aşı Takibi:** Küpe numarası üzerinden hayvan sorgulama ve aşı kaydı (Şap, Bruselloz, Enterotoksemi, Şarbon, Tetanoz).

## Kurulum ve Çalıştırma

### 1. Hazır Sürüm (Releases) ile Çalıştırma
Sağ menüdeki **[Releases](../../releases)** bölümünden sisteminize uygun paketi indirebilirsiniz:

- **`FarmManager-v1.1.0-Windows-x64.zip` (Önerilen - Java Gerektirmez):** Arşivi çıkartıp içindeki `FarmManager.exe` dosyasına çift tıklayarak doğrudan çalıştırabilirsiniz (gömülü Java çalışma zamanı içerir).
- **`FarmManager-v1.1.0.exe`:** Tek dosya Windows çalıştırılabilir uygulaması (Java 21+ kurulu sistemler için).
- **`FarmManager-v1.1.0.jar`:** Tüm platformlarda terminalden veya çift tıklayarak çalıştırılabilir paket:

```bash
java -jar FarmManager-v1.1.0.jar
```

> **Varsayılan Giriş Bilgileri:**
> - **Kullanıcı Adı:** `admin`
> - **Şifre:** `Ruhi1234` (veya `admin`)

### 2. Kaynak Koddan Derleme

```bash
./mvnw clean javafx:run
```

Çalıştırılabilir JAR üretmek için:

```bash
./mvnw clean package
```

## Ekran Görüntüleri

### Ana Menü
![Anamenü](https://github.com/user-attachments/assets/9abf7c84-9d6e-4ef5-a31a-6a7d15c8b262)

### Hayvan Sorgulama Ekranı
![Hayvan Sorgulama Ekranı](https://github.com/user-attachments/assets/9bc7ecbc-dbb9-45c3-b1f1-7b6d4311d2d3)
