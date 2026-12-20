package strikt.android.view

import android.view.InputDevice
import android.view.MotionEvent
import android.view.MotionEvent.PointerCoords
import android.view.MotionEvent.PointerProperties
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import strikt.android.fails
import strikt.api.expectThat
import strikt.assertions.isEqualTo

@RunWith(RobolectricTestRunner::class)
internal class MotionEventAssertions {
  private fun properties(
    id: Int,
    toolType: Int = MotionEvent.TOOL_TYPE_FINGER
  ) = PointerProperties().also {
    it.id = id
    it.toolType = toolType
  }

  private fun coords(
    x: Float,
    y: Float
  ) = PointerCoords().also {
    it.x = x
    it.y = y
    it.pressure = 0.5f
    it.size = 0.25f
    it.orientation = 0.125f
    it.touchMajor = 4f
    it.touchMinor = 3f
    it.toolMajor = 6f
    it.toolMinor = 5f
  }

  /** A two pointer event with one historical movement. */
  private fun event(): MotionEvent =
    MotionEvent
      .obtain(
        // downTime
        100,
        // eventTime
        200,
        MotionEvent.ACTION_MOVE,
        // pointerCount
        2,
        arrayOf(properties(id = 7), properties(id = 8, toolType = MotionEvent.TOOL_TYPE_STYLUS)),
        arrayOf(coords(x = 10f, y = 20f), coords(x = 30f, y = 40f)),
        // metaState
        1,
        // buttonState
        2,
        // xPrecision
        1.5f,
        // yPrecision
        2.5f,
        // deviceId
        3,
        // edgeFlags
        4,
        InputDevice.SOURCE_TOUCHSCREEN,
        // flags
        0
      ).also {
        it.addBatch(300, arrayOf(coords(x = 11f, y = 21f), coords(x = 31f, y = 41f)), 1)
      }

  @Test
  fun `event properties`() {
    expectThat(event())
      .hasAction(MotionEvent.ACTION_MOVE)
      .hasActionButton(0)
      .hasButtonState(2)
      .hasDeviceId(3)
      .hasDownTime(100)
      .hasEdgeFlags(4)
      .hasEventTime(300)
      .hasFlags(0)
      .hasHistorySize(1)
      .hasMetaState(1)
      .hasPointerCount(2)
    fails { expectThat(event()).hasAction(MotionEvent.ACTION_DOWN) }
    fails { expectThat(event()).hasActionButton(1) }
    fails { expectThat(event()).hasButtonState(0) }
    fails { expectThat(event()).hasDeviceId(0) }
    fails { expectThat(event()).hasDownTime(0) }
    fails { expectThat(event()).hasEdgeFlags(0) }
    fails { expectThat(event()).hasEventTime(0) }
    fails { expectThat(event()).hasFlags(1) }
    fails { expectThat(event()).hasHistorySize(0) }
    fails { expectThat(event()).hasMetaState(0) }
    fails { expectThat(event()).hasPointerCount(1) }
  }

  @Test
  fun `values of the first pointer`() {
    expectThat(event()) {
      x.isEqualTo(11f)
      y.isEqualTo(21f)
      rawX.isEqualTo(11f)
      rawY.isEqualTo(21f)
      xPrecision.isEqualTo(1.5f)
      yPrecision.isEqualTo(2.5f)
      pressure.isEqualTo(0.5f)
      size.isEqualTo(0.25f)
      orientation.isEqualTo(0.125f)
      touchMajor.isEqualTo(4f)
      touchMinor.isEqualTo(3f)
      toolMajor.isEqualTo(6f)
      toolMinor.isEqualTo(5f)
    }
    fails { expectThat(event()).x.isEqualTo(10f) }
  }

  @Test
  fun `values of a pointer by index`() {
    expectThat(event()) {
      x(1).isEqualTo(31f)
      y(1).isEqualTo(41f)
      pressure(1).isEqualTo(0.5f)
      size(1).isEqualTo(0.25f)
      orientation(1).isEqualTo(0.125f)
      touchMajor(1).isEqualTo(4f)
      touchMinor(1).isEqualTo(3f)
      toolMajor(1).isEqualTo(6f)
      toolMinor(1).isEqualTo(5f)
      pointerId(0).isEqualTo(7)
      pointerId(1).isEqualTo(8)
    }
    fails { expectThat(event()).x(1).isEqualTo(11f) }
    fails { expectThat(event()).pointerId(1).isEqualTo(7) }
  }

  @Test
  fun `historical values`() {
    expectThat(event()) {
      historicalEventTime(0).isEqualTo(200)
      historicalX(0).isEqualTo(10f)
      historicalY(0).isEqualTo(20f)
      historicalPressure(0).isEqualTo(0.5f)
      historicalSize(0).isEqualTo(0.25f)
      historicalOrientation(0).isEqualTo(0.125f)
      historicalTouchMajor(0).isEqualTo(4f)
      historicalTouchMinor(0).isEqualTo(3f)
      historicalToolMajor(0).isEqualTo(6f)
      historicalToolMinor(0).isEqualTo(5f)
      historicalPointerCoords(1, 0).and {
        x.isEqualTo(30f)
        y.isEqualTo(40f)
      }
    }
    fails { expectThat(event()).historicalX(0).isEqualTo(11f) }
    fails { expectThat(event()).historicalEventTime(0).isEqualTo(300) }
  }

  @Test
  fun pointerCoords() {
    expectThat(event()).pointerCoords(1).and {
      x.isEqualTo(31f)
      y.isEqualTo(41f)
      pressure.isEqualTo(0.5f)
      size.isEqualTo(0.25f)
      orientation.isEqualTo(0.125f)
      touchMajor.isEqualTo(4f)
      touchMinor.isEqualTo(3f)
      toolMajor.isEqualTo(6f)
      toolMinor.isEqualTo(5f)
      axisValue(MotionEvent.AXIS_X).isEqualTo(31f)
      axisValue(MotionEvent.AXIS_PRESSURE).isEqualTo(0.5f)
    }
    fails { expectThat(event()).pointerCoords(1).x.isEqualTo(11f) }
    fails { expectThat(event()).pointerCoords(1).axisValue(MotionEvent.AXIS_Y).isEqualTo(21f) }
  }

  @Test
  fun pointerProperties() {
    expectThat(event()).pointerProperties(1).and {
      hasId(8)
      hasToolType(MotionEvent.TOOL_TYPE_STYLUS)
      isEquivalentTo(properties(id = 8, toolType = MotionEvent.TOOL_TYPE_STYLUS))
    }
    fails { expectThat(event()).pointerProperties(1).hasId(7) }
    fails { expectThat(event()).pointerProperties(1).hasToolType(MotionEvent.TOOL_TYPE_FINGER) }
    fails { expectThat(event()).pointerProperties(1).isEquivalentTo(properties(id = 8)) }
    fails { expectThat(event()).pointerProperties(1).isEquivalentTo(properties(id = 7, toolType = MotionEvent.TOOL_TYPE_STYLUS)) }
  }
}
