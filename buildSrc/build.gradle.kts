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
  implementation(libs.maven.publish.plugin)
  // Dokka and the publish plugin inspect the Kotlin plugin's classes, so all
  // three have to be loaded by the same classloader: the Kotlin plugins come
  // from here rather than from the root build's `plugins` block. Otherwise
  // Dokka finds no source sets and generates empty API docs, and the publish
  // plugin fails to apply.
  implementation(libs.kotlin.gradle.plugin)
  implementation(libs.kotlin.allopen)
}
