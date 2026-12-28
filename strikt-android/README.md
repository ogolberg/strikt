---
---

## [Android]({{page.link}})

Extensions for assertions and traversals on types from the Android SDK.
They cover the same ground as the Truth subjects in `androidx.test.ext:truth` and the view matchers in `kotest-assertions-android`.

Add the following to your dependencies:

```kotlin
testImplementation("gg.ole.strikt:strikt-android:{{ site.version }}")
// and / or
androidTestImplementation("gg.ole.strikt:strikt-android:{{ site.version }}")
```

The module is an Android library with a minimum SDK of 26.
The assertions work in instrumented tests and in local tests that use Robolectric.

| Package                   | Subject types                                                  |
|---------------------------|----------------------------------------------------------------|
| `strikt.android.app`      | `Notification`, `Notification.Action`                          |
| `strikt.android.content`  | `Intent`                                                       |
| `strikt.android.location` | `Location`                                                     |
| `strikt.android.os`       | `Bundle`, `PersistableBundle`, `Parcelable`                    |
| `strikt.android.util`     | `SparseBooleanArray`                                           |
| `strikt.android.view`     | `MotionEvent`, `MotionEvent.PointerCoords`, `PointerProperties`, `View` |
| `strikt.android.widget`   | `TextView`                                                     |

```kotlin
expectThat(intent)
  .hasAction(Intent.ACTION_VIEW)
  .hasComponentClass(DetailActivity::class)
  .hasFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
  .extras
  .isNotNull()
  .string("id")
  .isEqualTo("fnord")
```

```kotlin
expectThat(button)
  .isVisible()
  .isEnabled()
  .hasText("Save")
  .hasTextColorResource(R.color.primary)
```

### Differences from the Truth subjects

* Traversals with no parameters are properties, e.g. `expectThat(intent).extras` or `expectThat(location).speed`.
* Values that can be absent are mapped to nullable types; chain `isNotNull()` to assert on them.
* `Location`, `PersistableBundle` and `PointerProperties` do not implement `equals` (`Location` does from API 31).
  Where the Truth subjects override `isEqualTo`, use `isEquivalentTo` (and `isNotEquivalentTo` for `PersistableBundle`).
* `BundleSubject.parcelableAsType` has no equivalent as it is not needed: `parcelable<Intent>("key")` returns a typed builder.
* Instead of `IntentCorrespondences` and `LocationCorrespondences`, use the assertions in this module with Strikt's
  collection assertions, e.g. `expectThat(locations).any { isNearby(expected, 10f) }`.
* `isNotAt` passes if _either_ the latitude or the longitude differs.

### Differences from the Kotest matchers

* The negation of each matcher is an assertion of its own, e.g. `isNotVisible()`, `doesNotHaveText("fnord")` or `hasNoContentDescription()`.
* `hasTextColorResource` (`shouldHaveTextColorId` in Kotest) resolves the color against the theme of the view's context unless it is given a theme.
  Pass `null` as the theme to resolve it against no theme, which is what Kotest does by default.
* `isAllCaps` works on every supported API level, not only from API 28.
* `hasContentDescription` and `hasText` accept any `CharSequence` and compare characters, ignoring styling spans.
* `hasTag` accepts `null`, and there is no `Pair` overload for keyed tags: use `hasTag(key, value)`.
