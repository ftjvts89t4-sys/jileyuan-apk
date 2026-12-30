plugins {
    id("com.android.application")
}

// 默认服务器地址：构建时用 -PserverUrl=https://xxx 覆盖；App 首次启动也可手动填
val serverUrl = ((project.findProperty("serverUrl") as String?) ?: "").replace("\"", "")

android {
    namespace = "com.xiaofujia.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.xiaofujia.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 18
        versionName = "2.0.7"
        buildConfigField("String", "DEFAULT_SERVER", "\"$serverUrl\"")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        buildConfig = true
    }
}
