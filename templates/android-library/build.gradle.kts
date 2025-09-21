plugins {
   alias{libs.plugins.custom.android.library}
}

android {
    namespace = "dev.greycap.templates.android_library"
}

dependencies {

    implementation(libs.androidx.core.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}