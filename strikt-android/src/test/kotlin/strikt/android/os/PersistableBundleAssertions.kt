package strikt.android.os

import android.os.PersistableBundle
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import strikt.android.fails
import strikt.api.expectThat
import strikt.assertions.isEqualTo
import strikt.assertions.isNotNull
import strikt.assertions.isNull

@RunWith(RobolectricTestRunner::class)
internal class PersistableBundleAssertions {
  private fun bundle(nested: String = "nested") =
    PersistableBundle().apply {
      putBoolean("boolean", true)
      putInt("int", 1)
      putString("string", "two")
      putBooleanArray("booleans", booleanArrayOf(true, false))
      putIntArray("ints", intArrayOf(3, 4))
      putLongArray("longs", longArrayOf(5L, 6L))
      putDoubleArray("doubles", doubleArrayOf(7.0, 8.0))
      putStringArray("strings", arrayOf("nine", "ten"))
      putPersistableBundle("bundle", PersistableBundle().apply { putString("key", nested) })
    }

  @Test
  fun isEquivalentTo() {
    expectThat(bundle()).isEquivalentTo(bundle())
    expectThat(PersistableBundle()).isEquivalentTo(PersistableBundle())
    fails { expectThat(bundle()).isEquivalentTo(PersistableBundle()) }
    fails { expectThat(bundle()).isEquivalentTo(bundle().apply { putInt("int", 2) }) }
    fails { expectThat(bundle()).isEquivalentTo(bundle().apply { putIntArray("ints", intArrayOf(4, 3)) }) }
    fails { expectThat(bundle()).isEquivalentTo(bundle().apply { putString("extra", "value") }) }
  }

  @Test
  fun `isEquivalentTo compares nested bundles`() {
    fails { expectThat(bundle()).isEquivalentTo(bundle(nested = "other")) }
  }

  @Test
  fun isNotEquivalentTo() {
    expectThat(bundle()).isNotEquivalentTo(PersistableBundle())
    expectThat(bundle()).isNotEquivalentTo(bundle(nested = "other"))
    fails { expectThat(bundle()).isNotEquivalentTo(bundle()) }
  }

  @Test
  fun persistableBundle() {
    expectThat(bundle())
      .persistableBundle("bundle")
      .isNotNull()
      .string("key")
      .isEqualTo("nested")
    expectThat(bundle()).persistableBundle("absent").isNull()
  }

  @Test
  fun `shared bundle assertions`() {
    expectThat(bundle()) {
      isNotEmpty()
      hasSize(9)
      containsKey("int")
      doesNotContainKey("absent")
      integer("int").isEqualTo(1)
      intArray("ints").isEqualTo(intArrayOf(3, 4))
    }
  }
}
