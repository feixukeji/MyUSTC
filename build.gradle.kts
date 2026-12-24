plugins {
    id("com.android.application") version "9.5.3" apply false
}

tasks.register<Delete>("clean") {
    description = ""
    delete(rootProject.layout.buildDirectory)
}
