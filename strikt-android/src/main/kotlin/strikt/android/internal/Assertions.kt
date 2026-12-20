package strikt.android.internal

import strikt.api.Assertion.Builder

/**
 * Asserts that the value derived from the subject by [actual] equals
 * [expected], reporting the derived value on both success and failure.
 */
internal inline fun <T, V> Builder<T>.assertEquals(
  description: String,
  expected: V,
  crossinline actual: (T) -> V
): Builder<T> =
  assert(description, expected) {
    val value = actual(it)
    if (value == expected) pass(actual = value) else fail(actual = value)
  }

/**
 * Asserts that the value derived from the subject by [actual] does not equal
 * [unexpected].
 */
internal inline fun <T, V> Builder<T>.assertNotEquals(
  description: String,
  unexpected: V,
  crossinline actual: (T) -> V
): Builder<T> =
  assert(description, unexpected) {
    val value = actual(it)
    if (value != unexpected) pass(actual = value) else fail(actual = value)
  }

/**
 * Lists the individual bits set in [flags] as hex strings, so that failure
 * messages for flag assertions are readable.
 */
internal fun flagNames(flags: Int): List<String> =
  (0 until Int.SIZE_BITS)
    .map { 1 shl it }
    .filter { flags and it == it }
    .map { "0x${Integer.toHexString(it)}" }
