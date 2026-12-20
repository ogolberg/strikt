package strikt.android.os

import android.os.Parcel
import android.os.Parcelable
import strikt.api.Assertion.Builder

/**
 * Asserts that the subject is equal to the instance [creator] creates from it
 * after it has been written to a [Parcel].
 */
infix fun <T : Parcelable> Builder<T>.recreatesEqual(creator: Parcelable.Creator<T>): Builder<T> =
  assert("is equal to itself after being written to and read from a parcel") {
    val recreated =
      withParcel { parcel ->
        it.writeToParcel(parcel, 0)
        parcel.setDataPosition(0)
        creator.createFromParcel(parcel)
      }
    if (it == recreated) pass(actual = recreated) else fail(actual = recreated)
  }

/**
 * Asserts that the subject is written to a [Parcel] as the same bytes as
 * [other].
 */
infix fun <T : Parcelable> Builder<T>.marshallsEquallyTo(other: Parcelable): Builder<T> =
  assertThat("marshalls equally to %s", other) {
    it.marshall().contentEquals(other.marshall())
  }

private fun Parcelable.marshall(): ByteArray =
  withParcel { parcel ->
    writeToParcel(parcel, 0)
    parcel.marshall()
  }

private inline fun <R> withParcel(block: (Parcel) -> R): R {
  val parcel = Parcel.obtain()
  try {
    return block(parcel)
  } finally {
    parcel.recycle()
  }
}
