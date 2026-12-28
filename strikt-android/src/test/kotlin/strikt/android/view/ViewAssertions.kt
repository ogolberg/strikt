package strikt.android.view

import android.view.View
import android.widget.FrameLayout
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import strikt.android.fails
import strikt.api.expectThat
import strikt.assertions.contains
import strikt.assertions.isNotNull
import strikt.assertions.isTrue

@RunWith(RobolectricTestRunner::class)
internal class ViewAssertions {
  private val view = View(RuntimeEnvironment.getApplication())

  @Test
  fun `isVisible and isNotVisible`() {
    expectThat(view).isVisible()
    fails { expectThat(view).isNotVisible() }

    view.visibility = View.INVISIBLE
    expectThat(view).isNotVisible()
    fails { expectThat(view).isVisible() }

    view.visibility = View.GONE
    expectThat(view).isNotVisible()
    fails { expectThat(view).isVisible() }
  }

  @Test
  fun `isInvisible and isNotInvisible`() {
    expectThat(view).isNotInvisible()
    fails { expectThat(view).isInvisible() }

    view.visibility = View.INVISIBLE
    expectThat(view).isInvisible()
    fails { expectThat(view).isNotInvisible() }

    view.visibility = View.GONE
    expectThat(view).isNotInvisible()
    fails { expectThat(view).isInvisible() }
  }

  @Test
  fun `isGone and isNotGone`() {
    expectThat(view).isNotGone()
    fails { expectThat(view).isGone() }

    view.visibility = View.INVISIBLE
    expectThat(view).isNotGone()
    fails { expectThat(view).isGone() }

    view.visibility = View.GONE
    expectThat(view).isGone()
    fails { expectThat(view).isNotGone() }
  }

  @Test
  fun `a failed visibility assertion reports the actual visibility`() {
    view.visibility = View.GONE

    expectThat(fails { expectThat(view).isVisible() }.message).isNotNull().contains("GONE")
  }

  @Test
  fun `hasContentDescription and hasNoContentDescription`() {
    expectThat(view).hasNoContentDescription()
    fails { expectThat(view).hasContentDescription() }

    view.contentDescription = "  "
    expectThat(view).hasNoContentDescription()
    fails { expectThat(view).hasContentDescription() }

    view.contentDescription = "a button"
    expectThat(view).hasContentDescription()
    fails { expectThat(view).hasNoContentDescription() }
  }

  @Test
  fun `hasContentDescription and doesNotHaveContentDescription with a value`() {
    expectThat(view).doesNotHaveContentDescription("a button")
    fails { expectThat(view).hasContentDescription("a button") }

    view.contentDescription = "a button"
    expectThat(view)
      .hasContentDescription("a button")
      .hasContentDescription(StringBuilder("a button"))
      .doesNotHaveContentDescription("a label")
    fails { expectThat(view).hasContentDescription("a label") }
    fails { expectThat(view).doesNotHaveContentDescription("a button") }
  }

  @Test
  fun `hasTag and doesNotHaveTag`() {
    expectThat(view).hasTag(null).doesNotHaveTag("fnord")
    fails { expectThat(view).hasTag("fnord") }
    fails { expectThat(view).doesNotHaveTag(null) }

    view.tag = "fnord"
    expectThat(view).hasTag("fnord").doesNotHaveTag("catflap").doesNotHaveTag(null)
    fails { expectThat(view).hasTag("catflap") }
    fails { expectThat(view).hasTag(null) }
    fails { expectThat(view).doesNotHaveTag("fnord") }
  }

  @Test
  fun `hasTag and doesNotHaveTag with a key`() {
    expectThat(view).hasTag(KEY, null).doesNotHaveTag(KEY, "fnord")
    fails { expectThat(view).hasTag(KEY, "fnord") }

    view.setTag(KEY, "fnord")
    view.tag = "catflap"
    expectThat(view)
      .hasTag(KEY, "fnord")
      .doesNotHaveTag(KEY, "catflap")
      .doesNotHaveTag(OTHER_KEY, "fnord")
    fails { expectThat(view).hasTag(KEY, "catflap") }
    fails { expectThat(view).hasTag(OTHER_KEY, "fnord") }
    fails { expectThat(view).doesNotHaveTag(KEY, "fnord") }
  }

  @Test
  fun `isEnabled and isNotEnabled`() {
    expectThat(view).isEnabled()
    fails { expectThat(view).isNotEnabled() }

    view.isEnabled = false
    expectThat(view).isNotEnabled()
    fails { expectThat(view).isEnabled() }
  }

  @Test
  fun `isFocusable and isNotFocusable`() {
    expectThat(view).isNotFocusable()
    fails { expectThat(view).isFocusable() }

    view.isFocusable = true
    expectThat(view).isFocusable()
    fails { expectThat(view).isNotFocusable() }
  }

  @Test
  fun `isFocusableInTouchMode and isNotFocusableInTouchMode`() {
    expectThat(view).isNotFocusableInTouchMode()
    fails { expectThat(view).isFocusableInTouchMode() }

    view.isFocusableInTouchMode = true
    expectThat(view).isFocusableInTouchMode()
    fails { expectThat(view).isNotFocusableInTouchMode() }
  }

  @Test
  fun `isFocused and isNotFocused`() {
    expectThat(view).isNotFocused()
    fails { expectThat(view).isFocused() }

    view.isFocusable = true
    view.isFocusableInTouchMode = true
    expectThat(view.requestFocus()).describedAs("focus was taken").isTrue()
    expectThat(view).isFocused()
    fails { expectThat(view).isNotFocused() }
  }

  @Test
  fun `isFocused fails for the parent of a focused view`() {
    val parent = FrameLayout(RuntimeEnvironment.getApplication()).apply { addView(view) }
    view.isFocusable = true
    view.isFocusableInTouchMode = true
    view.requestFocus()

    expectThat(view).isFocused()
    expectThat(parent).isNotFocused()
    fails { expectThat(parent).isFocused() }
  }

  @Test
  fun `isClickable and isNotClickable`() {
    expectThat(view).isNotClickable()
    fails { expectThat(view).isClickable() }

    view.isClickable = true
    expectThat(view).isClickable()
    fails { expectThat(view).isNotClickable() }
  }

  @Test
  fun `isLongClickable and isNotLongClickable`() {
    expectThat(view).isNotLongClickable()
    fails { expectThat(view).isLongClickable() }

    view.isLongClickable = true
    expectThat(view).isLongClickable()
    fails { expectThat(view).isNotLongClickable() }
  }

  @Test
  fun `assertions keep the subject type`() {
    val layout = FrameLayout(RuntimeEnvironment.getApplication())

    expectThat(layout).isVisible().isEnabled().get { childCount }
  }

  private companion object {
    // View tag keys have to look like application resource ids
    const val KEY = 0x7f010001
    const val OTHER_KEY = 0x7f010002
  }
}
