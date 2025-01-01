buildscript {
    repositories {
        google() // Add Google's Maven repository
        mavenCentral() // Add Maven Central repository
    }
    dependencies {
        // Other dependencies
        classpath ("androidx.navigation:navigation-safe-args-gradle-plugin:2.7.7")
        classpath("com.google.gms:google-services:4.4.2") // Add Safe Args plugin dependency
    }
}

allprojects {
  
}

plugins {
    id ("com.android.application") version "8.1.2" apply false
    id ("org.jetbrains.kotlin.android") version "1.9.0" apply false
    id ("com.android.library") version "8.1.2" apply false
    id ("com.google.dagger.hilt.android") version "2.51.1" apply false
    id ("org.jetbrains.kotlin.plugin.serialization") version "1.6.21"

    // Add the dependency for the Google services Gradle plugin
    id("com.google.gms.google-services") version "4.4.2" apply false
}
