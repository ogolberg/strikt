package strikt.android.os

import android.os.PersistableBundle
import strikt.api.Assertion.Builder

/**
 * Asserts that the bundle has the same content as [expected].
 *
 * [PersistableBundle] does not implement `equals`, so
 * [strikt.assertions.isEqualTo] only passes for the same instance. This
 * assertion instead compares the mappings of the two bundles, including those
 * of nested bundles and the elements of array values.
 */
infix fun Builder<PersistableBundle>.isEquivalentTo(expected: PersistableBundle): Builder<PersistableBundle> =
  assert("is equivalent to %s", expected) {
    if (it.toMap() == expected.toMap()) pass(actual = it) else fail(actual = it)
  }

/**
 * Asserts that the content of the bundle differs from that of [expected].
 *
 * [PersistableBundle] does not implement `equals`, so
 * [strikt.assertions.isNotEqualTo] passes for any two distinct instances.
 * This assertion instead compares the mappings of the two bundles, including
 * those of nested bundles and the elements of array values.
 */
infix fun Builder<PersistableBundle>.isNotEquivalentTo(expected: PersistableBundle): Builder<PersistableBundle> =
  assert("is not equivalent to %s", expected) {
    if (it.toMap() != expected.toMap()) pass(actual = it) else fail(actual = it)
  }

/**
 * Maps this assertion to an assertion on the nested [PersistableBundle]
 * associated with [key].
 *
 * @see PersistableBundle.getPersistableBundle
 */
fun Builder<PersistableBundle>.persistableBundle(key: String): Builder<PersistableBundle?> =
  get("persistable bundle value of key \"$key\"") { getPersistableBundle(key) }

/**
 * Converts the bundle to a structure with value semantics: nested bundles
 * become maps and arrays, which use reference equality, become lists.
 */
private fun PersistableBundle.toMap(): Map<String, Any?> =
  keySet().associateWith { key ->
    // the type-safe replacement is not available for PersistableBundle
    @Suppress("DEPRECATION")
    when (val value = get(key)) {
      is PersistableBundle -> value.toMap()
      is BooleanArray -> value.asList()
      is DoubleArray -> value.asList()
      is IntArray -> value.asList()
      is LongArray -> value.asList()
      is Array<*> -> value.asList()
      else -> value
    }
  }
