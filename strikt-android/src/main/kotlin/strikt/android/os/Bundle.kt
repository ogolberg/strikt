package strikt.android.os

import android.os.Bundle
import android.os.Parcelable
import strikt.api.Assertion.Builder
import java.io.Serializable

/**
 * Maps this assertion to an assertion on the byte array associated with
 * [key].
 *
 * @see Bundle.getByteArray
 */
fun Builder<Bundle>.byteArray(key: String): Builder<ByteArray?> = get("byte array value of key \"$key\"") { getByteArray(key) }

/**
 * Maps this assertion to an assertion on the [Parcelable] associated with
 * [key].
 *
 * As the returned builder is typed, any assertions available for [P] can be
 * chained directly, e.g.
 * `expectThat(bundle).parcelable<Intent>("intent").isNotNull().hasAction(ACTION_VIEW)`.
 *
 * @see Bundle.getParcelable
 */
fun <P : Parcelable> Builder<Bundle>.parcelable(key: String): Builder<P?> =
  get("parcelable value of key \"$key\"") {
    // the type-safe replacement was only added in API 33
    @Suppress("DEPRECATION")
    getParcelable<P>(key)
  }

/**
 * Maps this assertion to an assertion on the list of integers associated with
 * [key].
 *
 * @see Bundle.getIntegerArrayList
 */
fun Builder<Bundle>.integerArrayList(key: String): Builder<List<Int>?> =
  get("integer list value of key \"$key\"") { getIntegerArrayList(key) }

/**
 * Maps this assertion to an assertion on the list of strings associated with
 * [key].
 *
 * @see Bundle.getStringArrayList
 */
fun Builder<Bundle>.stringArrayList(key: String): Builder<List<String>?> =
  get("string list value of key \"$key\"") { getStringArrayList(key) }

/**
 * Maps this assertion to an assertion on the list of [Parcelable]s associated
 * with [key].
 *
 * @see Bundle.getParcelableArrayList
 */
fun <P : Parcelable> Builder<Bundle>.parcelableArrayList(key: String): Builder<List<P>?> =
  get("parcelable list value of key \"$key\"") {
    // the type-safe replacement was only added in API 33
    @Suppress("DEPRECATION")
    getParcelableArrayList<P>(key)
  }

/**
 * Maps this assertion to an assertion on the [Serializable] associated with
 * [key].
 *
 * @see Bundle.getSerializable
 */
fun Builder<Bundle>.serializable(key: String): Builder<Serializable?> =
  get("serializable value of key \"$key\"") {
    // the type-safe replacement was only added in API 33
    @Suppress("DEPRECATION")
    getSerializable(key)
  }
