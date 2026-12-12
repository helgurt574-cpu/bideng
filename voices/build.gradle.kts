// Ses modelleri (model.onnx) için install-time asset pack. İçerik depoda değildir:
// python3 filiz-desktop/tools/prepare_app_resources.py android  ->  voices/src/main/assets/tts/<ses>/model.onnx
// tokens.txt dosyaları temel modülde (app/src/main/assets/tts/<ses>/) kalır; iki klasör kurulunca birleşir.
plugins {
    id("com.android.asset-pack")
}

assetPack {
    packName.set("voices")
    dynamicDelivery {
        deliveryType.set("install-time")
    }
}
