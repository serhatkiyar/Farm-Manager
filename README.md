# Çiftlik Yönetim Sistemi (Farm Manager)

Java ve JavaFX ile geliştirdiğim masaüstü çiftlik ve hayvan takip uygulaması.

## Özellikler

- Ağıl doluluk oranları, hayvan sayıları ve sağlık durumu grafiği
- Küpe numarası, tür, cinsiyet, sağlık durumu, ağıl ve ağırlığa göre filtreleme
- Otomatik küpe numarası üretimi ile hayvan ekleme ve silme
- Ağıl oluşturma ve ağıllar arası hayvan transferi
- Hayvanlar için aşı kaydı oluşturma

## Çalıştırma

[Releases](../../releases) kısmından güncel sürümü indirebilirsiniz:

- `FarmManager-v1.1.0-Windows-x64.zip`: İçinde Java çalışma zamanı (JRE) bulunur, arşivden çıkarıp `FarmManager.exe` ile doğrudan çalıştırabilirsiniz.
- `FarmManager-v1.1.0.exe`: Bilgisayarında Java 21+ kurulu olanlar için tek dosya uygulama.
- `FarmManager-v1.1.0.jar`: Terminalden çalıştırmak için:

```bash
java -jar FarmManager-v1.1.0.jar
```

Giriş bilgileri:
- Kullanıcı adı: `admin`
- Şifre: `Ruhi1234`

Kaynak koddan çalıştırmak için:

```bash
./mvnw clean javafx:run
```

## Ekran Görüntüleri

<h1>Hayvan Sorgulama Ekranı</h1>

![Ekran görüntüsü 2024-12-23 150633](https://github.com/user-attachments/assets/9bc7ecbc-dbb9-45c3-b1f1-7b6d4311d2d3)

<h1>Anamenü</h1>

![Ekran görüntüsü 2024-12-23 150452](https://github.com/user-attachments/assets/9abf7c84-9d6e-4ef5-a31a-6a7d15c8b262)
