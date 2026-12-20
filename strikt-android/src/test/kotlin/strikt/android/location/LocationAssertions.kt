package strikt.android.location

import android.location.Location
import android.os.Build.VERSION_CODES
import android.os.Bundle
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import strikt.android.fails
import strikt.android.os.string
import strikt.api.expectThat
import strikt.assertions.all
import strikt.assertions.any
import strikt.assertions.isEqualTo
import strikt.assertions.isGreaterThan
import strikt.assertions.isLessThan
import strikt.assertions.isNotNull
import strikt.assertions.isNull

@RunWith(RobolectricTestRunner::class)
internal class LocationAssertions {
  private fun location(
    latitude: Double = 1.0,
    longitude: Double = 2.0
  ) = Location("gps").also {
    it.latitude = latitude
    it.longitude = longitude
    it.time = 1_000
    it.elapsedRealtimeNanos = 5_000_000
  }

  @Test
  @Config(sdk = [VERSION_CODES.O, VERSION_CODES.R, VERSION_CODES.S, VERSION_CODES.UPSIDE_DOWN_CAKE])
  fun isEquivalentTo() {
    expectThat(location()).isEquivalentTo(location())
    fails { expectThat(location()).isEquivalentTo(location(latitude = 3.0)) }
    fails { expectThat(location()).isEquivalentTo(location().apply { provider = "network" }) }
    fails { expectThat(location()).isEquivalentTo(location().apply { time = 2_000 }) }
    fails { expectThat(location()).isEquivalentTo(location().apply { speed = 1f }) }
  }

  @Test
  @Config(sdk = [VERSION_CODES.O, VERSION_CODES.R, VERSION_CODES.S])
  fun `isEquivalentTo compares accuracies`() {
    fails { expectThat(location()).isEquivalentTo(location().apply { accuracy = 1f }) }
    fails { expectThat(location()).isEquivalentTo(location().apply { verticalAccuracyMeters = 1f }) }
    fails { expectThat(location()).isEquivalentTo(location().apply { speedAccuracyMetersPerSecond = 1f }) }
    fails { expectThat(location()).isEquivalentTo(location().apply { bearingAccuracyDegrees = 1f }) }
  }

  @Test
  fun `isAt and isNotAt`() {
    expectThat(location())
      .isAt(1.0, 2.0)
      .isAt(location())
      .isNotAt(3.0, 4.0)
      .isNotAt(location(latitude = 3.0, longitude = 4.0))
    fails { expectThat(location()).isAt(1.0, 3.0) }
    fails { expectThat(location()).isAt(location(latitude = 3.0)) }
    fails { expectThat(location()).isNotAt(1.0, 2.0) }
    fails { expectThat(location()).isNotAt(location()) }
  }

  @Test
  fun `isNotAt passes if only one of latitude and longitude differs`() {
    expectThat(location()).isNotAt(1.0, 3.0).isNotAt(3.0, 2.0)
  }

  @Test
  fun `distanceTo, isNearby and isFaraway`() {
    val other = location(latitude = 1.001)

    // 0.001 degrees of latitude is roughly 111 meters
    expectThat(location()) {
      distanceTo(other).isGreaterThan(100f).isLessThan(120f)
      distanceTo(1.001, 2.0).isGreaterThan(100f).isLessThan(120f)
      distanceTo(location()).isEqualTo(0f)
      isNearby(other, 120f)
      isFaraway(other, 100f)
    }
    fails { expectThat(location()).isNearby(other, 100f) }
    fails { expectThat(location()).isFaraway(other, 120f) }
  }

  @Test
  fun bearingTo() {
    expectThat(location()) {
      bearingTo(location(latitude = 2.0)).isEqualTo(0f, 0.01)
      bearingTo(1.0, 3.0).isEqualTo(90f, 0.01)
    }
    fails { expectThat(location()).bearingTo(1.0, 3.0).isEqualTo(0f, 0.01) }
  }

  @Test
  fun times() {
    expectThat(location()) {
      time.isEqualTo(1_000)
      elapsedRealtimeNanos.isEqualTo(5_000_000)
      elapsedRealtimeMillis.isEqualTo(5)
    }
    fails { expectThat(location()).time.isEqualTo(2_000) }
  }

  @Test
  fun `hasProvider and doesNotHaveProvider`() {
    expectThat(location()).hasProvider("gps").doesNotHaveProvider("network")
    fails { expectThat(location()).hasProvider("network") }
    fails { expectThat(location()).doesNotHaveProvider("gps") }
  }

  @Test
  fun `altitude, speed, bearing and accuracy`() {
    val location =
      location().apply {
        altitude = 10.0
        speed = 20f
        bearing = 30f
        accuracy = 40f
      }

    expectThat(location) {
      hasAltitude().altitude.isEqualTo(10.0)
      hasSpeed().speed.isEqualTo(20f)
      hasBearing().bearing.isEqualTo(30f)
      hasAccuracy().accuracy.isEqualTo(40f)
    }
    fails { expectThat(location()).hasAltitude() }
    fails { expectThat(location()).hasSpeed() }
    fails { expectThat(location()).hasBearing() }
    fails { expectThat(location()).hasAccuracy() }
    fails { expectThat(location).altitude.isEqualTo(11.0) }
  }

  @Test
  @Config(sdk = [VERSION_CODES.O, VERSION_CODES.UPSIDE_DOWN_CAKE])
  fun `speed, bearing and vertical accuracy`() {
    val location =
      location().apply {
        speedAccuracyMetersPerSecond = 1f
        bearingAccuracyDegrees = 2f
        verticalAccuracyMeters = 3f
      }

    expectThat(location) {
      hasSpeedAccuracy().speedAccuracy.isEqualTo(1f)
      hasBearingAccuracy().bearingAccuracy.isEqualTo(2f)
      hasVerticalAccuracy().verticalAccuracy.isEqualTo(3f)
    }
    fails { expectThat(location()).hasSpeedAccuracy() }
    fails { expectThat(location()).hasBearingAccuracy() }
    fails { expectThat(location()).hasVerticalAccuracy() }
    fails { expectThat(location).speedAccuracy.isEqualTo(2f) }
  }

  @Test
  @Config(sdk = [VERSION_CODES.S, VERSION_CODES.UPSIDE_DOWN_CAKE])
  fun `isMock and isNotMock`() {
    val mock = location().apply { isMock = true }

    expectThat(mock).isMock()
    expectThat(location()).isNotMock()
    fails { expectThat(location()).isMock() }
    fails { expectThat(mock).isNotMock() }
  }

  @Test
  fun extras() {
    val location = location().apply { extras = Bundle().apply { putString("key", "value") } }

    expectThat(location)
      .extras
      .isNotNull()
      .string("key")
      .isEqualTo("value")
    expectThat(location()).extras.isNull()
  }

  @Test
  fun `assertions on the elements of a collection of locations`() {
    val locations = listOf(location(), location(latitude = 1.001))

    expectThat(locations) {
      any { isAt(1.001, 2.0) }
      all { isNearby(location(), 120f) }
    }
    fails { expectThat(locations).all { isAt(location()) } }
  }
}
