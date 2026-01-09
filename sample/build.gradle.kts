plugins {
    alias(libs.plugins.android.app)
    alias(libs.plugins.kotlin.android)
}

kotlin {
    jvmToolchain(11)
}

android {
    namespace = "com.wx.wheelview.demo"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.wx.wheelview.demo"
        minSdk = 26
        versionCode = 2
        versionName = "1.1"
    }
}


dependencies {
    implementation(libs.appcompat)
    implementation(project(":wheelview"))
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.espresso.core)
}