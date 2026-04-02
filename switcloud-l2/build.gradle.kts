@file:Suppress("UnstableApiUsage")

import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
}
val androidMinSdk = 28
val androidSdk = 36
val androidNdk = "27.2.12479018"
val androidCmake = "3.31.6"

android {
    namespace = "io.switstack.switcloud.switcloudl2"
    compileSdk = androidSdk
    version = "2.0.0"

    defaultConfig {
        minSdk = androidMinSdk
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        externalNativeBuild {
            cmake {
                // TODO set your own android_toolchain.cmake file
                // arguments("-DCMAKE_TOOLCHAIN_FILE=android_toolchain.cmake")
                // 16 KB alignment
                arguments += listOf("-DANDROID_SUPPORT_FLEXIBLE_PAGE_SIZES=ON")
            }
        }

        ndk {
            abiFilters += listOf("x86", "x86_64", "armeabi-v7a", "arm64-v8a")
        }
    }

    ndkVersion = androidNdk

    externalNativeBuild {
        cmake {
            // TODO set your own path/to/CMakeLists.txt file
            // path("path/to/CMakeLists.txt")
            version = androidCmake
        }
    }

    buildTypes {
        buildTypes {
            getByName("release") {
                isMinifyEnabled = true
                proguardFiles(
                    getDefaultProguardFile("proguard-android-optimize.txt"),
                    "proguard-rules.pro"
                )
            }

            getByName("debug") {
            }
        }
    }

    buildFeatures {
        buildConfig = true
    }

    flavorDimensions += "l2"

    productFlavors {
        create("std") {
            dimension = "l2"
        }

        create("virtualcard") {
            dimension = "l2"
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_21)
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.18.0")

    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    androidTestImplementation("io.mockk:mockk-android:1.14.9")
    androidTestImplementation("io.github.z4kn4fein:semver:3.0.0")

    /* Coroutines */
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.2")
    androidTestImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
}

tasks.withType<Test> {
    useJUnitPlatform()
}