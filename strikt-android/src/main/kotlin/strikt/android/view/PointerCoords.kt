package strikt.android.view

import android.view.MotionEvent.PointerCoords
import strikt.api.Assertion.Builder

/**
 * Maps this assertion to an assertion on the x of the pointer
 * coordinates.
 *
 * @see PointerCoords.x
 */
val Builder<PointerCoords>.x: Builder<Float>
  get() = get("x") { x }

/**
 * Maps this assertion to an assertion on the y of the pointer
 * coordinates.
 *
 * @see PointerCoords.y
 */
val Builder<PointerCoords>.y: Builder<Float>
  get() = get("y") { y }

/**
 * Maps this assertion to an assertion on the orientation of the pointer
 * coordinates.
 *
 * @see PointerCoords.orientation
 */
val Builder<PointerCoords>.orientation: Builder<Float>
  get() = get("orientation") { orientation }

/**
 * Maps this assertion to an assertion on the pressure of the pointer
 * coordinates.
 *
 * @see PointerCoords.pressure
 */
val Builder<PointerCoords>.pressure: Builder<Float>
  get() = get("pressure") { pressure }

/**
 * Maps this assertion to an assertion on the size of the pointer
 * coordinates.
 *
 * @see PointerCoords.size
 */
val Builder<PointerCoords>.size: Builder<Float>
  get() = get("size") { size }

/**
 * Maps this assertion to an assertion on the tool major of the pointer
 * coordinates.
 *
 * @see PointerCoords.toolMajor
 */
val Builder<PointerCoords>.toolMajor: Builder<Float>
  get() = get("tool major") { toolMajor }

/**
 * Maps this assertion to an assertion on the tool minor of the pointer
 * coordinates.
 *
 * @see PointerCoords.toolMinor
 */
val Builder<PointerCoords>.toolMinor: Builder<Float>
  get() = get("tool minor") { toolMinor }

/**
 * Maps this assertion to an assertion on the touch major of the pointer
 * coordinates.
 *
 * @see PointerCoords.touchMajor
 */
val Builder<PointerCoords>.touchMajor: Builder<Float>
  get() = get("touch major") { touchMajor }

/**
 * Maps this assertion to an assertion on the touch minor of the pointer
 * coordinates.
 *
 * @see PointerCoords.touchMinor
 */
val Builder<PointerCoords>.touchMinor: Builder<Float>
  get() = get("touch minor") { touchMinor }

/**
 * Maps this assertion to an assertion on the value associated with [axis],
 * one of the `MotionEvent.AXIS_*` constants.
 *
 * @see PointerCoords.getAxisValue
 */
fun Builder<PointerCoords>.axisValue(axis: Int): Builder<Float> = get("value of axis $axis") { getAxisValue(axis) }
