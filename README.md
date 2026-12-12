# Bideng

Çevrimdışı sesli belge okuyucu. PDF, EPUB, Word ve metin belgelerini cihazda, internetsiz seslendirir (Türkçe, Kurmancî, Arapça, Farsça). Taranmış PDF'ler cihazda yazı tanıma (OCR) ile okunur.
Android, Windows, Linux ve macOS.

*Offline document reader with text-to-speech for Android, Windows, Linux and macOS (Turkish, Kurmanji Kurdish, Arabic, Persian).*

## İndir

Kurulum dosyaları: [Releases](../../releases) · Kılavuz: [`docs/kilavuz/Bideng-Kullanim-Kilavuzu.pdf`](docs/kilavuz/Bideng-Kullanim-Kilavuzu.pdf)

## Derleme

JDK 17 gerekir. Tüm sesler her pakete gömülür; kurulan uygulama hiçbir şey indirmez.

```bash
python3 filiz-desktop/tools/prepare_app_resources.py android      # Android ses paketi (voices/)
./gradlew :app:bundleRelease                                      # Android, Google Play (.aab)
./gradlew :app:packageReleaseUniversalApk                         # Android, elden kurulum (.apk)
python3 filiz-desktop/tools/prepare_app_resources.py <windows|macos|macos-intel|linux>
cd filiz-desktop && ./gradlew packageDistributionForCurrentOS      # Windows, Linux, macOS
```

## Lisans

[GPL-3.0-or-later](LICENSE) · Üçüncü taraf bileşenler: [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)
