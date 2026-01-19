    plugins {
        id("com.android.application")
        id("org.jetbrains.kotlin.android")
//        id("org.jetbrains.kotlin.plugin.compose") version "2.0.0"
    }

    android {
        namespace = "com.kyduka.gateway"
        compileSdk = 34

        defaultConfig {
            applicationId = "com.kyduka.gateway"
            minSdk = 23
            targetSdk = 34
            versionCode = 1
            versionName = "1.0"

            testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
            vectorDrawables {
                useSupportLibrary = true
            }
        }

        buildTypes {
            release {
                isMinifyEnabled = true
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
//            jvmTarget = "19"
        }

        buildFeatures {
            compose = true
        }

        composeOptions {
            kotlinCompilerExtensionVersion = "1.5.13"
        }

        packaging {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"
            }
        }
    }

    dependencies {
        implementation("androidx.core:core-ktx:1.12.0")
        implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
        implementation("androidx.activity:activity-compose:1.8.2")
        implementation(platform("androidx.compose:compose-bom:2024.02.00"))
        implementation("androidx.compose.ui:ui")
        implementation("androidx.compose.ui:ui-graphics")
        implementation("androidx.compose.ui:ui-tooling-preview")
        implementation("androidx.compose.material3:material3")
        implementation("androidx.compose.material:material-icons-extended")

        // Navigation
        implementation("androidx.navigation:navigation-compose:2.7.6")

        // WebView
        implementation("androidx.webkit:webkit:1.9.0")

        // Network connectivity
        implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")

        // Splash Screen
        implementation("androidx.core:core-splashscreen:1.0.1")

        // Pull to refresh
        implementation("androidx.compose.material:material:1.6.1")
        implementation ("com.google.android.material:material:1.11.0")
        // Permissions
        implementation("com.google.accompanist:accompanist-permissions:0.32.0")

        testImplementation("junit:junit:4.13.2")
        androidTestImplementation("androidx.test.ext:junit:1.1.5")
        androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
        androidTestImplementation(platform("androidx.compose:compose-bom:2024.02.00"))
        androidTestImplementation("androidx.compose.ui:ui-test-junit4")
        debugImplementation("androidx.compose.ui:ui-tooling")
        debugImplementation("androidx.compose.ui:ui-test-manifest")
    }
