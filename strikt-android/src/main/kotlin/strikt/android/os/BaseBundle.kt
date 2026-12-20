package strikt.android.os

import android.os.BaseBundle
import strikt.android.internal.assertEquals
import strikt.api.Assertion.Builder

// Assertions and traversals shared by Bundle and PersistableBundle.

/**
 * Asserts that the bundle contains no mappings.
 *
 * @see BaseBundle.isEmpty
 */
fun <T : BaseBundle> Builder<T>.isEmpty(): Builder<T> = assertThat("is empty") { it.isEmpty }

/**
 * Asserts that the bundle contains at least one mapping.
 *
 * @see BaseBundle.isEmpty
 */
fun <T : BaseBundle> Builder<T>.isNotEmpty(): Builder<T> = assertThat("is not empty") { !it.isEmpty }

/**
 * Asserts that the bundle contains exactly [expected] mappings.
 *
 * @see BaseBundle.size
 */
infix fun <T : BaseBundle> Builder<T>.hasSize(expected: Int): Builder<T> = assertEquals("has size %d", expected) { it.size() }

/**
 * Asserts that the bundle contains a mapping for [key].
 *
 * @see BaseBundle.containsKey
 */
infix fun <T : BaseBundle> Builder<T>.containsKey(key: String): Builder<T> =
  assert("contains key %s", key) {
    if (it.containsKey(key)) pass(actual = it.keySet()) else fail(actual = it.keySet())
  }

/**
 * Asserts that the bundle does not contain a mapping for [key].
 *
 * @see BaseBundle.containsKey
 */
infix fun <T : BaseBundle> Builder<T>.doesNotContainKey(key: String): Builder<T> =
  assert("does not contain key %s", key) {
    if (it.containsKey(key)) fail(actual = it.keySet()) else pass(actual = it.keySet())
  }

/**
 * Maps this assertion to an assertion on the boolean value associated with
 * [key], which is `false` if there is no such mapping.
 *
 * @see BaseBundle.getBoolean
 */
fun <T : BaseBundle> Builder<T>.bool(key: String): Builder<Boolean> = get("boolean value of key \"$key\"") { getBoolean(key) }

/**
 * Maps this assertion to an assertion on the int value associated with [key],
 * which is `0` if there is no such mapping.
 *
 * @see BaseBundle.getInt
 */
fun <T : BaseBundle> Builder<T>.integer(key: String): Builder<Int> = get("int value of key \"$key\"") { getInt(key) }

/**
 * Maps this assertion to an assertion on the long value associated with
 * [key], which is `0` if there is no such mapping.
 *
 * @see BaseBundle.getLong
 */
fun <T : BaseBundle> Builder<T>.longInt(key: String): Builder<Long> = get("long value of key \"$key\"") { getLong(key) }

/**
 * Maps this assertion to an assertion on the double value associated with
 * [key], which is `0.0` if there is no such mapping.
 *
 * @see BaseBundle.getDouble
 */
fun <T : BaseBundle> Builder<T>.doubleFloat(key: String): Builder<Double> = get("double value of key \"$key\"") { getDouble(key) }

/**
 * Maps this assertion to an assertion on the string value associated with
 * [key].
 *
 * @see BaseBundle.getString
 */
fun <T : BaseBundle> Builder<T>.string(key: String): Builder<String?> = get("string value of key \"$key\"") { getString(key) }

/**
 * Maps this assertion to an assertion on the boolean array associated with
 * [key].
 *
 * @see BaseBundle.getBooleanArray
 */
fun <T : BaseBundle> Builder<T>.booleanArray(key: String): Builder<BooleanArray?> =
  get("boolean array value of key \"$key\"") { getBooleanArray(key) }

/**
 * Maps this assertion to an assertion on the int array associated with [key].
 *
 * @see BaseBundle.getIntArray
 */
fun <T : BaseBundle> Builder<T>.intArray(key: String): Builder<IntArray?> = get("int array value of key \"$key\"") { getIntArray(key) }

/**
 * Maps this assertion to an assertion on the long array associated with
 * [key].
 *
 * @see BaseBundle.getLongArray
 */
fun <T : BaseBundle> Builder<T>.longArray(key: String): Builder<LongArray?> = get("long array value of key \"$key\"") { getLongArray(key) }

/**
 * Maps this assertion to an assertion on the double array associated with
 * [key].
 *
 * @see BaseBundle.getDoubleArray
 */
fun <T : BaseBundle> Builder<T>.doubleArray(key: String): Builder<DoubleArray?> =
  get("double array value of key \"$key\"") { getDoubleArray(key) }

/**
 * Maps this assertion to an assertion on the string array associated with
 * [key].
 *
 * @see BaseBundle.getStringArray
 */
fun <T : BaseBundle> Builder<T>.stringArray(key: String): Builder<Array<String>?> =
  get("string array value of key \"$key\"") { getStringArray(key) }
