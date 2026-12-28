plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val localEdgeUrl = providers.gradleProperty("localEdgeUrl")
    .orElse("http://10.0.2.2:9000")
    .get()
val useLocalSearch = providers.gradleProperty("useLocalSearch")
    .map(String::toBoolean)
    .orElse(true)
    .get()

android {
    namespace = "com.apps.iatinyfish"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.apps.iatinyfish"
        minSdk = 23
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        // 10.0.2.2 points from an Android emulator to the host computer.
        buildConfigField("String", "EDGE_RUNTIME_BASE_URL", "\"$localEdgeUrl\"")

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        debug {
            // The local Docker runtime is the default data source during development.
            buildConfigField("boolean", "USE_REMOTE_DEALS", useLocalSearch.toString())
        }
        release {
            optimization {
                enable = false
            }
            // A release build must not depend on a developer's local runtime.
            buildConfigField("boolean", "USE_REMOTE_DEALS", "false")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
