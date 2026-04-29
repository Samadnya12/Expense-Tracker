plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.google.devtools.ksp)

}

android {

    defaultConfig {
        //noinspection WrongGradleMethod
        ksp {
//            arg("room.schemaLocation", "$projectDir/schemas")
            arg("room.generateKotlin", "true")
        }
    }
    namespace = "com.apptest.expenses"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }
    buildFeatures {
        viewBinding = true
    }
    defaultConfig {
        applicationId = "com.apptest.expenses"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
//    sourceSets {
//        getByName("main") {
//            // This covers everything KSP outputs for your Room and Binding
//            java.srcDirs(
//                "build/generated/ksp/main/kotlin",
//                "build/generated/ksp/main/java"
//            )
//        }
//        getByName("debug") {
//            java.srcDirs(
//                "build/generated/ksp/debug/kotlin",
//                "build/generated/ksp/debug/java"
//            )
//        }
//    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    val roomversion = "2.6.1"
    implementation("androidx.room:room-runtime:$roomversion")
    implementation("androidx.room:room-ktx:$roomversion")
    ksp("androidx.room:room-compiler:$roomversion") // or ksp
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
    implementation(libs.room.runtime)

}