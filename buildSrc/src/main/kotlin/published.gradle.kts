// Convention plugin for modules that are published to Maven Central.
//
// Publishing goes through the Central Portal (https://central.sonatype.com/)
// using the gradle-maven-publish-plugin, which works out what to publish from
// the other plugins applied to the module (Kotlin/JVM, Kotlin Multiplatform or
// java-platform), including sources jars and Dokka-based javadoc jars.
//
// Credentials and the signing key are read from Gradle properties, which the
// release workflow supplies as ORG_GRADLE_PROJECT_* environment variables:
//   mavenCentralUsername / mavenCentralPassword - a Central Portal user token
//   signingInMemoryKey / signingInMemoryKeyPassword - the ASCII-armored GPG key
plugins {
  id("org.jetbrains.dokka")
  id("com.vanniktech.maven.publish")
}

mavenPublishing {
  // `publishToMavenCentral` uploads a deployment to the Central Portal and
  // waits for it to validate; the deployment is then published by hand from
  // the portal. `publishAndReleaseToMavenCentral`, which the release workflow
  // runs, also releases it once it validates.
  publishToMavenCentral()

  // Maven Central requires signatures, but builds that never upload anything
  // (CI's publishToMavenLocal check, local development) have no key, so only
  // sign when one is supplied. An unsigned upload fails Central's validation.
  if (providers.gradleProperty("signingInMemoryKey").isPresent) {
    signAllPublications()
  }

  pom {
    name.set(project.name)
    description.set(provider { project.description })
    url.set("https://strikt.ole.gg/")
    licenses {
      license {
        name.set("The Apache License, Version 2.0")
        url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
      }
    }
    developers {
      // Maintainer of this fork.
      developer {
        id.set("ogolberg")
        name.set("Oleg Golberg")
        url.set("https://github.com/ogolberg")
        roles.set(listOf("Fork maintainer"))
      }
      // Original author of Strikt (https://github.com/robfletcher/strikt).
      developer {
        id.set("robfletcher")
        name.set("Rob Fletcher")
        url.set("https://github.com/robfletcher")
        roles.set(listOf("Original author"))
      }
    }
    inceptionYear.set("2017")
    scm {
      connection.set("scm:git:git://github.com/ogolberg/strikt.git")
      developerConnection.set("scm:git:ssh://github.com/ogolberg/strikt.git")
      url.set("https://github.com/ogolberg/strikt/")
    }
    issueManagement {
      system.set("GitHub Issues")
      url.set("https://github.com/ogolberg/strikt/issues")
    }
  }
}

plugins.withId("kotlin") {
  dokka {
    dokkaSourceSets.configureEach {
      jdkVersion.set(11)
    }
  }
}
