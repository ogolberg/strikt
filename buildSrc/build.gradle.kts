plugins {
  `java-gradle-plugin`
  `kotlin-dsl`
  `kotlin-dsl-precompiled-script-plugins`
}

repositories {
  mavenCentral()
  gradlePluginPortal()
}

dependencies {
  implementation(libs.dokka.gradle.plugin)
  implementation(libs.nebula.publishing.plugin)
  // Dokka inspects the Kotlin plugin's classes, so both have to be loaded by
  // the same classloader: the Kotlin plugins come from here rather than from
  // the root build's `plugins` block. Otherwise Dokka finds no source sets and
  // generates empty API docs.
  implementation(libs.kotlin.gradle.plugin)
  implementation(libs.kotlin.allopen)
}
