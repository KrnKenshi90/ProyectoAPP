plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.udh.proyectoapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.udh.proyectoapp"
        minSdk = 26          // RNF4: Android 8.0 (API 26) o superior
        targetSdk = 34
        versionCode = 1
        versionName = "1.0-hito1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.recyclerview)
}
