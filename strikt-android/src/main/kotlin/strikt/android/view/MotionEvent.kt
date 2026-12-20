package strikt.android.view

import android.view.MotionEvent
import android.view.MotionEvent.PointerCoords
import android.view.MotionEvent.PointerProperties
import strikt.android.internal.assertEquals
import strikt.api.Assertion.Builder

/**
 * Asserts that the event's action is [action].
 *
 * @see MotionEvent.getAction
 */
infix fun Builder<MotionEvent>.hasAction(action: Int): Builder<MotionEvent> = assertEquals("has action %d", action) { it.action }

/**
 * Asserts that the event's action button is [actionButton].
 *
 * @see MotionEvent.getActionButton
 */
infix fun Builder<MotionEvent>.hasActionButton(actionButton: Int): Builder<MotionEvent> =
  assertEquals("has action button %d", actionButton) { it.actionButton }

/**
 * Asserts that the event's button state is [buttonState].
 *
 * @see MotionEvent.getButtonState
 */
infix fun Builder<MotionEvent>.hasButtonState(buttonState: Int): Builder<MotionEvent> =
  assertEquals("has button state %d", buttonState) { it.buttonState }

/**
 * Asserts that the event's device id is [deviceId].
 *
 * @see MotionEvent.getDeviceId
 */
infix fun Builder<MotionEvent>.hasDeviceId(deviceId: Int): Builder<MotionEvent> = assertEquals("has device id %d", deviceId) { it.deviceId }

/**
 * Asserts that the event's down time is [downTime].
 *
 * @see MotionEvent.getDownTime
 */
infix fun Builder<MotionEvent>.hasDownTime(downTime: Long): Builder<MotionEvent> =
  assertEquals("has down time %d", downTime) { it.downTime }

/**
 * Asserts that the event's edge flags is [edgeFlags].
 *
 * @see MotionEvent.getEdgeFlags
 */
infix fun Builder<MotionEvent>.hasEdgeFlags(edgeFlags: Int): Builder<MotionEvent> =
  assertEquals("has edge flags %d", edgeFlags) { it.edgeFlags }

/**
 * Asserts that the event's event time is [eventTime].
 *
 * @see MotionEvent.getEventTime
 */
infix fun Builder<MotionEvent>.hasEventTime(eventTime: Long): Builder<MotionEvent> =
  assertEquals("has event time %d", eventTime) { it.eventTime }

/**
 * Asserts that the event's flags is [flags].
 *
 * @see MotionEvent.getFlags
 */
infix fun Builder<MotionEvent>.hasFlags(flags: Int): Builder<MotionEvent> = assertEquals("has flags %d", flags) { it.flags }

/**
 * Asserts that the event's history size is [historySize].
 *
 * @see MotionEvent.getHistorySize
 */
infix fun Builder<MotionEvent>.hasHistorySize(historySize: Int): Builder<MotionEvent> =
  assertEquals("has history size %d", historySize) { it.historySize }

/**
 * Asserts that the event's meta state is [metaState].
 *
 * @see MotionEvent.getMetaState
 */
infix fun Builder<MotionEvent>.hasMetaState(metaState: Int): Builder<MotionEvent> =
  assertEquals("has meta state %d", metaState) { it.metaState }

/**
 * Asserts that the event's pointer count is [pointerCount].
 *
 * @see MotionEvent.getPointerCount
 */
infix fun Builder<MotionEvent>.hasPointerCount(pointerCount: Int): Builder<MotionEvent> =
  assertEquals("has pointer count %d", pointerCount) { it.pointerCount }

/**
 * Maps this assertion to an assertion on the time of the historical movement
 * at position [pos].
 *
 * @see MotionEvent.getHistoricalEventTime
 */
fun Builder<MotionEvent>.historicalEventTime(pos: Int): Builder<Long> =
  get("historical event time at position $pos") { getHistoricalEventTime(pos) }

/**
 * Maps this assertion to an assertion on the coordinates of the pointer at
 * [pointerIndex] for the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalPointerCoords
 */
fun Builder<MotionEvent>.historicalPointerCoords(
  pointerIndex: Int,
  pos: Int
): Builder<PointerCoords> =
  get("historical pointer coords of pointer $pointerIndex at position $pos") {
    PointerCoords().also { getHistoricalPointerCoords(pointerIndex, pos, it) }
  }

