# MarbleDefect

Mermer plakaların fotoğraflarından yüzey kusurlarını tespit eden Android uygulaması.

## Özellikler
- Kamera ile fotoğraf çekme veya galeriden seçme (CameraX)
- Kusur türü, güven yüzdesi ve kalite sınıfı (A/B/C) gösterimi
- Analiz sonuçlarının Room veritabanında saklanması
- Geçmiş analizlerin listelenmesi ve silinmesi

## Kusur Sınıfları
`saglam`, `catlak`, `leke`, `oyuk`, `kirik`, `renk_farki`

## Teknolojiler
- Kotlin, XML (Views)
- MVVM (ViewModel + LiveData)
- Room + KSP
- CameraX
- Navigation Component
- TensorFlow Lite (Gün 3'te eklenecek)

## Proje Yapısı