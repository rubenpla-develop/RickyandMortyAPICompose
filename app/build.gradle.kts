plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.spotless)
    id("org.jetbrains.kotlin.kapt")
    alias(libs.plugins.android.junit5)
}

android {
    namespace = "com.rickandmortyapi"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rickandmortyapi"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    sourceSets {
        getByName("main").java.srcDirs("src/main/kotlin")
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    packaging {
        resources {
            excludes.add("META-INF/LICENSE.md")
            excludes.add("META-INF/LICENSE.txt")
            excludes.add("META-INF/AL2.0")
            excludes.add("META-INF/LGPL2.1")
            excludes.add("META-INF/LICENSE-notice.md")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    buildFeatures {
        compose = true
    }

    kapt {
        correctErrorTypes = true
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    testOptions {
        unitTests.all {
            it.useJUnitPlatform()
        }
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.coil)
    implementation(libs.coil.compose)
    implementation(libs.constraintlayout.compose)
    implementation(libs.navigation.ui)
    implementation(libs.navigation.compose)
    implementation(libs.paging.runtime) // Para usar con ViewModel y LiveData
    implementation(libs.paging.compose)
    implementation(libs.material.icons.core) // Conjunto básico de iconos
    implementation(libs.material.icons.extended) // Conjunto extendido de iconos
    implementation(libs.androidx.splashscreen)
    implementation(libs.coroutines.core) // Corrutinas estándar
    implementation(libs.coroutines.android) // Soporte para Android
    implementation(libs.retrofit) // Core de Retrofit
    implementation(libs.retrofit.converter.gson) // Conversor de JSON a objetos Kotlin
    implementation(libs.okhttp) // Cliente HTTP
    implementation(libs.okhttp.logging) // Interceptor para logs de red
    implementation(libs.hilt.android) // Core de Hilt
    implementation(libs.androidx.annotation) // Para soporte de anotaciones
    implementation(libs.androidx.ui.test.android) // Soporte KTX
    kapt(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose) // Integración con Jetpack Compose

    testImplementation(libs.junit)
    testImplementation(libs.hamcrest)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.mockk) // Para tests unitarios
    testImplementation(libs.mockwebserver)
    androidTestImplementation(libs.mockk.android) // Para tests instrumentados
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    debugImplementation(libs.compose.ui.tooling) // Herramientas de inspección en modo debug
    debugImplementation(libs.compose.ui.test.manifest) // Soporte para tests UI en modo debug

    // Modern stack (JUnit 5 + Kotest assertions) while keeping JUnit4 tests running via Vintage
    testImplementation(libs.junit.jupiter.api)
    testImplementation(libs.junit.jupiter.params)
    testRuntimeOnly(libs.junit.jupiter.engine)
    testRuntimeOnly(libs.junit.vintage.engine)
    testImplementation(libs.kotest.assertions.core)
}

spotless {
    format("misc") {
        target("*.gradle", ".gitattributes", ".gitignore")
        trimTrailingWhitespace()
        endWithNewline()
        indentWithSpaces(2)
    }
    java {
        target("src/*/java/**/*.java")
        googleJavaFormat("1.19.2")
    }
    kotlin {
        target("src/**/*.kt")
        ktlint("1.2.1").editorConfigOverride(mapOf("android" to "true"))
    }

    kotlinGradle {
        target("*.kts")
        ktlint("1.2.1")
    }
}

tasks.register("verify") {
    dependsOn("spotlessJavaCheck")
}

tasks.register("beautify") {
    dependsOn("spotlessApply")
}
