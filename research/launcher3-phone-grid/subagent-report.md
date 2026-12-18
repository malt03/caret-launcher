# サブエージェントの報告（原文）

2026-12-18。Web の調査を任せたサブエージェント（general-purpose）の最終報告。依頼は README の「方法」を参照。

---

## Summary
- **Pixel Launcher grid:** Since Android 16 QPR1 (2025), the grid options are named Small / Medium / Large / XL, and Medium is the default. I could not find any source that gives the rows × columns for each size or names Pixel's spec files.
- **AOSP plans:** I found no public plan for better AOSP phone profiles. AOSP Gerrit has nothing on it after April 2026. The gitiles `main` branch stops at March 2025, and Launcher3 work now shows up only in release tags.
- **Forks:** All the forks I checked add phone grids with 6 or 7 rows, either as fixed `numRows` presets or, in Lawnchair, as user-chosen rows and columns.

## 1. Pixel Launcher (closed source)
**What sources say:**
- **Android 16 QPR1 Beta 1 (May 2025):** The labels changed from "5×5 / 4×5" to "Small, Medium, Large, XL", with "the names corresponding to icon size". At a Glance shrank, which "opens up a new row for widgets and icons". No row or column counts were given. https://9to5google.com/2025/05/20/google-pixel-at-a-glance-android-16-shrinks/
- **Stable QPR1 (Sep 3, 2025):** "Your options are: Small, Medium, Large, and XL." https://9to5google.com/2025/09/03/android-16-qpr1-pixel/
- **MakeUseOf (Nov 27, 2026):** "By default, this is set to Medium", and "setting this to Small lets you fit five apps in a row". It gives no row counts. https://www.makeuseof.com/change-these-pixel-launcher-settings/
- **Older defaults:**
  - Pixel 5 era: options were 2×2 to 5×5, default 5×5. https://9to5google.com/2020/10/15/pixel-launcher-grid-size/
  - Android 12: added 4×5, and Android Police reports Google later switched the default to 4×5. https://www.androidpolice.com/2021/02/18/pixel-launcher-gets-a-4x5-grid-size-option-on-android-12/ and https://www.androidpolice.com/google-pixel-7-change-settings/
  - Android 13: 6×5 was tablet-only. https://9to5google.com/2022/06/08/pixel-launcher-tablet-6x5-grid/
- **Android Authority, 2026:** Pixel Launcher has four grid presets, which the author calls restrictive. The article returned 403, so this comes from the search summary only. https://www.androidauthority.com/google-pixel-launcher-missing-features-2026-3686830/
- **Weak third-party evidence:** A Foyer launcher PR (Nov 28, 2026) tries to match Pixel's 4-column "Medium" grid on a Pixel 8 Pro and says "6 full rows fit on screen above the dock". It describes no measurement method, so treat it as one developer's estimate. https://github.com/slopworks-org/foyer/pull/33

**My inference:**
- Medium is probably 4 columns and Small 5 columns.
- The row count may be about 6 on tall phones, but nothing authoritative confirms that.
- I found no APK teardown of Pixel's spec files.

**Code hint that Pixel defines its own phone grids outside AOSP (from commits):**
- AOSP commit `ebc10c9ecc` "OneGrid Grid Option Updates" (fbaron, 2024-09-03, Bug 330900048) adds the machinery: `rowCountSpecsId` / `NumRows` (row count chosen by device pixel size), a grid `title` for the picker, and filtering by `Flags.oneGridSpecs()`.
- Commit `72dc958b9f` (2025-02-07, Bug 395139926) says "XL and large grid icons were showing up with the flag off" and adds a `gridType` attribute: `one_grid` = phone only, `non_one_grid` = tablet only.
- No grid named XL or Large exists in AOSP `device_profiles.xml`. Inference: Pixel's OneGrid grid definitions live in the closed overlay.
- Links: https://android.googlesource.com/platform/packages/apps/Launcher3/+/ebc10c9ecc4795d9fd9c5e0667e72738556d321e and https://android.googlesource.com/platform/packages/apps/Launcher3/+/72dc958b9fe98a178e87980a733f281f6787de07

## 2. Public discussion or plans in AOSP
**AOSP Gerrit:** I queried the REST API at android-review.googlesource.com for project `platform/packages/apps/Launcher3`.
- Searches with `message:OneGrid`, `spec_fallback`, `489141317`, `398279312` and `364711064` returned nothing.
- `message:responsive` after 2026-01-01 returned only 4406255, "fixup! Move widgetPadding to WorkspaceProfile".
- Every change after March 2026 is an outside contribution, such as QSB-at-bottom, crash fixes and drag fixes. None concerns phone grids or specs.

**How the code reaches AOSP:**
- The gitiles `main` branch's latest commit is dated 2025-03-10.
- `bf8daefcc2` "Enforcing Responsive grid in all configurations" (Sunny Goyal, Apr 9 2026, Bug 489141317, "Flag: EXEMPT PURE_REFACTOR") reached AOSP only through a tag. https://android.googlesource.com/platform/packages/apps/Launcher3/+/bf8daefcc2
- Inference: development is internal and bug numbers point to Google's internal tracker, so there is no public discussion to read.

