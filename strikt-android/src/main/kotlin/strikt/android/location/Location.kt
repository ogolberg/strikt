package strikt.android.location

import android.location.Location
import android.os.Build.VERSION.SDK_INT
import android.os.Build.VERSION_CODES
import android.os.Bundle
import strikt.android.internal.assertEquals
import strikt.android.internal.assertNotEquals
import strikt.api.Assertion.Builder
import java.util.concurrent.TimeUnit.NANOSECONDS

/**
 * Asserts that the location is equivalent to [expected].
 *
 * [Location] only has a well-defined `equals` from Android 12 (API 31), which
 * is what this assertion uses there. On older versions, where
 * [strikt.assertions.isEqualTo] only passes for the same instance, the
 * provider, time, elapsed realtime, latitude, longitude, altitude, speed,
 * bearing, and the accuracies of the two locations are compared instead.
 */
infix fun <T : Location> Builder<T>.isEquivalentTo(expected: Location): Builder<T> =
  if (SDK_INT >= VERSION_CODES.S) {
    assert("is equivalent to %s", expected) {
      if (it == expected) pass(actual = it) else fail(actual = it)
    }
  } else {
    compose("is equivalent to %s", expected) {
      assertEquals("has provider %s", expected.provider) { it.provider }
      assertEquals("has time %d", expected.time) { it.time }
      assertEquals("has elapsed realtime nanos %d", expected.elapsedRealtimeNanos) { it.elapsedRealtimeNanos }
      assertEquals("has latitude %s", expected.latitude) { it.latitude }
      assertEquals("has longitude %s", expected.longitude) { it.longitude }
      assertEquals("has altitude %s", expected.altitude) { it.altitude }
      assertEquals("has speed %s", expected.speed) { it.speed }
      assertEquals("has bearing %s", expected.bearing) { it.bearing }
      assertEquals("has accuracy %s", expected.accuracy) { it.accuracy }
      assertEquals("has vertical accuracy %s", expected.verticalAccuracyMeters) { it.verticalAccuracyMeters }
      assertEquals("has speed accuracy %s", expected.speedAccuracyMetersPerSecond) { it.speedAccuracyMetersPerSecond }
      assertEquals("has bearing accuracy %s", expected.bearingAccuracyDegrees) { it.bearingAccuracyDegrees }
    } then {
      if (allPassed) pass() else fail()
    }
  }

/**
 * Asserts that the location has the same latitude and longitude as [other].
 */
infix fun <T : Location> Builder<T>.isAt(other: Location): Builder<T> = isAt(other.latitude, other.longitude)

/**
 * Asserts that the location is at [latitude] and [longitude].
 */
fun <T : Location> Builder<T>.isAt(
  latitude: Double,
  longitude: Double
): Builder<T> = assertEquals("is at %s", latitude to longitude) { it.latitude to it.longitude }

/**
 * Asserts that the location does not have the same latitude and longitude as
 * [other].
 */
infix fun <T : Location> Builder<T>.isNotAt(other: Location): Builder<T> = isNotAt(other.latitude, other.longitude)

/**
 * Asserts that the location is not at [latitude] and [longitude], i.e. that
 * at least one of the two differs.
 */
fun <T : Location> Builder<T>.isNotAt(
  latitude: Double,
  longitude: Double
): Builder<T> = assertNotEquals("is not at %s", latitude to longitude) { it.latitude to it.longitude }

/**
 * Maps this assertion to an assertion on the distance in meters between the
 * location and [latitude] and [longitude].
 *
 * @see Location.distanceTo
 */
fun <T : Location> Builder<T>.distanceTo(
  latitude: Double,
  longitude: Double
): Builder<Float> = distanceTo(locationAt(latitude, longitude))

/**
 * Maps this assertion to an assertion on the distance in meters between the
 * location and [location].
 *
 * @see Location.distanceTo
 */