/**
 * Maps this assertion to an assertion on the pressure of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalPressure
 */
fun Builder<MotionEvent>.historicalPressure(pos: Int): Builder<Float> =
  get("historical pressure at position $pos") { getHistoricalPressure(pos) }

/**
 * Maps this assertion to an assertion on the orientation of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalOrientation
 */
fun Builder<MotionEvent>.historicalOrientation(pos: Int): Builder<Float> =
  get("historical orientation at position $pos") { getHistoricalOrientation(pos) }

/**
 * Maps this assertion to an assertion on the size of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalSize
 */
fun Builder<MotionEvent>.historicalSize(pos: Int): Builder<Float> = get("historical size at position $pos") { getHistoricalSize(pos) }

/**
 * Maps this assertion to an assertion on the touch major of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalTouchMajor
 */
fun Builder<MotionEvent>.historicalTouchMajor(pos: Int): Builder<Float> =
  get("historical touch major at position $pos") { getHistoricalTouchMajor(pos) }

/**
 * Maps this assertion to an assertion on the touch minor of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalTouchMinor
 */
fun Builder<MotionEvent>.historicalTouchMinor(pos: Int): Builder<Float> =
  get("historical touch minor at position $pos") { getHistoricalTouchMinor(pos) }

/**
 * Maps this assertion to an assertion on the tool major of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalToolMajor
 */
fun Builder<MotionEvent>.historicalToolMajor(pos: Int): Builder<Float> =
  get("historical tool major at position $pos") { getHistoricalToolMajor(pos) }

/**
 * Maps this assertion to an assertion on the tool minor of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalToolMinor
 */
fun Builder<MotionEvent>.historicalToolMinor(pos: Int): Builder<Float> =
  get("historical tool minor at position $pos") { getHistoricalToolMinor(pos) }

/**
 * Maps this assertion to an assertion on the x of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalX
 */
fun Builder<MotionEvent>.historicalX(pos: Int): Builder<Float> = get("historical x at position $pos") { getHistoricalX(pos) }

/**
 * Maps this assertion to an assertion on the y of the first pointer for
 * the historical movement at position [pos].
 *
 * @see MotionEvent.getHistoricalY
 */
fun Builder<MotionEvent>.historicalY(pos: Int): Builder<Float> = get("historical y at position $pos") { getHistoricalY(pos) }

/**
 * Maps this assertion to an assertion on the coordinates of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getPointerCoords
 */
fun Builder<MotionEvent>.pointerCoords(pointerIndex: Int): Builder<PointerCoords> =
  get("pointer coords of pointer $pointerIndex") {
    PointerCoords().also { getPointerCoords(pointerIndex, it) }
  }

/**
 * Maps this assertion to an assertion on the id of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getPointerId
 */
fun Builder<MotionEvent>.pointerId(pointerIndex: Int): Builder<Int> =
  get("pointer id of pointer $pointerIndex") { getPointerId(pointerIndex) }

/**
 * Maps this assertion to an assertion on the properties of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getPointerProperties
 */
fun Builder<MotionEvent>.pointerProperties(pointerIndex: Int): Builder<PointerProperties> =
  get("pointer properties of pointer $pointerIndex") {
    PointerProperties().also { getPointerProperties(pointerIndex, it) }
  }

/**
 * Maps this assertion to an assertion on the orientation of the first pointer.
 *
 * @see MotionEvent.getOrientation
 */
val Builder<MotionEvent>.orientation: Builder<Float>
  get() = get("orientation") { orientation }

/**
 * Maps this assertion to an assertion on the orientation of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getOrientation
 */
fun Builder<MotionEvent>.orientation(pointerIndex: Int): Builder<Float> =
  get("orientation of pointer $pointerIndex") { getOrientation(pointerIndex) }

/**
 * Maps this assertion to an assertion on the pressure of the first pointer.
 *
 * @see MotionEvent.getPressure
 */
val Builder<MotionEvent>.pressure: Builder<Float>
  get() = get("pressure") { pressure }

/**
 * Maps this assertion to an assertion on the pressure of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getPressure
 */
fun Builder<MotionEvent>.pressure(pointerIndex: Int): Builder<Float> =
  get("pressure of pointer $pointerIndex") { getPressure(pointerIndex) }

/**
 * Maps this assertion to an assertion on the size of the first pointer.
 *
 * @see MotionEvent.getSize
 */
