package strikt.android.util

import android.util.SparseBooleanArray
import strikt.android.internal.assertEquals
import strikt.api.Assertion.Builder

/**
 * Asserts that the subject maps [key] to `true`.
 *
 * @see SparseBooleanArray.get
 */
infix fun <T : SparseBooleanArray> Builder<T>.hasTrueValueAt(key: Int): Builder<T> =
  assertThat("has a true value at key %d", key) { it.get(key) }

/**
 * Asserts that the subject contains a mapping for [key] and that it maps to
 * `false`.
 *
 * Unlike [SparseBooleanArray.get], which returns `false` for an absent key,
 * this assertion fails if there is no mapping for [key].
 */
infix fun <T : SparseBooleanArray> Builder<T>.hasFalseValueAt(key: Int): Builder<T> =
  assert("has a false value at key %d", key) {
    when {
      it.indexOfKey(key) < 0 -> fail(actual = null, description = "there is no mapping for the key")
      it.get(key) -> fail(actual = true)
      else -> pass(actual = false)
    }
  }

/**
 * Asserts that the subject contains a mapping for [key].
 *
 * @see SparseBooleanArray.indexOfKey
 */
infix fun <T : SparseBooleanArray> Builder<T>.containsKey(key: Int): Builder<T> =
  assertThat("contains key %d", key) { it.indexOfKey(key) >= 0 }

/**
 * Asserts that the subject does not contain a mapping for [key].
 *
 * @see SparseBooleanArray.indexOfKey
 */
infix fun <T : SparseBooleanArray> Builder<T>.doesNotContainKey(key: Int): Builder<T> =
  assertThat("does not contain key %d", key) { it.indexOfKey(key) < 0 }

/**
 * Asserts that the subject contains exactly [expected] mappings.
 *
 * @see SparseBooleanArray.size
 */
infix fun <T : SparseBooleanArray> Builder<T>.hasSize(expected: Int): Builder<T> = assertEquals("has size %d", expected) { it.size() }

/**
 * Asserts that the subject contains no mappings.
 */
fun <T : SparseBooleanArray> Builder<T>.isEmpty(): Builder<T> = assertThat("is empty") { it.size() == 0 }

/**
 * Asserts that the subject contains at least one mapping.
 */
fun <T : SparseBooleanArray> Builder<T>.isNotEmpty(): Builder<T> = assertThat("is not empty") { it.size() != 0 }