infix fun <T : Location> Builder<T>.distanceTo(location: Location): Builder<Float> =
  get("distance to (${location.latitude}, ${location.longitude})") { distanceTo(location) }

/**
 * Asserts that the location is at most [distanceM] meters away from [other].
 *
 * @see Location.distanceTo
 */
fun <T : Location> Builder<T>.isNearby(
  other: Location,
  distanceM: Float
): Builder<T> =
  assert("is at most %s meters away from (${other.latitude}, ${other.longitude})", distanceM) {
    val distance = it.distanceTo(other)
    if (distance <= distanceM) pass(actual = distance) else fail(actual = distance)
  }

/**
 * Asserts that the location is at least [distanceM] meters away from [other].
 *
 * @see Location.distanceTo
 */
fun <T : Location> Builder<T>.isFaraway(
  other: Location,
  distanceM: Float
): Builder<T> =
  assert("is at least %s meters away from (${other.latitude}, ${other.longitude})", distanceM) {
    val distance = it.distanceTo(other)
    if (distance >= distanceM) pass(actual = distance) else fail(actual = distance)
  }

/**
 * Maps this assertion to an assertion on the initial bearing in degrees from
 * the location to [latitude] and [longitude].
 *
 * @see Location.bearingTo
 */
fun <T : Location> Builder<T>.bearingTo(
  latitude: Double,
  longitude: Double
): Builder<Float> = bearingTo(locationAt(latitude, longitude))

/**
 * Maps this assertion to an assertion on the initial bearing in degrees from
 * the location to [location].
 *
 * @see Location.bearingTo
 */
infix fun <T : Location> Builder<T>.bearingTo(location: Location): Builder<Float> =
  get("bearing to (${location.latitude}, ${location.longitude})") { bearingTo(location) }

/**
 * Maps this assertion to an assertion on the location's Unix epoch time in
 * milliseconds.
 *
 * @see Location.getTime
 */
val <T : Location> Builder<T>.time: Builder<Long>
  get() = get("time") { time }

/**
 * Maps this assertion to an assertion on the location's time since system
 * boot in nanoseconds.
 *
 * @see Location.getElapsedRealtimeNanos
 */
val <T : Location> Builder<T>.elapsedRealtimeNanos: Builder<Long>
  get() = get("elapsed realtime nanos") { elapsedRealtimeNanos }

/**
 * Maps this assertion to an assertion on the location's time since system
 * boot in milliseconds.
 *
 * @see Location.getElapsedRealtimeNanos
 */
val <T : Location> Builder<T>.elapsedRealtimeMillis: Builder<Long>
  get() = get("elapsed realtime millis") { NANOSECONDS.toMillis(elapsedRealtimeNanos) }

/**
 * Asserts that the location's provider is [provider].
 *
 * @see Location.getProvider
 */
infix fun <T : Location> Builder<T>.hasProvider(provider: String?): Builder<T> = assertEquals("has provider %s", provider) { it.provider }

/**
 * Asserts that the location's provider is not [provider].
 *
 * @see Location.getProvider
 */
infix fun <T : Location> Builder<T>.doesNotHaveProvider(provider: String?): Builder<T> =
  assertNotEquals("does not have provider %s", provider) { it.provider }

/**
 * Asserts that the location has an altitude.
 *
 * @see Location.hasAltitude
 */
fun <T : Location> Builder<T>.hasAltitude(): Builder<T> = assertThat("has an altitude") { it.hasAltitude() }

/**
 * Maps this assertion to an assertion on the location's altitude in meters.
 *
 * @see Location.getAltitude
 */
val <T : Location> Builder<T>.altitude: Builder<Double>
  get() = get("altitude") { altitude }

/**
 * Asserts that the location has a speed.
 *
 * @see Location.hasSpeed
 */
fun <T : Location> Builder<T>.hasSpeed(): Builder<T> = assertThat("has a speed") { it.hasSpeed() }

/**
 * Maps this assertion to an assertion on the location's speed in meters per
 * second.
 *
 * @see Location.getSpeed
 */
