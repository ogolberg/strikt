package strikt.android

import org.junit.Assert.assertThrows

/**
 * Verifies that the assertions in [block] fail.
 */
internal fun fails(block: () -> Unit): AssertionError = assertThrows(AssertionError::class.java) { block() }
