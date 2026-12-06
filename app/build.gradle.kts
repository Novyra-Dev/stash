plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
    id("com.google.devtools.ksp")
    id("com.google.dagger.hilt.android")
}
android {
    namespace = "dev.stash.app"
    compileSdk = 35
    defaultConfig {
        applicationId = "dev.stash.app"
        resValue("string", "app_package", "dev.stash.app") // used by launcher shortcuts
        minSdk = 26; targetSdk = 35
        versionCode = 14; versionName = "0.4.5"
        // Phones are ARM. Dropping x86 (emulator-only) native libraries makes the APK smaller.
        ndk { abiFilters += listOf("arm64-v8a", "armeabi-v7a") }
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    // Signing key comes from the environment (GitHub secrets), never from the repository, so it stays private.
    // With the same key on every build, a new APK installs over the old one (an update) without uninstalling.
    // Without the key (local build, forks) the normal debug key is used and everything still builds.
    val keyFile = System.getenv("KEYSTORE_FILE")
    val haveKey = keyFile != null && file(keyFile).exists()
    signingConfigs {
        if (haveKey) create("fixed") {
            storeFile = file(keyFile!!)
            storePassword = System.getenv("KEYSTORE_PASSWORD")
            keyAlias = System.getenv("KEY_ALIAS")
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }
    buildTypes {
        debug { if (haveKey) signingConfig = signingConfigs.getByName("fixed") }
        release {
            // Always signed: without a fixed key the release APK uses the debug key.
            // An unsigned release APK cannot be installed ("package appears to be invalid").
            signingConfig = if (haveKey) signingConfigs.getByName("fixed") else signingConfigs.getByName("debug")
            isMinifyEnabled = true; isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true; resValues = true }
    dependenciesInfo { includeInApk = false; includeInBundle = false } // F-Droid friendly
}
android.sourceSets.getByName("androidTest").assets.srcDirs(files("$projectDir/schemas"))
ksp { arg("room.schemaLocation", "$projectDir/schemas") }
dependencies {
    val room = "2.6.1"
    implementation(platform("androidx.compose:compose-bom:2024.09.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.activity:activity-compose:1.9.2")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.6")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.6")
    implementation("androidx.room:room-runtime:$room")
    implementation("androidx.room:room-ktx:$room")
    ksp("androidx.room:room-compiler:$room")
    implementation("com.google.dagger:hilt-android:2.52")
    ksp("com.google.dagger:hilt-compiler:2.52")
    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")
    // On-device OCR (bundled Latin model, works fully offline)
    implementation("com.google.mlkit:text-recognition:16.0.1")
    implementation("androidx.exifinterface:exifinterface:1.3.7")
    implementation("androidx.datastore:datastore-preferences:1.1.1")
    implementation("androidx.biometric:biometric:1.1.0")
    implementation("androidx.fragment:fragment-ktx:1.8.3")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.room:room-testing:$room")
    androidTestImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.1")
}