val <T : Location> Builder<T>.speed: Builder<Float>
  get() = get("speed") { speed }

/**
 * Asserts that the location has a speed accuracy.
 *
 * @see Location.hasSpeedAccuracy
 */
fun <T : Location> Builder<T>.hasSpeedAccuracy(): Builder<T> = assertThat("has a speed accuracy") { it.hasSpeedAccuracy() }

/**
 * Maps this assertion to an assertion on the location's speed accuracy in
 * meters per second.
 *
 * @see Location.getSpeedAccuracyMetersPerSecond
 */
val <T : Location> Builder<T>.speedAccuracy: Builder<Float>
  get() = get("speed accuracy") { speedAccuracyMetersPerSecond }

/**
 * Asserts that the location has a bearing.
 *
 * @see Location.hasBearing
 */
fun <T : Location> Builder<T>.hasBearing(): Builder<T> = assertThat("has a bearing") { it.hasBearing() }

/**
 * Maps this assertion to an assertion on the location's bearing in degrees.
 *
 * @see Location.getBearing
 */
val <T : Location> Builder<T>.bearing: Builder<Float>
  get() = get("bearing") { bearing }

/**
 * Asserts that the location has a bearing accuracy.
 *
 * @see Location.hasBearingAccuracy
 */
fun <T : Location> Builder<T>.hasBearingAccuracy(): Builder<T> = assertThat("has a bearing accuracy") { it.hasBearingAccuracy() }

/**
 * Maps this assertion to an assertion on the location's bearing accuracy in
 * degrees.
 *
 * @see Location.getBearingAccuracyDegrees
 */
val <T : Location> Builder<T>.bearingAccuracy: Builder<Float>
  get() = get("bearing accuracy") { bearingAccuracyDegrees }

/**
 * Asserts that the location has a horizontal accuracy.
 *
 * @see Location.hasAccuracy
 */
fun <T : Location> Builder<T>.hasAccuracy(): Builder<T> = assertThat("has an accuracy") { it.hasAccuracy() }

/**
 * Maps this assertion to an assertion on the location's horizontal accuracy
 * in meters.
 *
 * @see Location.getAccuracy
 */
val <T : Location> Builder<T>.accuracy: Builder<Float>
  get() = get("accuracy") { accuracy }

/**
 * Asserts that the location has a vertical accuracy.
 *
 * @see Location.hasVerticalAccuracy
 */
fun <T : Location> Builder<T>.hasVerticalAccuracy(): Builder<T> = assertThat("has a vertical accuracy") { it.hasVerticalAccuracy() }

/**
 * Maps this assertion to an assertion on the location's vertical accuracy in
 * meters.
 *
 * @see Location.getVerticalAccuracyMeters
 */
val <T : Location> Builder<T>.verticalAccuracy: Builder<Float>
  get() = get("vertical accuracy") { verticalAccuracyMeters }

/**
 * Asserts that the location came from a mock provider.
 */
fun <T : Location> Builder<T>.isMock(): Builder<T> = assertThat("is from a mock provider") { it.isFromMock }

/**
 * Asserts that the location did not come from a mock provider.
 */
fun <T : Location> Builder<T>.isNotMock(): Builder<T> = assertThat("is not from a mock provider") { !it.isFromMock }

/**
 * Maps this assertion to an assertion on the location's extras, which are
 * `null` if the location has none.
 *
 * @see Location.getExtras
 * @see strikt.android.os
 */
val <T : Location> Builder<T>.extras: Builder<Bundle?>
  get() = get("extras") { extras }

private val Location.isFromMock: Boolean
  // the replacement, Location.isMock, was only added in API 31
  @Suppress("DEPRECATION")
  get() = isFromMockProvider

private fun locationAt(
  latitude: Double,
  longitude: Double
): Location =
  Location("").also {
    it.latitude = latitude
    it.longitude = longitude
  }
