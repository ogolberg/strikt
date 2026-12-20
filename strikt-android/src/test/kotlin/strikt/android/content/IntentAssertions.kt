package strikt.android.content

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import strikt.android.fails
import strikt.android.os.string
import strikt.api.expectThat
import strikt.assertions.all
import strikt.assertions.any
import strikt.assertions.containsExactlyInAnyOrder
import strikt.assertions.isEqualTo
import strikt.assertions.isNotNull
import strikt.assertions.isNull

@RunWith(RobolectricTestRunner::class)
internal class IntentAssertions {
  @Test
  fun hasComponent() {
    val intent = Intent().setClassName("com.foo", "com.foo.Bar")

    expectThat(intent)
      .hasComponent("com.foo", "com.foo.Bar")
      .hasComponent(ComponentName("com.foo", "com.foo.Bar"))
      .hasComponentPackage("com.foo")
      .hasComponentClass("com.foo.Bar")
    fails { expectThat(intent).hasComponent("com.foo", "com.foo.Baz") }
    fails { expectThat(intent).hasComponent(ComponentName("com.baz", "com.foo.Bar")) }
    fails { expectThat(intent).hasComponentPackage("com.baz") }
    fails { expectThat(intent).hasComponentClass("com.foo.Baz") }
  }

  @Test
  fun `hasComponentClass with a class`() {
    val intent = Intent().setClassName("com.foo", Activity::class.java.name)

    expectThat(intent).hasComponentClass(Activity::class.java).hasComponentClass(Activity::class)
    fails { expectThat(intent).hasComponentClass(String::class.java) }
    fails { expectThat(intent).hasComponentClass(String::class) }
  }

  @Test
  fun `component assertions fail if there is no component`() {
    fails { expectThat(Intent()).hasComponentClass("com.foo.Bar") }
    fails { expectThat(Intent()).hasComponentPackage("com.foo") }
  }

  @Test
  fun hasPackage() {
    expectThat(Intent().setPackage("com.foo")).hasPackage("com.foo")
    expectThat(Intent()).hasPackage(null)
    fails { expectThat(Intent().setPackage("com.foo")).hasPackage("com.bar") }
  }

  @Test
  fun `hasAction and hasNoAction`() {
    expectThat(Intent(Intent.ACTION_VIEW)).hasAction(Intent.ACTION_VIEW)
    expectThat(Intent()).hasNoAction().hasAction(null)
    fails { expectThat(Intent(Intent.ACTION_VIEW)).hasAction(Intent.ACTION_SEND) }
    fails { expectThat(Intent(Intent.ACTION_VIEW)).hasNoAction() }
  }

  @Test
  fun hasData() {
    val uri = Uri.parse("https://strikt.io/")

    expectThat(Intent().setData(uri)).hasData(uri).hasData(Uri.parse("https://strikt.io/"))
    expectThat(Intent()).hasData(null)
    fails { expectThat(Intent().setData(uri)).hasData(Uri.parse("https://example.com/")) }
  }

  @Test
  fun hasType() {
    expectThat(Intent().setType("text/plain")).hasType("text/plain")
    fails { expectThat(Intent().setType("text/plain")).hasType("image/png") }
  }

  @Test
  fun hasFlags() {
    val intent = Intent().setFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)

    expectThat(intent)
      .hasFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      .hasFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
    fails { expectThat(intent).hasFlags(Intent.FLAG_ACTIVITY_NO_HISTORY) }
    fails { expectThat(intent).hasFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_NO_HISTORY) }
  }

  @Test
  fun filtersEquallyTo() {
    val intent = Intent(Intent.ACTION_VIEW).putExtra("key", "value")

    expectThat(intent).filtersEquallyTo(Intent(Intent.ACTION_VIEW))
    fails { expectThat(intent).filtersEquallyTo(Intent(Intent.ACTION_SEND)) }
    fails { expectThat(intent).filtersEquallyTo(null) }
  }

  @Test
  fun extras() {
    expectThat(Intent().putExtra("key", "value"))
      .extras
      .isNotNull()
      .string("key")
      .isEqualTo("value")
    expectThat(Intent()).extras.isNull()
  }

  @Test
  fun categories() {
    val intent = Intent().addCategory(Intent.CATEGORY_HOME).addCategory(Intent.CATEGORY_DEFAULT)

    expectThat(intent).categories.isNotNull().containsExactlyInAnyOrder(Intent.CATEGORY_HOME, Intent.CATEGORY_DEFAULT)
    expectThat(Intent()).categories.isNull()
  }

  @Test
  fun `assertions on the elements of a collection of intents`() {
    val intents = listOf(Intent(Intent.ACTION_VIEW), Intent(Intent.ACTION_SEND))

    expectThat(intents).any { hasAction(Intent.ACTION_SEND) }
    fails { expectThat(intents).all { hasAction(Intent.ACTION_SEND) } }
  }
}
