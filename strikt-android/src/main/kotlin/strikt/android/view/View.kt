package strikt.android.view

import android.view.View
import strikt.android.internal.assertEquals
import strikt.android.internal.assertNotEquals
import strikt.api.Assertion.Builder

/**
 * Asserts that the view's visibility is [View.VISIBLE].
 *
 * This only looks at the view's own visibility, not at that of its ancestors
 * or at whether the view is attached to a window.
 *
 * @see View.getVisibility
 */
fun <T : View> Builder<T>.isVisible(): Builder<T> = hasVisibility("is visible", View.VISIBLE)

/**
 * Asserts that the view's visibility is not [View.VISIBLE], i.e. that it is
 * either [View.INVISIBLE] or [View.GONE].
 *
 * @see View.getVisibility
 */
fun <T : View> Builder<T>.isNotVisible(): Builder<T> = doesNotHaveVisibility("is not visible", View.VISIBLE)

/**
 * Asserts that the view's visibility is [View.INVISIBLE].
 *
 * @see View.getVisibility
 */
fun <T : View> Builder<T>.isInvisible(): Builder<T> = hasVisibility("is invisible", View.INVISIBLE)

/**
 * Asserts that the view's visibility is not [View.INVISIBLE], i.e. that it is
 * either [View.VISIBLE] or [View.GONE].
 *
 * @see View.getVisibility
 */
fun <T : View> Builder<T>.isNotInvisible(): Builder<T> = doesNotHaveVisibility("is not invisible", View.INVISIBLE)

/**
 * Asserts that the view's visibility is [View.GONE].
 *
 * @see View.getVisibility
 */
fun <T : View> Builder<T>.isGone(): Builder<T> = hasVisibility("is gone", View.GONE)

/**
 * Asserts that the view's visibility is not [View.GONE], i.e. that it is
 * either [View.VISIBLE] or [View.INVISIBLE].
 *
 * @see View.getVisibility
 */
fun <T : View> Builder<T>.isNotGone(): Builder<T> = doesNotHaveVisibility("is not gone", View.GONE)

/**
 * Asserts that the view has a content description that is not blank.
 *
 * @see View.getContentDescription
 */
fun <T : View> Builder<T>.hasContentDescription(): Builder<T> =
  assert("has a content description") {
    val actual = it.contentDescription
    if (actual.isNullOrBlank()) fail(actual = actual) else pass(actual = actual)
  }

/**
 * Asserts that the view has no content description, or one that is blank.
 *
 * @see View.getContentDescription
 */
fun <T : View> Builder<T>.hasNoContentDescription(): Builder<T> =
  assert("has no content description") {
    val actual = it.contentDescription
    if (actual.isNullOrBlank()) pass(actual = actual) else fail(actual = actual)
  }

/**
 * Asserts that the view's content description has the same characters as
 * [expected].
 *
 * @see View.getContentDescription
 */
infix fun <T : View> Builder<T>.hasContentDescription(expected: CharSequence): Builder<T> =
  assert("has content description %s", expected) {
    val actual = it.contentDescription
    if (expected.contentEquals(actual)) pass(actual = actual) else fail(actual = actual)
  }

/**
 * Asserts that the view's content description does not have the same
 * characters as [unexpected]. Passes if the view has no content description.
 *
 * @see View.getContentDescription
 */
infix fun <T : View> Builder<T>.doesNotHaveContentDescription(unexpected: CharSequence): Builder<T> =
  assert("does not have content description %s", unexpected) {
    val actual = it.contentDescription
    if (unexpected.contentEquals(actual)) fail(actual = actual) else pass(actual = actual)
  }

/**
 * Asserts that the view's tag is equal to [expected].
 *
 * @see View.getTag
 */
infix fun <T : View> Builder<T>.hasTag(expected: Any?): Builder<T> = assertEquals("has tag %s", expected) { it.tag }

/**
 * Asserts that the view's tag is not equal to [unexpected].
 *
 * @see View.getTag
 */
infix fun <T : View> Builder<T>.doesNotHaveTag(unexpected: Any?): Builder<T> =
  assertNotEquals("does not have tag %s", unexpected) { it.tag }

/**
 * Asserts that the tag the view associates with [key], which is a resource
 * id, is equal to [expected].
 *
 * @see View.getTag
 */
