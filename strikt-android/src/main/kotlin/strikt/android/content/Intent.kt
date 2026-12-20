package strikt.android.content

import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import strikt.android.internal.assertEquals
import strikt.android.internal.flagNames
import strikt.api.Assertion.Builder
import kotlin.reflect.KClass

/**
 * Asserts that the intent's [component][Intent.getComponent] has the package
 * name [packageName] and the class name [className].
 */
fun <T : Intent> Builder<T>.hasComponent(
  packageName: String,
  className: String
): Builder<T> = hasComponentPackage(packageName).hasComponentClass(className)

/**
 * Asserts that the intent's [component][Intent.getComponent] has the same
 * package name and class name as [component].
 */
infix fun <T : Intent> Builder<T>.hasComponent(component: ComponentName): Builder<T> =
  hasComponent(component.packageName, component.className)

/**
 * Asserts that the class name of the intent's
 * [component][Intent.getComponent] is [className].
 */
infix fun <T : Intent> Builder<T>.hasComponentClass(className: String): Builder<T> =
  assertEquals("has component class %s", className) { it.component?.className }

/**
 * Asserts that the class name of the intent's
 * [component][Intent.getComponent] is the name of [componentClass].
 */
infix fun <T : Intent> Builder<T>.hasComponentClass(componentClass: Class<*>): Builder<T> = hasComponentClass(componentClass.name)

/**
 * Asserts that the class name of the intent's
 * [component][Intent.getComponent] is the name of [componentClass].
 */
infix fun <T : Intent> Builder<T>.hasComponentClass(componentClass: KClass<*>): Builder<T> = hasComponentClass(componentClass.java)

/**
 * Asserts that the package name of the intent's
 * [component][Intent.getComponent] is [packageName].
 */
infix fun <T : Intent> Builder<T>.hasComponentPackage(packageName: String): Builder<T> =
  assertEquals("has component package %s", packageName) { it.component?.packageName }

/**
 * Asserts that the intent is limited to the application package
 * [packageName].
 *
 * @see Intent.getPackage
 */
infix fun <T : Intent> Builder<T>.hasPackage(packageName: String?): Builder<T> =
  assertEquals("has package %s", packageName) { it.`package` }

/**
 * Asserts that the intent's action is [action].
 *
 * @see Intent.getAction
 */
infix fun <T : Intent> Builder<T>.hasAction(action: String?): Builder<T> = assertEquals("has action %s", action) { it.action }

/**
 * Asserts that the intent has no action.
 *
 * @see Intent.getAction
 */
fun <T : Intent> Builder<T>.hasNoAction(): Builder<T> =
  assert("has no action") {
    if (it.action == null) pass(actual = null) else fail(actual = it.action)
  }

/**
 * Asserts that the intent's data is [uri].
 *
 * @see Intent.getData
 */
infix fun <T : Intent> Builder<T>.hasData(uri: Uri?): Builder<T> = assertEquals("has data %s", uri) { it.data }

/**
 * Asserts that the intent's explicit MIME type is [type].
 *
 * @see Intent.getType
 */
infix fun <T : Intent> Builder<T>.hasType(type: String?): Builder<T> = assertEquals("has type %s", type) { it.type }

/**
 * Asserts that all the bits in [flags] are set in the intent's
 * [flags][Intent.getFlags].
 */
infix fun <T : Intent> Builder<T>.hasFlags(flags: Int): Builder<T> =
  assert("has flags %s", flagNames(flags)) {
    if (it.flags and flags == flags) pass(actual = flagNames(it.flags)) else fail(actual = flagNames(it.flags))
  }

/**
 * Asserts that the intent is equal to [intent] for the purposes of intent
 * resolution, i.e. that their action, data, type, identity, class, and
 * categories are the same. Extras are not compared.
 *
 * @see Intent.filterEquals
 */
infix fun <T : Intent> Builder<T>.filtersEquallyTo(intent: Intent?): Builder<T> =
  assertThat("filters equally to %s", intent) { it.filterEquals(intent) }

/**
 * Maps this assertion to an assertion on the intent's extras, which are `null`
 * if the intent has none.
 *
 * @see Intent.getExtras
 * @see strikt.android.os
 */
val <T : Intent> Builder<T>.extras: Builder<Bundle?>
  get() = get("extras") { extras }

/**
 * Maps this assertion to an assertion on the intent's categories, which are
 * `null` if the intent has none.
 *
 * @see Intent.getCategories
 */
val <T : Intent> Builder<T>.categories: Builder<Set<String>?>
  get() = get("categories") { categories }
