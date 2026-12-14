import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.gradle.kotlin.dsl.the
import org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsPlugin
import org.jetbrains.kotlin.gradle.targets.js.nodejs.NodeJsEnvSpec
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.android.lint)

    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
}

project.plugins.withType<NodeJsPlugin> {
    project.the<NodeJsEnvSpec>().download = false
}

kotlin {

    // Target declarations - add or remove as needed below. These define
    // which platforms this KMP module supports.
    // See: https://kotlinlang.org/docs/multiplatform-discover-project.html#targets
    android {
        namespace = "com.example.shared"
        compileSdk = 37
        minSdk = 24

        withHostTest {}
        withDeviceTest {}
    }

    // For Windows targets
    jvm()

    // WebAssembly target
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        outputModuleName.set("shared")
        browser()

        binaries.executable()
    }

    // Source set declarations.
    // Declaring a target automatically creates a source set with the same name. By default, the
    // Kotlin Gradle Plugin creates additional source sets that depend on each other, since it is
    // common to share sources between related targets.
    // See: https://kotlinlang.org/docs/multiplatform-hierarchy.html
    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
                // Add KMP dependencies here
                implementation(compose.runtime)
                implementation(compose.ui)
                implementation(compose.foundation)
                implementation(compose.material3)
            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        androidMain {
            dependencies {
                // Add Android-specific dependencies here. Note that this source set depends on
                // commonMain by default and will correctly pull the Android artifacts of any KMP
                // dependencies declared in commonMain.
            }
        }

        getByName("androidDeviceTest") {
            dependencies {
                implementation(libs.core)
                implementation(libs.ext.junit)
                implementation(libs.runner)
            }
        }

        jvmMain {
            dependencies {
                // Add JVM-specific dependencies here. Note that this source set depends on
                // commonMain by default and will correctly pull the JVM artifacts of any KMP
                // dependencies declared in commonMain.
                implementation(compose.desktop.currentOs)
            }
        }
        
        wasmJsMain {
            dependencies {
                // Add browser-specific dependencies here. Note that this source set depends on
                // commonMain by default and will correctly pull the JVM artifacts of any KMP
                // dependencies declared in commonMain.
            }
        }
    }

}

compose.desktop{
    application{
        mainClass = "com.example.shared.MainKt"
        nativeDistributions{
            targetFormats(TargetFormat.Msi)
            packageName = "ScoutsInventory"
            packageVersion = "1.0.0"
        }
    }
}