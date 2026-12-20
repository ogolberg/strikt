package strikt.android.os

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import strikt.android.content.hasAction
import strikt.android.fails
import strikt.api.expectThat
import strikt.assertions.containsExactly
import strikt.assertions.isEqualTo
import strikt.assertions.isFalse
import strikt.assertions.isNotNull
import strikt.assertions.isNull
import strikt.assertions.isTrue
import strikt.assertions.single

@RunWith(RobolectricTestRunner::class)
internal class BundleAssertions {
  @Test
  fun `isEmpty and isNotEmpty`() {
    val bundle = Bundle().apply { putInt("key", 1) }

    expectThat(Bundle()).isEmpty()
    expectThat(bundle).isNotEmpty()
    expectThat(PersistableBundle()).isEmpty()
    fails { expectThat(bundle).isEmpty() }
    fails { expectThat(Bundle()).isNotEmpty() }
  }

  @Test
  fun hasSize() {
    val bundle =
      Bundle().apply {
        putInt("a", 1)
        putInt("b", 2)
      }

    expectThat(bundle).hasSize(2)
    fails { expectThat(bundle).hasSize(1) }
  }

  @Test
  fun `containsKey and doesNotContainKey`() {
    val bundle = Bundle().apply { putString("key", null) }

    expectThat(bundle).containsKey("key").doesNotContainKey("other")
    fails { expectThat(bundle).containsKey("other") }
    fails { expectThat(bundle).doesNotContainKey("key") }
  }

  @Test
  fun `primitive values`() {
    val bundle =
      Bundle().apply {
        putBoolean("boolean", true)
        putInt("int", 1)
        putLong("long", 2L)
        putDouble("double", 3.0)
        putString("string", "four")
      }

    expectThat(bundle) {
      bool("boolean").isTrue()
      bool("absent").isFalse()
      integer("int").isEqualTo(1)
      longInt("long").isEqualTo(2L)
      doubleFloat("double").isEqualTo(3.0)
      string("string").isEqualTo("four")
      string("absent").isNull()
    }
    fails { expectThat(bundle).bool("boolean").isFalse() }
    fails { expectThat(bundle).integer("int").isEqualTo(2) }
    fails { expectThat(bundle).longInt("long").isEqualTo(3L) }
    fails { expectThat(bundle).doubleFloat("double").isEqualTo(4.0) }
    fails { expectThat(bundle).string("string").isEqualTo("five") }
  }

  @Test
  fun `array values`() {
    val bundle =
      Bundle().apply {
        putBooleanArray("booleans", booleanArrayOf(true, false))
        putIntArray("ints", intArrayOf(1, 2))
        putLongArray("longs", longArrayOf(3L, 4L))
        putDoubleArray("doubles", doubleArrayOf(5.0, 6.0))
        putStringArray("strings", arrayOf("seven", "eight"))
        putByteArray("bytes", byteArrayOf(9, 10))
      }

    expectThat(bundle) {
      booleanArray("booleans").isEqualTo(booleanArrayOf(true, false))
      intArray("ints").isEqualTo(intArrayOf(1, 2))
      longArray("longs").isEqualTo(longArrayOf(3L, 4L))
      doubleArray("doubles").isEqualTo(doubleArrayOf(5.0, 6.0))
      stringArray("strings").isEqualTo(arrayOf("seven", "eight"))
      byteArray("bytes").isEqualTo(byteArrayOf(9, 10))
      intArray("absent").isNull()
    }
    fails { expectThat(bundle).intArray("ints").isEqualTo(intArrayOf(2, 1)) }
    fails { expectThat(bundle).byteArray("bytes").isEqualTo(byteArrayOf(9)) }
  }

  @Test
  fun `list values`() {
    val bundle =
      Bundle().apply {
        putIntegerArrayList("ints", arrayListOf(1, 2))
        putStringArrayList("strings", arrayListOf("three", "four"))
        putParcelableArrayList("parcelables", arrayListOf(Intent(Intent.ACTION_VIEW)))
      }

    expectThat(bundle) {
      integerArrayList("ints").isNotNull().containsExactly(1, 2)
      stringArrayList("strings").isNotNull().containsExactly("three", "four")
      parcelableArrayList<Intent>("parcelables").isNotNull().single().hasAction(Intent.ACTION_VIEW)
      stringArrayList("absent").isNull()
    }
    fails { expectThat(bundle).integerArrayList("ints").isNotNull().containsExactly(2, 1) }
  }

  @Test
  fun parcelable() {
    val bundle = Bundle().apply { putParcelable("intent", Intent(Intent.ACTION_VIEW)) }

    expectThat(bundle).parcelable<Intent>("intent").isNotNull().hasAction(Intent.ACTION_VIEW)
    expectThat(bundle).parcelable<Intent>("absent").isNull()
    fails { expectThat(bundle).parcelable<Intent>("intent").isNotNull().hasAction(Intent.ACTION_SEND) }
  }

  @Test
  fun serializable() {
    val bundle = Bundle().apply { putSerializable("key", "value") }

    expectThat(bundle).serializable("key").isEqualTo("value")
    fails { expectThat(bundle).serializable("key").isEqualTo("other") }
  }
}
