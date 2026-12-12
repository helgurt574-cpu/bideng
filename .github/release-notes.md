| Sistem | Dosya |
|---|---|
| Windows | `Bideng-1.3.0-windows-x64-setup.exe` |
| macOS (M1–M4) | `Bideng-1.3.0-macos-apple-silicon.dmg` |
| macOS (Intel, macOS 13 Ventura ve sonrası) | `Bideng-1.3.0-macos-intel.dmg` |
| Ubuntu / Debian / Mint | `Bideng-1.3.0-linux-amd64.deb` |
| Diğer Linux | `Bideng-1.3.0-linux-x86_64.AppImage` |
| Android | `Bideng-1.3.0-android.apk` (Google Play'deki sürümle aynı, tüm sesler içinde) |

Yeni: **Kurmancî sesler.** Bideng artık Kurmancî metinleri iki sesle okuyor: **Berfin** ve **Renas**. Ses seçiminden seçilir; internetsiz çalışır.

Android'de Google Play sürümü de dahil her sürüm tüm sesleri içinde getirir; hiçbir ses sonradan indirilmez.

Önceki sürümden: Masaüstü sürümü **taranmış (yalnızca resimden oluşan) PDF'leri** de okur (OCR cihazda, internetsiz).

**macOS'ta ilk açılış:** Paket imzasız olduğu için macOS ilk açılışta uygulamayı engelleyebilir. `.dmg` dosyasını açın, Bideng'i Uygulamalar klasörüne sürükleyin, sonra Uygulamalar'da Bideng'e sağ tıklayıp **Aç**'ı seçin ve çıkan pencerede yine **Aç**'a basın. Olmazsa Terminal'de şunu çalıştırın:

```
xattr -dr com.apple.quarantine /Applications/Bideng.app
```

Kurulum: `Bideng-Kullanim-Kilavuzu.pdf`
