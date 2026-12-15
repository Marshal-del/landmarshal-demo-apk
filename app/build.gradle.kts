plugins { id("com.android.application") }

android {
    namespace = "com.landmarshal.demo"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.landmarshal.demo"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0-demo"
    }
    buildTypes {
        release { isMinifyEnabled = false }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
