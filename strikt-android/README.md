---
---

## [Android]({{page.link}})

Extensions for assertions and traversals on types from the Android SDK.
They cover the same ground as the Truth subjects in `androidx.test.ext:truth`.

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
| `strikt.android.view`     | `MotionEvent`, `MotionEvent.PointerCoords`, `PointerProperties` |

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

### Differences from the Truth subjects

* Traversals with no parameters are properties, e.g. `expectThat(intent).extras` or `expectThat(location).speed`.
* Values that can be absent are mapped to nullable types; chain `isNotNull()` to assert on them.
* `Location`, `PersistableBundle` and `PointerProperties` do not implement `equals` (`Location` does from API 31).
  Where the Truth subjects override `isEqualTo`, use `isEquivalentTo` (and `isNotEquivalentTo` for `PersistableBundle`).
* `BundleSubject.parcelableAsType` has no equivalent as it is not needed: `parcelable<Intent>("key")` returns a typed builder.
* Instead of `IntentCorrespondences` and `LocationCorrespondences`, use the assertions in this module with Strikt's
  collection assertions, e.g. `expectThat(locations).any { isNearby(expected, 10f) }`.
* `isNotAt` passes if _either_ the latitude or the longitude differs.
