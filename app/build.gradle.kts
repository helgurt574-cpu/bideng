import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.filiz"
    compileSdk = 36
    buildToolsVersion = "36.0.0"

    defaultConfig {
        // Play Store kimliği; yayınlandıktan sonra değiştirilemez
        applicationId = "app.bideng.reader"
        minSdk = 24
        targetSdk = 36
        versionCode = 4
        versionName = "1.3.0"

        ndk {
            abiFilters += "arm64-v8a"
        }
    }

    // Play Store yükleme anahtarı depo dışında durur (~/bideng-imza/keystore.properties).
    // Dosya yoksa (ör. CI) sürüm derlemesi hata ayıklama anahtarıyla imzalanır.
    val uploadKeyFile = rootProject.file("keystore.properties").takeIf { it.exists() }
        ?: File(System.getProperty("user.home"), "bideng-imza/keystore.properties").takeIf { it.exists() }
    signingConfigs {
        if (uploadKeyFile != null) {
            val keyProps = Properties().apply { uploadKeyFile.inputStream().use { load(it) } }
            create("upload") {
                storeFile = file(keyProps.getProperty("storeFile"))
                storePassword = keyProps.getProperty("storePassword")
                keyAlias = keyProps.getProperty("keyAlias")
                keyPassword = keyProps.getProperty("keyPassword")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    // Her sürüm tüm seslerle gelir, hiçbir şey indirilmez. Ses modelleri install-time "voices" paketinde:
    // Play'deki AAB'de ayrı paket olarak kurulur (temel modülün 200 MB sınırı aşılmaz), elden dağıtılan
    // evrensel APK'da (packageReleaseUniversalApk) içine gömülür. Önce: prepare_app_resources.py android
    assetPacks += listOf(":voices")

    buildTypes {
        getByName("release") {
            isMinifyEnabled = false
            isShrinkResources = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.findByName("upload") ?: signingConfigs.getByName("debug")
        }
    }
}

ksp {
    arg("room.schemaLocation", "$projectDir/schemas")
}

dependencies {
    val roomVersion = "2.6.1"
    val kotlinVersion = "2.0.20"

    implementation("org.jetbrains.kotlin:kotlin-stdlib:$kotlinVersion")
    implementation("androidx.room:room-runtime:$roomVersion")
    ksp("androidx.room:room-compiler:$roomVersion")
    implementation("com.tom-roush:pdfbox-android:2.0.27.0")
    implementation("org.apache.poi:poi-scratchpad:3.17")
    implementation("com.rmtheis:tess-two:9.1.0")
}
