plugins {
    id("com.android.library")
    id("kotlin-parcelize")
    id ("org.jetbrains.kotlin.android")
    id ("kotlin-android")
    id ("kotlin-kapt")
    id ("dagger.hilt.android.plugin")

}

android {
    namespace = "com.codesroots.core"
    compileSdk = 33

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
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
}

dependencies {

    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    // Retrofit & okhttp3
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:logging-interceptor:5.0.0-alpha.2")
    implementation("com.squareup.okhttp3:okhttp:5.0.0-alpha.2")


    // Coroutines
    api ("org.jetbrains.kotlinx:kotlinx-serialization-json:1.3.1")
    api ("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.4")
    api ("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.6.1")
    api ("com.squareup.retrofit2:converter-scalars:2.3.0")

    api ("com.jakewharton.retrofit:retrofit2-kotlin-coroutines-adapter:0.9.2")
    // Hilt
    api("com.google.dagger:hilt-android:2.42")

    kapt ("com.google.dagger:hilt-android-compiler:2.28-alpha")




    // Easy Permissions
    api("pub.devrel:easypermissions:3.0.0")
    //ApolloGraphQL
    implementation("com.apollographql.apollo3:apollo-runtime:3.7.2")

    // optional: if you want to use the normalized cache
    implementation("com.apollographql.apollo3:apollo-normalized-cache-sqlite:3.7.2")
    // optional: if you just want the generated models and parsers and write your own HTTP code/cache code, you can remove apollo-runtime
    // and use apollo-api instead
    implementation("com.apollographql.apollo3:apollo-api:3.7.2")
    implementation("com.squareup.retrofit2:converter-simplexml:2.1.0")



    // optional: if you want to use the normalized cache
    implementation("com.apollographql.apollo3:apollo-normalized-cache-sqlite:3.7.2")
    // optional: if you just want the generated models and parsers and write your own HTTP code/cache code, you can remove apollo-runtime
    // and use apollo-api instead
    implementation("com.apollographql.apollo3:apollo-api:3.7.2")
}