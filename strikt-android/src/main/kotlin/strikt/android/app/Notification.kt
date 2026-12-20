package strikt.android.app

import android.app.Notification
import android.app.PendingIntent
import android.os.Bundle
import strikt.android.internal.flagNames
import strikt.api.Assertion.Builder

/**
 * Maps this assertion to an assertion on the notification's
 * [extras][Notification.extras].
 *
 * @see strikt.android.os
 */
val <T : Notification> Builder<T>.extras: Builder<Bundle?>
  get() = get("extras") { extras }

/**
 * Maps this assertion to an assertion on the notification's
 * [content intent][Notification.contentIntent].
 */
val <T : Notification> Builder<T>.contentIntent: Builder<PendingIntent?>
  get() = get("content intent") { contentIntent }

/**
 * Maps this assertion to an assertion on the notification's
 * [delete intent][Notification.deleteIntent].
 */
val <T : Notification> Builder<T>.deleteIntent: Builder<PendingIntent?>
  get() = get("delete intent") { deleteIntent }

/**
 * Maps this assertion to an assertion on the notification's
 * [ticker text][Notification.tickerText], as a string.
 */
val <T : Notification> Builder<T>.tickerText: Builder<String?>
  get() = get("ticker text") { tickerText?.toString() }

/**
 * Asserts that all the bits in [flags] are set in the notification's
 * [flags][Notification.flags].
 */
infix fun <T : Notification> Builder<T>.hasFlags(flags: Int): Builder<T> =
  assert("has flags %s", flagNames(flags)) {
    if (it.flags and flags == flags) pass(actual = flagNames(it.flags)) else fail(actual = flagNames(it.flags))
  }

/**
 * Asserts that none of the bits in [flags] are set in the notification's
 * [flags][Notification.flags].
 */
infix fun <T : Notification> Builder<T>.doesNotHaveFlags(flags: Int): Builder<T> =
  assert("does not have flags %s", flagNames(flags)) {
    if (it.flags and flags == 0) pass(actual = flagNames(it.flags)) else fail(actual = flagNames(it.flags))
  }

/**
 * Maps this assertion to an assertion on the action's
 * [title][Notification.Action.title], as a string.
 */
val <T : Notification.Action> Builder<T>.title: Builder<String?>
  get() = get("title") { title?.toString() }
