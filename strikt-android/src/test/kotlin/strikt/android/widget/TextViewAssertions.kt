package strikt.android.widget

import android.graphics.Color
import android.os.Build.VERSION_CODES
import android.text.SpannableString
import android.text.style.UnderlineSpan
import android.widget.Button
import android.widget.TextView
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import strikt.android.fails
import strikt.android.view.isVisible
import strikt.api.expectThat
import strikt.assertions.contains
import strikt.assertions.isNotNull

@RunWith(RobolectricTestRunner::class)
internal class TextViewAssertions {
  private val view = TextView(RuntimeEnvironment.getApplication()).apply { text = "fnord" }

  @Test
  fun `hasText and doesNotHaveText`() {
    expectThat(view).hasText("fnord").doesNotHaveText("catflap").doesNotHaveText("FNORD")
    fails { expectThat(view).hasText("catflap") }
    fails { expectThat(view).hasText("FNORD") }
    fails { expectThat(view).doesNotHaveText("fnord") }
  }

  @Test
  fun `hasText ignores the styling of the text`() {
    view.text = SpannableString("fnord").apply { setSpan(UnderlineSpan(), 0, 5, 0) }

    expectThat(view).hasText("fnord").hasText(StringBuilder("fnord"))
    fails { expectThat(view).doesNotHaveText("fnord") }
  }

  @Test
  fun `hasText with an empty text`() {
    view.text = null

    expectThat(view).hasText("").doesNotHaveText("fnord")
    fails { expectThat(view).hasText("fnord") }
  }

  @Test
  fun `hasTextColor and doesNotHaveTextColor`() {
    view.setTextColor(Color.RED)

    expectThat(view).hasTextColor(Color.RED).doesNotHaveTextColor(Color.BLUE)
    fails { expectThat(view).hasTextColor(Color.BLUE) }
    fails { expectThat(view).doesNotHaveTextColor(Color.RED) }
  }

  @Test
  fun `a failed hasTextColor reports the colors as hex`() {
    view.setTextColor(Color.RED)

    expectThat(fails { expectThat(view).hasTextColor(0x0000FF) }.message)
      .isNotNull()
      .contains("#000000FF")
      .contains("#FFFF0000")
  }

  @Test
  fun `hasTextColorResource and doesNotHaveTextColorResource`() {
    view.setTextColor(Color.BLACK)

    expectThat(view)
      .hasTextColorResource(android.R.color.black)
      .hasTextColorResource(android.R.color.black, null)
      .hasTextColorResource(android.R.color.black, view.context.theme)
      .doesNotHaveTextColorResource(android.R.color.white)
      .doesNotHaveTextColorResource(android.R.color.white, null)
    fails { expectThat(view).hasTextColorResource(android.R.color.white) }
    fails { expectThat(view).hasTextColorResource(android.R.color.white, null) }
    fails { expectThat(view).doesNotHaveTextColorResource(android.R.color.black) }
    fails { expectThat(view).doesNotHaveTextColorResource(android.R.color.black, null) }
  }

  @Test
  fun `a failed hasTextColorResource reports the color of the resource`() {
    view.setTextColor(Color.BLACK)

    expectThat(fails { expectThat(view).hasTextColorResource(android.R.color.white) }.message)
      .isNotNull()
      .contains("#FFFFFFFF")
      .contains("#FF000000")
  }

  @Test
  @Config(sdk = [VERSION_CODES.O, VERSION_CODES.O_MR1, VERSION_CODES.P, VERSION_CODES.UPSIDE_DOWN_CAKE])
  fun `isAllCaps and isNotAllCaps`() {
    expectThat(view).isNotAllCaps()
    fails { expectThat(view).isAllCaps() }

    view.isAllCaps = true
    expectThat(view).isAllCaps().hasText("fnord")
    fails { expectThat(view).isNotAllCaps() }

    view.isAllCaps = false
    expectThat(view).isNotAllCaps()
  }

  @Test
  fun `assertions apply to subclasses and combine with view assertions`() {
    val button = Button(RuntimeEnvironment.getApplication()).apply { text = "OK" }

    expectThat(button).hasText("OK").isVisible().get { isClickable }
  }
}
