package strikt.android.os

import android.accounts.Account
import android.content.Intent
import android.os.Parcel
import android.os.Parcelable
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import strikt.android.fails
import strikt.api.expectThat

@RunWith(RobolectricTestRunner::class)
internal class ParcelableAssertions {
  /** Is not equal to the instance created from its parcelled form. */
  private class Lossy(
    val value: Int
  ) : Parcelable {
    override fun describeContents() = 0

    override fun writeToParcel(
      dest: Parcel,
      flags: Int
    ) = dest.writeInt(value)

    override fun equals(other: Any?) = other is Lossy && other.value == value

    override fun hashCode() = value

    companion object CREATOR : Parcelable.Creator<Lossy> {
      override fun createFromParcel(source: Parcel) = Lossy(source.readInt() + 1)

      override fun newArray(size: Int) = arrayOfNulls<Lossy>(size)
    }
  }

  @Test
  fun recreatesEqual() {
    expectThat(Account("name", "type")).recreatesEqual(Account.CREATOR)
    fails { expectThat(Lossy(1)).recreatesEqual(Lossy.CREATOR) }
  }

  @Test
  fun marshallsEquallyTo() {
    expectThat(Intent(Intent.ACTION_VIEW)).marshallsEquallyTo(Intent(Intent.ACTION_VIEW))
    expectThat(Account("name", "type")).marshallsEquallyTo(Account("name", "type"))
    fails { expectThat(Intent(Intent.ACTION_VIEW)).marshallsEquallyTo(Intent(Intent.ACTION_SEND)) }
    fails { expectThat(Account("name", "type")).marshallsEquallyTo(Account("other", "type")) }
  }
}
