package strikt.android.util

import android.util.SparseBooleanArray
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import strikt.android.fails
import strikt.api.expectThat

@RunWith(RobolectricTestRunner::class)
internal class SparseBooleanArrayAssertions {
  private val subject =
    SparseBooleanArray().apply {
      put(1, true)
      put(2, false)
    }

  @Test
  fun hasTrueValueAt() {
    expectThat(subject).hasTrueValueAt(1)
    fails { expectThat(subject).hasTrueValueAt(2) }
    fails { expectThat(subject).hasTrueValueAt(3) }
  }

  @Test
  fun hasFalseValueAt() {
    expectThat(subject).hasFalseValueAt(2)
    fails { expectThat(subject).hasFalseValueAt(1) }
  }

  @Test
  fun `hasFalseValueAt fails for an absent key`() {
    fails { expectThat(subject).hasFalseValueAt(3) }
  }

  @Test
  fun containsKey() {
    expectThat(subject).containsKey(1).containsKey(2)
    fails { expectThat(subject).containsKey(3) }
  }

  @Test
  fun doesNotContainKey() {
    expectThat(subject).doesNotContainKey(3)
    fails { expectThat(subject).doesNotContainKey(1) }
  }

  @Test
  fun hasSize() {
    expectThat(subject).hasSize(2)
    fails { expectThat(subject).hasSize(1) }
  }

  @Test
  fun `isEmpty and isNotEmpty`() {
    expectThat(SparseBooleanArray()).isEmpty()
    expectThat(subject).isNotEmpty()
    fails { expectThat(subject).isEmpty() }
    fails { expectThat(SparseBooleanArray()).isNotEmpty() }
  }
}
