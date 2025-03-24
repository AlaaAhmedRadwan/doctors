plugins {
    id("com.android.application")
    id("kotlin-parcelize")
    id ("org.jetbrains.kotlin.android")
    id ("kotlin-android")
    id ("kotlin-kapt")
    id ("dagger.hilt.android.plugin")
    id("androidx.navigation.safeargs.kotlin")
    id ("kotlinx-serialization")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.codesroots.doctors"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.codesroots.doctors"
        minSdk = 24
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"

        buildConfigField("String", "BASE_URL", "\"https://imake-app.com:4001/api/\"")

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    packagingOptions {
        exclude("META-INF/gradle/incremental.annotation.processors")
    }
    buildFeatures {
        viewBinding = true
        dataBinding = true
    }
}


dependencies {

    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
    implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

    implementation(project(mapOf("path" to ":domain")))

    // Easy Permissions
    api("pub.devrel:easypermissions:3.0.0")

    implementation(project(mapOf("path" to ":data")))
    implementation(project(mapOf("path" to ":core")))
    implementation("com.google.android.gms:play-services-base:18.4.0")
    implementation("com.google.firebase:firebase-crashlytics-buildtools:3.0.2")
    implementation("com.google.firebase:firebase-auth:23.0.0")
    implementation ("com.google.android.gms:play-services-auth:21.2.0")
    implementation("com.google.firebase:firebase-messaging-ktx:24.1.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    implementation("com.intuit.sdp:sdp-android:1.0.6")

    // Retrofit
    implementation ("com.squareup.retrofit2:retrofit:2.9.0")
    implementation ("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.jakewharton.retrofit:retrofit2-kotlinx-serialization-converter:0.8.0")
    implementation ("org.jetbrains.kotlinx:kotlinx-serialization-json:1.2.2")

    implementation ("io.github.chaosleung:pinview:1.4.4")
    // Hilt

    implementation ("com.google.dagger:hilt-android:2.51.1")
    kapt ("com.google.dagger:hilt-compiler:2.51.1")

    // UI

    implementation ("com.github.ybq:Android-SpinKit:1.4.0")
    implementation ("com.airbnb.android:lottie:3.4.0")
    implementation ("de.hdodenhof:circleimageview:3.1.0")
    implementation ("com.anton46:stepsview:0.0.2")

    implementation ("jp.wasabeef:glide-transformations:4.3.0")

    implementation ("com.github.zhpanvip:viewpagerindicator:1.2.3")
    implementation ("com.google.android.flexbox:flexbox:3.0.0")
    implementation ("android.arch.navigation:navigation-fragment-ktx:1.0.0")
    implementation ("com.google.android.gms:play-services-maps:18.0.2")
    implementation ("com.github.PhilJay:MPAndroidChart:v3.1.0")
    implementation  ("com.google.android.gms:play-services-auth:20.4.1")
    implementation ("androidx.biometric:biometric:1.1.0")
    implementation ("androidx.biometric:biometric:1.2.0-alpha05")
    implementation ("com.hbb20:ccp:2.5.0")
}
// Allow references to generated code
kapt {
    correctErrorTypes = true
}