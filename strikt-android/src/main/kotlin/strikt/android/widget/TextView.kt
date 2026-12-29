package strikt.android.widget

import android.content.res.Resources.Theme
import android.widget.TextView
import strikt.api.Assertion.Builder

/**
 * Asserts that the view's text has the same characters as [expected].
 *
 * The comparison ignores any styling of the text, so a `Spanned` text is
 * equal to a `String` with the same characters.
 *
 * @see TextView.getText
 */
infix fun <T : TextView> Builder<T>.hasText(expected: CharSequence): Builder<T> =
  assert("has text %s", expected) {
    val actual = it.text
    if (expected.contentEquals(actual)) pass(actual = actual) else fail(actual = actual)
  }

/**
 * Asserts that the view's text does not have the same characters as
 * [unexpected].
 *
 * @see TextView.getText
 */
infix fun <T : TextView> Builder<T>.doesNotHaveText(unexpected: CharSequence): Builder<T> =
  assert("does not have text %s", unexpected) {
    val actual = it.text
    if (unexpected.contentEquals(actual)) fail(actual = actual) else pass(actual = actual)
  }

/**
 * Asserts that the color the view currently draws its text in is [color], a
 * color int such as `Color.RED` or `0xFFFF0000.toInt()`.
 *
 * @see TextView.getCurrentTextColor
 */
infix fun <T : TextView> Builder<T>.hasTextColor(color: Int): Builder<T> =
  assert("has text color %s", colorName(color)) {
    val actual = it.currentTextColor
    if (actual == color) pass(actual = colorName(actual)) else fail(actual = colorName(actual))
  }

/**
 * Asserts that the color the view currently draws its text in is not
 * [color], a color int such as `Color.RED` or `0xFFFF0000.toInt()`.
 *
 * @see TextView.getCurrentTextColor
 */
infix fun <T : TextView> Builder<T>.doesNotHaveTextColor(color: Int): Builder<T> =
  assert("does not have text color %s", colorName(color)) {
    val actual = it.currentTextColor
    if (actual != color) pass(actual = colorName(actual)) else fail(actual = colorName(actual))
  }

/**
 * Asserts that the color the view currently draws its text in is that of the
 * color resource [colorRes], e.g. `R.color.primary`, resolved against the
 * theme of the view's context.
 *
 * If the resource is a color state list, its default color is used.
 *
 * @see TextView.getCurrentTextColor
 */
infix fun <T : TextView> Builder<T>.hasTextColorResource(colorRes: Int): Builder<T> = hasTextColorResource(colorRes) { it.context.theme }

/**
 * Asserts that the color the view currently draws its text in is that of the
 * color resource [colorRes], e.g. `R.color.primary`, resolved against
 * [theme], or against no theme if it is `null`.
 *
 * If the resource is a color state list, its default color is used.
 *
 * @see TextView.getCurrentTextColor
 */
fun <T : TextView> Builder<T>.hasTextColorResource(
  colorRes: Int,
  theme: Theme?
): Builder<T> = hasTextColorResource(colorRes) { theme }

/**
 * Asserts that the color the view currently draws its text in is not that of
 * the color resource [colorRes], e.g. `R.color.primary`, resolved against the
 * theme of the view's context.
 *
 * If the resource is a color state list, its default color is used.
 *
 * @see TextView.getCurrentTextColor
 */
infix fun <T : TextView> Builder<T>.doesNotHaveTextColorResource(colorRes: Int): Builder<T> =
  doesNotHaveTextColorResource(colorRes) { it.context.theme }

/**
 * Asserts that the color the view currently draws its text in is not that of
 * the color resource [colorRes], e.g. `R.color.primary`, resolved against
 * [theme], or against no theme if it is `null`.
 *
 * If the resource is a color state list, its default color is used.
 *
 * @see TextView.getCurrentTextColor
 */
fun <T : TextView> Builder<T>.doesNotHaveTextColorResource(
  colorRes: Int,
  theme: Theme?
): Builder<T> = doesNotHaveTextColorResource(colorRes) { theme }

/**
 * Asserts that the view transforms its text to upper case, as set by
 * `android:textAllCaps` or [TextView.setAllCaps].
 *
 * This is about how the text is displayed: the value of [TextView.getText]
 * keeps its original case.
 */
fun <T : TextView> Builder<T>.isAllCaps(): Builder<T> = assertThat("is all caps") { it.hasAllCapsTransformation }

/**
 * Asserts that the view does not transform its text to upper case.
 *
 * @see isAllCaps
 */
fun <T : TextView> Builder<T>.isNotAllCaps(): Builder<T> = assertThat("is not all caps") { !it.hasAllCapsTransformation }

private inline fun <T : TextView> Builder<T>.hasTextColorResource(
  colorRes: Int,
  crossinline theme: (T) -> Theme?
): Builder<T> =
  assert("has the text color of resource %s", resourceName(colorRes)) {
    val expected = it.resources.getColor(colorRes, theme(it))
    val actual = it.currentTextColor
    if (actual == expected) {
      pass(actual = colorName(actual))
    } else {
      fail(actual = colorName(actual), description = "found %s, but the color of the resource is ${colorName(expected)}")
    }
  }

private inline fun <T : TextView> Builder<T>.doesNotHaveTextColorResource(
  colorRes: Int,
  crossinline theme: (T) -> Theme?
): Builder<T> =
  assert("does not have the text color of resource %s", resourceName(colorRes)) {
    val unexpected = it.resources.getColor(colorRes, theme(it))
    val actual = it.currentTextColor
    if (actual != unexpected) pass(actual = colorName(actual)) else fail(actual = colorName(actual))
  }

/**
 * Whether the view has the transformation method that upper-cases its text.
 *
 * This is what `TextView.isAllCaps` checks, but that was only added in API
 * 28, and the class of the transformation method is not part of the public
 * API, so it is looked up by name.
 */
private val TextView.hasAllCapsTransformation: Boolean
  get() =
    generateSequence<Class<*>>(transformationMethod?.javaClass) { it.superclass }
      .any { it.name == "android.text.method.AllCapsTransformationMethod" }

/**
 * Formats a color int the way it is written in resources, e.g. `#FFFF0000`.
 */
private fun colorName(color: Int): String = "#" + Integer.toHexString(color).uppercase().padStart(8, '0')

/**
 * The resource id as hex, which is how it appears in `R` and in the tooling.
 * The resource's name is not used as looking it up can itself fail.
 */
private fun resourceName(resId: Int): String = "0x${Integer.toHexString(resId)}"