fun <T : View> Builder<T>.hasTag(
  key: Int,
  expected: Any?
): Builder<T> = assertEquals("has tag %s for key ${resourceKey(key)}", expected) { it.getTag(key) }

/**
 * Asserts that the tag the view associates with [key], which is a resource
 * id, is not equal to [unexpected]. Passes if there is no tag for [key],
 * unless [unexpected] is `null`.
 *
 * @see View.getTag
 */
fun <T : View> Builder<T>.doesNotHaveTag(
  key: Int,
  unexpected: Any?
): Builder<T> = assertNotEquals("does not have tag %s for key ${resourceKey(key)}", unexpected) { it.getTag(key) }

/**
 * Asserts that the view is enabled.
 *
 * @see View.isEnabled
 */
fun <T : View> Builder<T>.isEnabled(): Builder<T> = assertThat("is enabled") { it.isEnabled }

/**
 * Asserts that the view is not enabled.
 *
 * @see View.isEnabled
 */
fun <T : View> Builder<T>.isNotEnabled(): Builder<T> = assertThat("is not enabled") { !it.isEnabled }

/**
 * Asserts that the view has focus itself. Fails for a view group in which a
 * descendant has focus.
 *
 * @see View.isFocused
 */
fun <T : View> Builder<T>.isFocused(): Builder<T> = assertThat("is focused") { it.isFocused }

/**
 * Asserts that the view does not have focus itself.
 *
 * @see View.isFocused
 */
fun <T : View> Builder<T>.isNotFocused(): Builder<T> = assertThat("is not focused") { !it.isFocused }

/**
 * Asserts that the view can take focus.
 *
 * @see View.isFocusable
 */
fun <T : View> Builder<T>.isFocusable(): Builder<T> = assertThat("is focusable") { it.isFocusable }

/**
 * Asserts that the view cannot take focus.
 *
 * @see View.isFocusable
 */
fun <T : View> Builder<T>.isNotFocusable(): Builder<T> = assertThat("is not focusable") { !it.isFocusable }

/**
 * Asserts that the view can take focus in touch mode.
 *
 * @see View.isFocusableInTouchMode
 */
fun <T : View> Builder<T>.isFocusableInTouchMode(): Builder<T> = assertThat("is focusable in touch mode") { it.isFocusableInTouchMode }

/**
 * Asserts that the view cannot take focus in touch mode.
 *
 * @see View.isFocusableInTouchMode
 */
fun <T : View> Builder<T>.isNotFocusableInTouchMode(): Builder<T> =
  assertThat("is not focusable in touch mode") { !it.isFocusableInTouchMode }

/**
 * Asserts that the view reacts to clicks.
 *
 * @see View.isClickable
 */
fun <T : View> Builder<T>.isClickable(): Builder<T> = assertThat("is clickable") { it.isClickable }

/**
 * Asserts that the view does not react to clicks.
 *
 * @see View.isClickable
 */
fun <T : View> Builder<T>.isNotClickable(): Builder<T> = assertThat("is not clickable") { !it.isClickable }

/**
 * Asserts that the view reacts to long clicks.
 *
 * @see View.isLongClickable
 */
fun <T : View> Builder<T>.isLongClickable(): Builder<T> = assertThat("is long clickable") { it.isLongClickable }

/**
 * Asserts that the view does not react to long clicks.
 *
 * @see View.isLongClickable
 */
fun <T : View> Builder<T>.isNotLongClickable(): Builder<T> = assertThat("is not long clickable") { !it.isLongClickable }

private fun <T : View> Builder<T>.hasVisibility(
  description: String,
  expected: Int
): Builder<T> =
  assert(description) {
    val actual = it.visibility
    if (actual == expected) pass(actual = visibilityName(actual)) else fail(actual = visibilityName(actual))
  }

private fun <T : View> Builder<T>.doesNotHaveVisibility(
  description: String,
  unexpected: Int
): Builder<T> =
  assert(description) {
    val actual = it.visibility
    if (actual != unexpected) pass(actual = visibilityName(actual)) else fail(actual = visibilityName(actual))
  }

private fun visibilityName(visibility: Int): String =
  when (visibility) {
    View.VISIBLE -> "VISIBLE"
    View.INVISIBLE -> "INVISIBLE"
    View.GONE -> "GONE"
    else -> visibility.toString()
  }

private fun resourceKey(key: Int): String = "0x${Integer.toHexString(key)}"
