
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.deadcoder.kalarflix"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.deadcoder.kalarflix"
        minSdk = 23
        targetSdk = 28
        versionCode = 9
        versionName = "9.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}
