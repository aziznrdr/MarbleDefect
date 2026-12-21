# MarbleDefect

Mermer plakaların fotoğraflarından yüzey kusurlarını tespit eden Android uygulaması.
Kusur türünü, modelin güven yüzdesini ve bir kalite sınıfını (A/B/C) gösterir, sonuçları cihazda saklar.

## Özellikler
- Telefonun kamerasıyla fotoğraf çekme veya galeriden seçme
- TensorFlow Lite modeli ile cihaz üzerinde kusur sınıflandırma (internet gerekmez)
- Kusur türü, güven yüzdesi ve kalite sınıfı gösterimi
- Analizlerin Room veritabanında saklanması
- Geçmiş analizlerin listelenmesi ve uzun basarak silinmesi

## Kusur Sınıfları ve Kalite Sınıfı

| Sınıf | Anlamı | Kalite sınıfı |
|---|---|---|
| saglam | Kusur yok | A |
| leke | Leke | B |
| oyuk | Oyuk / gözenek | B |
| catlak | Çatlak | C |

## Teknolojiler
- Kotlin, XML (Views), MVVM (ViewModel + LiveData)
- Room + KSP
- Navigation Component
- Sistem kamerası (TakePicture + FileProvider) ve galeri seçici
- LiteRT / TensorFlow Lite (MobileNetV3Large tabanlı model)

## Proje Yapısı

```
app/src/main/java/com/example/marbledefect/
├── data/   Room: Analysis, AnalysisDao, AppDatabase
├── ui/     Fragment ve ViewModel sınıfları
├── ml/     DefectClassifier, TFLiteDefectClassifier
└── util/   Yardımcı fonksiyonlar
app/src/main/assets/
├── marble_model.tflite
└── labels.txt
```

## Model
Model, [marble-defect-ml](https://github.com/aziznrdr/marble-defect-ml) reposunda eğitildi
(`v1.0-model`) ve `app/src/main/assets/` içinde kullanılıyor.
Yöntem: derin öğrenmeyle görüntü sınıflandırma (transfer learning).
Test doğruluğu 0.75 (28 görsellik küçük test seti), ayrıntılar ml reposunda.

## Sınırlılıklar
- Model küçük bir veri setiyle eğitildi, farklı ışık ve yüzeylerde sonuçlar hatalı olabilir.
- Doğal mermer damarları çatlakla karışabilir, güven yüzdesi düşer.
- Modelde "bilinmiyor" sınıfı yok, mermer olmayan görsele de bir sınıf verir.

## Test notu
Uygulama emülatörde galeri akışıyla test edildi. Emülatör imajında kamera tanımlı
olmadığında sistem kamerası açılamıyor, bu emülatör kaynaklı bir durumdur. Fotoğraf çekme
için gerçek telefon önerilir.

## Kurulum
1. Repoyu klonla
2. Android Studio ile aç, Gradle sync yap
3. Emülatörde veya telefonda çalıştır (minSdk 24)

APK, Releases bölümünden indirilebilir.

## Diğer Repo
- Model eğitimi: [marble-defect-ml](https://github.com/aziznrdr/marble-defect-ml)

## Sürümler
- v0.1: Uygulama iskeleti, kamera, Room, geçmiş ekranı, sahte analiz
- v1.0: Gerçek TFLite modeli ile entegrasyon