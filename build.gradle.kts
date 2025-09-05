// <project>/build.gradle.kts
plugins {
    id("com.android.application") version "8.6.1" apply false
    id("org.jetbrains.kotlin.android") version "2.0.20" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20" apply false
    id("com.google.dagger.hilt.android") version "2.56.2" apply false
    id("com.google.devtools.ksp") version "2.0.20-1.0.24" apply false
}
tasks.register("printJavaEnv") {
    doLast {
        println("JAVA_HOME=" + System.getenv("JAVA_HOME"))
        println("_JAVA_OPTIONS=" + System.getenv("_JAVA_OPTIONS"))
        println("JAVA_TOOL_OPTIONS=" + System.getenv("JAVA_TOOL_OPTIONS"))
        println("CLASSPATH=" + System.getenv("CLASSPATH"))
    }
}