**Tag history I checked:**
- Phone grids are still 3_by_3 / 4_by_4 / 5_by_5 in every tag from android-14.0.0_r1 to android-17.0.0_r2. Android 16 added `fixed_landscape_mode` (7×3 / 8×3 via `spec_col_count_3_row`). android-17.0.0_r1 added `desktop_6_by_5`.
- `spec_fallback_*` files are absent in android-17.0.0_r1 and present in r2.
- The `portrait TODO: remove portrait specs` comment is in r2's `spec_fallback_workspace_cell.xml`.
- No phone `spec_handheld_*` files exist in AOSP other than the `_3_row` fixed-landscape set.

**Issue tracker:** Press reports say users filed requests for 6×5 and 6×6 grids, and a Google reply said they were passed to the product team. I could not open the article (403) or find the issue numbers. https://piunikaweb.com/2024/04/19/google-pixel-launcher-might-offer-more-app-grid-options

**Not found:** any public plan for AOSP phone responsive specs after r2.

## 3. Forks
**Lawnchair** (default branch `16-dev`, active Dec 2026). https://github.com/LawnchairLauncher/lawnchair/blob/16-dev/lawnchair/res/xml/device_profiles.xml
- Its phone grid is `4_by_6` (numRows 6, numColumns 4) on the same Nexus/Stubby display options AOSP uses.
- It has a foldable grid `practical`: 4 columns × 6 rows, `isScalable`, using `spec_handheld_workspace_4x5`, `spec_foldable_*_4x5_unfolded`, and display options named "Pixel (Split Display)…". Those spec files came from commit 10ec24ca9e "restore split configuration" (2025-02-01), which does not say where they came from.
- An older commit is titled "Copy 4x4 and 5x5 device profiles from Pixel Launcher" (2020).
- PR #6583 (merged 2026-06-28) sets defaults to phone 4×6, tablet 6×5, foldable 4×6 folded / 6×6 unfolded. https://github.com/LawnchairLauncher/lawnchair/pull/6583
- Users can also set rows and columns freely: `DeviceProfileOverrides.kt` and `HomeScreenGridPreferences.kt` override `numRows` and `numColumns`.

**LineageOS Trebuchet:**
- The newest branch on both GitHub and review.lineageos.org is `lineage-22.2` (Android 15 QPR2). There is no lineage-23 branch.
- Grids: 2_by_2, 3_by_3, 4_by_5, 5_by_5, 5_by_6, 5_by_7, 6_by_5 (tablet), 6_by_6.
- 5×6, 5×7 and 6×6 reuse the "Large Phone" 406×694 display option and are fixed `numRows`, not specs. They come from "Add 5x6, 5x7 and 6x6 default workspaces" (2020).
- https://github.com/LineageOS/android_packages_apps_Trebuchet/blob/lineage-22.2/res/xml/device_profiles.xml

**crDroid** (`android_packages_apps_Launcher3`, default branch `17.0`):
- Grids: 2_by_2, 3_by_3, 4_by_4, 4_by_5, 4_by_6, 5_by_5, 5_by_6, 5_by_7, 6_by_7 (phone), plus tablet_normal and desktop_6_by_5. All are fixed `numRows` with no spec files.
- 4_by_6 and 6_by_7 were added in Sep 2025.
- Commit 962df11008 "Update grid sizes from Pixel launcher" (Dec 2024) says it is "a minimal import from Pixel launcher". It adds per-grid Folder/Cell/AllApps styles, such as Folder5x6Style with cell 61×79dp.
- crDroid 17.0 has no `spec_fallback_*` files. Inference: it is based on android-17.0.0_r1 or earlier, before the enforcement commit, and its grids would need specs or the fallback after a rebase onto r2.
- https://github.com/crdroidandroid/android_packages_apps_Launcher3/tree/17.0

## 4. `one_grid_specs` and related flags
**Definitions in AOSP `aconfig/launcher.aconfig`** (gitiles main, frozen March 2025):
- `one_grid_specs`: "Defines the new specs for grids based on OneGrid", bug 364711064.
- `one_grid_mounted_mode`: "Support a fixed landscape mode for handheld devices", bug 364711735.
- `one_grid_rotation_handling`: "New landscape approach for the workspace using different rows and columns in landscape and portrait", bug 364711814.

**In android-17.0.0_r2:**
- `one_grid_specs` and `one_grid_mounted_mode` are gone from the aconfig. Inference: they were finalized or cleaned up.
- `one_grid_rotation_handling` is still there.
- New desktop flags appear: `multigrid_workspace_model` (bug 550423268), `flexible_desktop_workspace_spec`, and `orientation_friendly_desktop_grid_spec`.

**What OneGrid means** (from the commits in section 1): grid options with a title, a row count chosen by the screen's pixel size (`NumRows` / `GridSizeSpecs`), and a phone-only `gridType`. In other words, the Small/Medium/Large/XL style of options.

**Not found:** an official public description of OneGrid beyond the flag text and commit messages.
