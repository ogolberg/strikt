import org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_2_2
import org.jmailen.gradle.kotlinter.KotlinterExtension

plugins {
  // The Android Gradle plugin is on the classpath via buildSrc, so it is
  // applied without a version. Kotlin support is built into it (AGP 9+), so
  // there is no separate `kotlin("android")` plugin here.
  id("com.android.library")
  // Publishes the release variant's AAR, with sources and javadoc jars. Also
  // applies dokka, which includes this module in the aggregated API docs.
  id("published")
  alias(libs.plugins.expediter)
  id("org.jmailen.kotlinter")
}

description = "Extensions for assertions and traversals on types from the Android SDK."

repositories {
  // Android artifacts are only published to Google's repository. Declaring
  // them as exclusive content keeps Gradle from first looking for them in the
  // repositories the root build adds to every subproject.
  exclusiveContent {
    forRepository { google() }
    filter {
      includeGroupAndSubgroups("androidx")
      includeGroupAndSubgroups("com.android")
      includeGroupAndSubgroups("com.google.testing.platform")
    }
  }
}

android {
  namespace = "strikt.android"
  compileSdk = 36

  defaultConfig {
    // The same API level strikt-core is checked against.
    minSdk = 26
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
  }

  testOptions {
    unitTests {
      // Robolectric needs the merged Android resources / manifest.
      isIncludeAndroidResources = true
    }
  }
}

kotlin {
  compilerOptions {
    jvmTarget.set(JVM_17)
    languageVersion.set(KOTLIN_2_2)
    allWarningsAsErrors.set(true)
  }
}

// The root build only configures kotlinter for projects with the `kotlin` (JVM)
// plugin id, which the Android plugin's built-in Kotlin support does not use.
configure<KotlinterExtension> {
  ignoreLintFailures = true
  ignoreFormatFailures = true
  reporters = arrayOf("html", "plain")
}

dependencies {
  api(project(":strikt-core"))
  implementation(platform(libs.kotlin.bom))

  // Robolectric only supports JUnit 4.
  testImplementation(libs.junit4)
  testImplementation(libs.robolectric)
}

// Verify at build time that everything this module ships, and everything it
// reaches in its runtime dependencies (strikt-core, the Kotlin stdlib, ...),
// only uses APIs that exist on the oldest supported Android version.
expediter {
  application {
    android {
      variant("release")
    }
  }
  platform {
    android {
      sdk = 26
    }
  }
  ignore {
    // kotlinx-coroutines only uses ClassValueCtorCache (which extends
    // java.lang.ClassValue, absent on Android) when android.os.Build is not
    // on the classpath; on Android it falls back to WeakMapCtorCache.
    callerStartsWith("kotlinx/coroutines/internal/ClassValueCtorCache")
  }
  failOnIssues = true
}

tasks.named("check") {
  dependsOn("expedite")
}

dokka {
  // The module description shown in the API docs. It carries a badge, which
  // needs the stylesheet (the root build adds it to the "All modules" page).
  dokkaSourceSets.configureEach {
    includes.from("Module.md")
  }
  pluginsConfiguration.html {
    customStyleSheets.from(rootProject.file("gradle/dokka/badge.css"))
  }
}
