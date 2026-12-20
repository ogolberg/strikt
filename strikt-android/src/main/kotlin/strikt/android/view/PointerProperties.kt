package strikt.android.view

import android.view.MotionEvent.PointerProperties
import strikt.android.internal.assertEquals
import strikt.api.Assertion.Builder

/**
 * Asserts that the pointer's id is [id].
 *
 * @see PointerProperties.id
 */
infix fun Builder<PointerProperties>.hasId(id: Int): Builder<PointerProperties> = assertEquals("has id %d", id) { it.id }

/**
 * Asserts that the pointer's tool type is [toolType], one of the
 * `MotionEvent.TOOL_TYPE_*` constants.
 *
 * @see PointerProperties.toolType
 */
infix fun Builder<PointerProperties>.hasToolType(toolType: Int): Builder<PointerProperties> =
  assertEquals("has tool type %d", toolType) { it.toolType }

/**
 * Asserts that the pointer has the same id and tool type as [expected].
 */
infix fun Builder<PointerProperties>.isEquivalentTo(expected: PointerProperties): Builder<PointerProperties> =
  assertEquals("has id and tool type %s", expected.id to expected.toolType) { it.id to it.toolType }
