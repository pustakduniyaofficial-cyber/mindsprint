plugins {
    id("com.android.application")
}

android {
    namespace = "com.mindsprint.app"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.mindsprint.app"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0.0"
    }
}

val copyWebApp = tasks.register<Copy>("copyWebApp") {
    from(rootProject.file("index.html"))
    into(layout.projectDirectory.dir("src/main/assets"))
}

tasks.named("preBuild").configure {
    dependsOn(copyWebApp)
}
