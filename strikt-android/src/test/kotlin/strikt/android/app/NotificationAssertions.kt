package strikt.android.app

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import strikt.android.fails
import strikt.android.os.string
import strikt.api.expectThat
import strikt.assertions.isEqualTo
import strikt.assertions.isNotNull
import strikt.assertions.isNull
import strikt.assertions.isSameInstanceAs

@RunWith(RobolectricTestRunner::class)
internal class NotificationAssertions {
  private val context: Context = RuntimeEnvironment.getApplication()

  @Test
  fun extras() {
    val notification = Notification().apply { extras.putString("key", "value") }

    expectThat(notification)
      .extras
      .isNotNull()
      .string("key")
      .isEqualTo("value")
  }

  @Test
  fun `contentIntent and deleteIntent`() {
    val intent = PendingIntent.getActivity(context, 0, Intent("action"), PendingIntent.FLAG_IMMUTABLE)
    val notification = Notification().apply { contentIntent = intent }

    expectThat(notification) {
      contentIntent.isSameInstanceAs(intent)
      deleteIntent.isNull()
    }
  }

  @Test
  fun tickerText() {
    expectThat(Notification().apply { tickerText = StringBuilder("ticker") }).tickerText.isEqualTo("ticker")
    expectThat(Notification()).tickerText.isNull()
  }

  @Test
  fun hasFlags() {
    val notification =
      Notification().apply { flags = Notification.FLAG_ONGOING_EVENT or Notification.FLAG_NO_CLEAR }

    expectThat(notification)
      .hasFlags(Notification.FLAG_ONGOING_EVENT)
      .hasFlags(Notification.FLAG_ONGOING_EVENT or Notification.FLAG_NO_CLEAR)
    fails { expectThat(notification).hasFlags(Notification.FLAG_AUTO_CANCEL) }
    fails { expectThat(notification).hasFlags(Notification.FLAG_ONGOING_EVENT or Notification.FLAG_AUTO_CANCEL) }
  }

  @Test
  fun doesNotHaveFlags() {
    val notification = Notification().apply { flags = Notification.FLAG_ONGOING_EVENT }

    expectThat(notification).doesNotHaveFlags(Notification.FLAG_AUTO_CANCEL or Notification.FLAG_NO_CLEAR)
    fails { expectThat(notification).doesNotHaveFlags(Notification.FLAG_ONGOING_EVENT) }
    fails { expectThat(notification).doesNotHaveFlags(Notification.FLAG_ONGOING_EVENT or Notification.FLAG_NO_CLEAR) }
  }

  @Test
  fun `action title`() {
    val action = Notification.Action.Builder(null, StringBuilder("title"), null).build()

    expectThat(action).title.isEqualTo("title")
    fails { expectThat(action).title.isEqualTo("other") }
  }
}