val Builder<MotionEvent>.size: Builder<Float>
  get() = get("size") { size }

/**
 * Maps this assertion to an assertion on the size of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getSize
 */
fun Builder<MotionEvent>.size(pointerIndex: Int): Builder<Float> = get("size of pointer $pointerIndex") { getSize(pointerIndex) }

/**
 * Maps this assertion to an assertion on the tool major of the first pointer.
 *
 * @see MotionEvent.getToolMajor
 */
val Builder<MotionEvent>.toolMajor: Builder<Float>
  get() = get("tool major") { toolMajor }

/**
 * Maps this assertion to an assertion on the tool major of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getToolMajor
 */
fun Builder<MotionEvent>.toolMajor(pointerIndex: Int): Builder<Float> =
  get("tool major of pointer $pointerIndex") { getToolMajor(pointerIndex) }

/**
 * Maps this assertion to an assertion on the tool minor of the first pointer.
 *
 * @see MotionEvent.getToolMinor
 */
val Builder<MotionEvent>.toolMinor: Builder<Float>
  get() = get("tool minor") { toolMinor }

/**
 * Maps this assertion to an assertion on the tool minor of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getToolMinor
 */
fun Builder<MotionEvent>.toolMinor(pointerIndex: Int): Builder<Float> =
  get("tool minor of pointer $pointerIndex") { getToolMinor(pointerIndex) }

/**
 * Maps this assertion to an assertion on the touch major of the first pointer.
 *
 * @see MotionEvent.getTouchMajor
 */
val Builder<MotionEvent>.touchMajor: Builder<Float>
  get() = get("touch major") { touchMajor }

/**
 * Maps this assertion to an assertion on the touch major of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getTouchMajor
 */
fun Builder<MotionEvent>.touchMajor(pointerIndex: Int): Builder<Float> =
  get("touch major of pointer $pointerIndex") { getTouchMajor(pointerIndex) }

/**
 * Maps this assertion to an assertion on the touch minor of the first pointer.
 *
 * @see MotionEvent.getTouchMinor
 */
val Builder<MotionEvent>.touchMinor: Builder<Float>
  get() = get("touch minor") { touchMinor }

/**
 * Maps this assertion to an assertion on the touch minor of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getTouchMinor
 */
fun Builder<MotionEvent>.touchMinor(pointerIndex: Int): Builder<Float> =
  get("touch minor of pointer $pointerIndex") { getTouchMinor(pointerIndex) }

/**
 * Maps this assertion to an assertion on the x of the first pointer.
 *
 * @see MotionEvent.getX
 */
val Builder<MotionEvent>.x: Builder<Float>
  get() = get("x") { x }

/**
 * Maps this assertion to an assertion on the x of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getX
 */
fun Builder<MotionEvent>.x(pointerIndex: Int): Builder<Float> = get("x of pointer $pointerIndex") { getX(pointerIndex) }

/**
 * Maps this assertion to an assertion on the y of the first pointer.
 *
 * @see MotionEvent.getY
 */
val Builder<MotionEvent>.y: Builder<Float>
  get() = get("y") { y }

/**
 * Maps this assertion to an assertion on the y of the pointer at
 * [pointerIndex].
 *
 * @see MotionEvent.getY
 */
fun Builder<MotionEvent>.y(pointerIndex: Int): Builder<Float> = get("y of pointer $pointerIndex") { getY(pointerIndex) }

/**
 * Maps this assertion to an assertion on the raw x of the event.
 *
 * @see MotionEvent.getRawX
 */
val Builder<MotionEvent>.rawX: Builder<Float>
  get() = get("raw x") { rawX }

/**
 * Maps this assertion to an assertion on the raw y of the event.
 *
 * @see MotionEvent.getRawY
 */
val Builder<MotionEvent>.rawY: Builder<Float>
  get() = get("raw y") { rawY }

/**
 * Maps this assertion to an assertion on the x precision of the event.
 *
 * @see MotionEvent.getXPrecision
 */
val Builder<MotionEvent>.xPrecision: Builder<Float>
  get() = get("x precision") { xPrecision }

/**
 * Maps this assertion to an assertion on the y precision of the event.
 *
 * @see MotionEvent.getYPrecision
 */
val Builder<MotionEvent>.yPrecision: Builder<Float>
  get() = get("y precision") { yPrecision }
