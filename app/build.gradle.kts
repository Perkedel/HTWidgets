import org.jetbrains.kotlin.gradle.internal.config.AnalysisFlags.optIn

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
//    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.compose.compiler)
    id("kotlin-parcelize")
}

android {
    namespace = "com.perkedel.htwidgets"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.perkedel.htwidgets"
        minSdk = 30 // was 21, pushed to 30 by composeXR 🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕🖕
        targetSdk = 36
        versionCode = 1
        versionName = "2025.9.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }
    flavorDimensions += listOf("version") // https://developer.android.com/build/build-variants#kts
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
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
    kotlinOptions {
        jvmTarget = "11"

    }
    buildFeatures {
        compose = true
        viewBinding = true
        buildConfig = true // https://stackoverflow.com/a/21119027
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    lint {
        baseline = file("lint-baseline.xml")
    }
}

dependencies {
    implementation(libs.androidx.navigation.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation(libs.retrofit)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.leanback)
    implementation(libs.glide)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.library)
//    implementation("me.zhanghai.compose.preference:library:1.1.1")
    implementation(libs.androidx.material.icons.extended) // https://youtu.be/Vj9k0cmBqZE https://stackoverflow.com/a/65665564/9079640
    // https://github.com/google/accompanist
//    implementation(libs.accompanist.drawablepainter)
//    implementation(libs.accompanist.permissions)
//    implementation(libs.accompanist.adaptive)
//    implementation("com.google.accompanist:accompanist-drawablepainter")
//    implementation("com.google.accompanist:accompanist-permissions")
//    implementation("com.google.accompanist:accompanist-adaptive")
    implementation(libs.accompanist.systemuicontroller)

    // https://github.com/coil-kt/coil
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)
    implementation(libs.coil.svg)

    // https://jitpack.io
    implementation(libs.kryptoprefs) // https://github.com/rumboalla/KryptoPrefs
//    implementation(libs.kryptoprefs.gson) // https://github.com/rumboalla/KryptoPrefs

    implementation(libs.kotlinx.serialization.json) // https://github.com/Kotlin/kotlinx.serialization
    //    implementation(libs.androidx.compose.material3)

    api(libs.androidx.datastore)
    api(libs.androidx.datastore.preferences)
    api(libs.androidx.datastore.preferences.core)
    api(libs.ui.tooling.preview) // https://developer.android.com/develop/ui/compose/tooling/previews#multipreview-templates

    implementation(libs.gson) // https://stackoverflow.com/a/77173046/9079640

    implementation(libs.jsontree) // https://github.com/snappdevelopment/JsonTree

    api(libs.guava) //api("com.google.guava:guava:33.3.1-android")

    implementation(libs.androidx.documentfile) // https://stackoverflow.com/a/67630165/9079640

    // https://github.com/philipplackner/ListPaneScaffoldGuide/blob/master/app/build.gradle.kts
    // https://youtu.be/W3R_ETKMj0E Philip Lackner List detail
    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)
    implementation(libs.androidx.compose.material3.adaptive.navigation)

    // HappyFresh. https://github.com/happyfresh/HappySupportAndroid Yes, that fruit store!
    // StringHelper.getString(context, R.string.welcome)
//    implementation(libs.happysupport)
//    implementation(libs.happysupport.kotlinextentions)
//    implementation(libs.happytracker)
//    implementation(libs.happyrouter)
//    implementation(libs.happyrouter.processor)

    // https://composables.com/tv-foundation/tvlazyverticalgrid
    // https://joebirch.co/android/lazy-grids-for-android-tv-using-jetpack-compose/
    implementation(libs.androidx.tv.foundation)

    // https://github.com/saket/cascade
//    implementation(libs.cascade)
//    implementation(libs.cascade.compose) // INCOMPATIBLE with API < 23

    // https://insert-koin.io/docs/setup/koin
    implementation(libs.koin.androidx.compose)

    // https://github.com/GIGAMOLE/ComposeScrollbars?tab=readme-ov-file#sample-app
//    implementation(libs.scrollbar)
//    implementation(libs.composescrollbars)

    // https://github.com/nanihadesuka/LazyColumnScrollbar
    implementation(libs.lazycolumnscrollbar)

    // https://github.com/BILLyTheLiTTle/LazyColumns
//    implementation(libs.lazycolumns)

    // https://github.com/Calvin-LL/Reorderable
    implementation(libs.reorderable)

    // https://github.com/lvabarajithan/BatteryStatsLibrary
//    implementation(libs.batterystatslibrary)

    // https://developer.android.com/jetpack/androidx/releases/xr-compose
    implementation(libs.androidx.compose)
    testImplementation(libs.androidx.compose.testing)

    // Glance Widget!!!!
    // https://youtu.be/bhrN7yFG0D4
    // https://stackoverflow.com/a/78613211
    implementation(libs.androidx.glance)
    implementation(libs.androidx.glance.appwidget)
    implementation(libs.androidx.glance.preview)
}