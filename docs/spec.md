# CaretLauncher Specification

## Concept

A text-input-first Android home app (launcher) whose keyboard is always shown. The app name is Caret Launcher (after the "caret", the symbol that marks the input position; only on devices set to Simplified Chinese it is "Caret 桌面". See [research/app-name](../research/app-name/README.md)). The applicationId is `com.malt03.caretlauncher`. This spec and the source write it as CaretLauncher.

- On the home screen, the search field always has focus and the keyboard is shown
- Typed text searches apps incrementally, and Enter launches the top result right away
- When nothing is typed, the apps, widgets and folders the user placed freely are shown

The target environment is minSdk 37 / targetSdk 37.

---

## 1. Search field and keyboard

### 1.1 Always focused

The search field always has focus and the keyboard is shown. Focus is set and the keyboard is shown again at the following times.

| When | Main hook |
|---|---|
| When returning from an app to the home screen | `onResume` |
| When the home button is pressed on the home screen | `onNewIntent` |
| When the window gets focus back, such as after unlocking or after closing the notification shade | `onWindowFocusChanged(true)` |
| When the keyboard is closed while the home screen stays in front | Watching the IME visibility (see [1.4](#14-back-navigation)) |
| When edit mode ends | See [5.4](#54-edit-mode) |
| When the all apps list closes | See [6.6](#66-closing) |

As exceptions, the keyboard is hidden and focus is cleared during the following.

- Edit mode ([5.4](#54-edit-mode))
- While the all apps list is open and the user has not yet tapped the search field ([6.4](#64-open-state))

### 1.2 Clearing the input

- The input is cleared every time the launcher comes back to the front (this includes returning from an app, the home button, and unlocking)
- The input is also cleared when an app is launched. But it is cleared only after the launched app covers the screen (after the launcher is no longer visible), so that the home screen layout does not show partway through the launch
- The input is also cleared on back navigation (see [1.4](#14-back-navigation))

### 1.3 Placement and appearance

- The search field sits right above the keyboard (it follows the IME inset)
- The UI makes it clear that the field has focus
- The text shown when nothing is typed (the hint) is "Search apps", the same as the search box of the Launcher3 all apps list. When one or more apps are chosen for the share buttons ([2.7](#27-text-sharing)), the typed text is used for more than app search, so the hint is "Search" (the translation of Launcher3's `abandoned_search`)
- The result that Enter launches (the first search result) gets a focus outline (see [2.6](#26-keyboard-focus))

### 1.4 Back navigation

The back gesture cannot be fully blocked. It is effectively disabled in the following ways.

1. **The Activity's back handling**
   Consumed with `OnBackPressedCallback`, doing nothing.
2. **The keyboard closing**
   While the keyboard is shown, the keyboard (IME) receives back navigation first and closes itself, so the app cannot stop it. Instead, when the launcher detects that the keyboard was closed while the home screen is in front, it clears the input and shows the keyboard again at once. As a result, back navigation works as "clear the input". If a long-press menu or a folder is open, that is closed too, as with Launcher3's back handling (the long-press menu takes priority, and only one of them is closed at a time). The closing animation may be visible for a moment. When the window changes its size (rotation, folding), the system takes the keyboard away for a moment by itself; that is not the user closing it, and the input stays.
3. **Gesture exclusion rects** (`setSystemGestureExclusionRects`)
   Not used. Only up to 200dp vertically per edge can be excluded, and only for the app's own window, so it has no effect on the keyboard area.

### 1.5 Opening from the app icon

The app has an icon in other launchers' app lists (an `activity-alias` with `MAIN` and `LAUNCHER` on the home screen's activity), so that it can be tried before it is made the default home app, and so that apps that open other apps by their launch intent (`getLaunchIntentForPackage`, such as a store's "Open" button) can open it. The icon opens the same home screen as the home button does. This launcher's own lists (the all apps list and the search) leave the app out, as before.

- When the icon opens the home screen while the app is not the default home app (it does not hold `RoleManager.ROLE_HOME`), a dialog asks "Make Caret Launcher your default home app?", with "Set as default" and "Just try it" and no other text. It asks at the 1st, 3rd, 7th, 15th (and so on, 2^k − 1) of these opens, counted while the app is not the default home app, so that the opens between two asks double and someone trying the app is asked less and less. Closing the dialog any way, or the system's request not making the app the default, counts the same. While the app is the default home app the count starts over, so the first icon open after the user leaves it asks again The wording in each language is in [research/default-home-dialog](../research/default-home-dialog/README.md)
- "Set as default" asks the system for the home role (`RoleManager.createRequestRoleIntent`), which shows the system's own dialog. When the system denies it at once without showing anything (the user chose "Don't ask again" before), the system's "Default home app" settings open instead (`Settings.ACTION_HOME_SETTINGS`)
- "Just try it", back navigation and a tap outside the dialog close it
- While the dialog is open, the search field has no focus and the keyboard is hidden. When it closes, the field gets focus and the keyboard is shown again ([1.1](#11-always-focused)); after "Set as default", that happens when the home screen comes back from the system's dialog or settings
- When the app is already the default home app, the icon only brings the home screen to the front, as the home button does

### 1.6 Asking for a review

The home screen asks for a review once, with Google Play's in-app review (`com.google.android.play:review`), whose card takes the stars and the text over the home screen.

- It asks from the 7th day the app is used as the default home app. A day counts when the home screen is shown on it while the app holds `RoleManager.ROLE_HOME`, so the days another launcher is the default are left out, and the days need not follow each other. The count starts with the first version that has it, also for those who already used the app
- It asks when the user comes back from an app opened from the launcher, not when the home screen is opened to look for something. Google Play takes a moment to answer; if by then something is typed, open or edited, or another app is opened, it asks the next time instead
- Google Play decides whether the card shows (it has a quota) and does not tell the app, so handing it the request counts as having asked, and the launcher does not ask again. When Google Play does not answer (such as when it is not installed), the launcher tries again on another day
- No question comes before the card (such as whether the user likes the app), as Google Play's guidelines do not allow it, and no button opens it
- The library adds no permission: Google Play does the communication, so the app still has no access to the internet. It is under Google's own terms, not an open source license, and NOTICE names them

---

## 2. App search

### 2.1 What is searched

- Only the apps shown in the launcher (`LauncherApps.getActivityList`) are searched
- Only apps in the personal profile are covered. The work profile and Private Space are not supported (see [8. Out of scope](#8-out-of-scope))
- Each app has two kinds of strings to match against
  - The app name (label)
  - Search keywords set by the user (an app can have several. See [4. Editing search keywords](#4-editing-search-keywords))
- App shortcuts, contacts, settings entries, web search, folders and so on are not searched (see [8. Out of scope](#8-out-of-scope)). Handing the typed text to a web search or LLM app is done with the share buttons in [2.7](#27-text-sharing)

### 2.2 Normalization

Both the query and the strings to match against get the same normalization, and then they are compared letter by letter (`search/SearchText.kt`). Which characters users of each app language expect to be the same was asked of every language; see [research/search-equivalents](../research/search-equivalents/README.md).

1. Apostrophe variants (’ ‘ ʼ ʻ ` ´ and the Hebrew geresh) become `'`
2. NFKC normalization (full-width letters and digits become half-width, half-width kana become full-width)
3. Lowercasing (`Locale.ROOT`)
4. Katakana to hiragana (subtract 0x60 from `ァ`(U+30A1) to `ヶ`(U+30F6))
5. Zero-width characters (U+200B, U+200C, U+200D, U+2060, U+FEFF), direction marks and the Arabic tatweel are removed; U+2010, U+2011 and the Hebrew maqaf become `-`; every script's decimal digits become ASCII digits
6. Per-language tables fold forms of one letter into one, on both sides: Greek final sigma, Hebrew final forms, Romanian s and t with a cedilla, `ß` to `ss`, `œ` to `oe`, Russian `ё` to `е`, Arabic forms of alef, yeh, kaf and heh, Assamese ৰ, Bengali khanda ta, Gujarati candra vowels, Marathi ॲ, Gurmukhi vowel letters, Malayalam chillus and au, Tamil ௌ/ஔ written with ள and ஶ, Lao subscript lo, Burmese stacked consonants, Armenian եւ, Amharic letters of the same sound, and 臺 to 台
7. The text is split into letters. A letter keeps the marks the query may leave out:
   - the marks that Unicode's canonical decomposition splits off a letter (accents, voiced kana marks, the nukta, some Hebrew points), the nukta of the other Indic scripts, the Arabic harakat and all Hebrew points. A precomposed character is split only when its decomposition starts with a letter, so vowel signs that decompose into two vowel signs (Bengali ো, Kannada ೋ and so on) stay whole
   - the Greek tonos and the dot that lowercasing gives `İ` are left out on both sides
   - a few letters that do not decompose are their base letter with a mark of their own, so they are found from the letter typed in their place: `ł` from `l`, `đ` and `ð` from `d`, `ı` from `i`, `ə` from `e`, `ø` from `o`, `ڤ` from `ف`, `ґ` from `г`, the Kazakh and Kyrgyz letters ә ғ қ ң ө ұ ү һ from the Russian ones, and small kana from full-size ones
8. Hangul is split into the keys that type it (2-beolsik: a final consonant is the next syllable's initial, compound vowels and finals are two keys), so a syllable being typed is a prefix of the name

A query's letter matches a letter with the same base whose marks include the query's: one way, at any position (`は` finds `ば`, `e` finds `é`, `はあ` finds `ばあ`; `ば` does not find `は`). The name's apostrophes and hyphens may be left out of the query (`mpesa` finds `M-PESA`). An app name or search keyword in katakana matches when typed in hiragana. The readings of kanji are not obtained automatically, so the user covers them by registering hiragana search keywords.

Not handled: transliteration between scripts (a Latin query for a Cyrillic name), Simplified and Traditional Chinese, pinyin, the Vietnamese tone mark's position, a marked query finding an unmarked name, ignoring spaces, and spellings of one letter as two (`dj` for `đ`, `ae` for `ä`).

### 2.3 Sort order

For a query `q`, the strongest match type among an app's strings to match against is that app's match type. The matching is that of [2.2](#22-normalization).

| Match type | Condition |
|---|---|
| Exact match | the string is `q`, with nothing left out (no mark, apostrophe or hyphen) |
| Prefix match | the string starts with `q` |
| Substring match | the string contains `q`, starting at a letter (for Hangul, at a syllable) |

Results are sorted in the following priority (groups).

1. **Exact match**: within the group, by learning score, highest first
2. **Learned**: apps other than exact matches whose learning score for `q` is greater than 0. By score, highest first
3. **Prefix match**
4. **Substring match**

Within groups 3 and 4, results are sorted by app name. App name order is Launcher3's `LabelComparator`, the same as the all apps list ([6.4](#64-open-state)) (names that start with letters, digits and similar characters come first, in the collation order of the device language).

> The learning score uses only records of launches made with exactly the same query as `q`. Records for other queries that start with `q` (for example `sl` when `q` is `s`) are not used.

### 2.4 Launching with Enter

- Enter launches the first result (the IME action is `actionGo`)
- An Enter pressed during composition in a Japanese IME is treated as committing the text, and does not launch anything (the IME's standard behavior)
- When there are no results, or nothing is typed, nothing happens
- Tapping a result also launches it

### 2.5 Search result display

- When there is input, search results are shown in place of the home screen layout area
  - Switching between the home screen and search results has no animation, so that it reacts to input instantly. Launcher3's SearchTransitionController is not brought over
- It looks like the same grid as the Launcher3 app list. Each cell is an icon with the app name below it
  - The number of columns is the same as the home screen grid ([5.1](#51-grid))
  - The home screen layout does not show app names by default ([5.1](#51-grid)), but search results always do
- Results are aligned to the bottom, with the first result in the position closest to the search field (the left end of the bottom row). The second and later results go to the right, and when a row fills up they continue in the row above
- When the search query changes after normalization ([2.2](#22-normalization)), including going from empty to non-empty and back, an open long-press menu closes, because the item it points at may have moved or left the results. A long press still being held is cancelled with it. The check is made where the results are refreshed, not on text input, so every way the query changes is covered. A change that normalizes to the same query does not close the menu. When edit mode clears the query as a drag starts, the drag has already closed the menu. App updates that reorder the results without changing the query leave the menu to the rule for app updates in [5.2](#52-what-can-be-placed)

### 2.6 Keyboard focus

- Items in search results, on the home screen and inside folders can be selected with the arrow keys of a physical keyboard and the like, as in Launcher3. The focus outline looks and moves like Launcher3's (16dp rounded corners, a 2dp double line, colored to match the theme)
- Every time the input changes, the first result (the one Enter launches) gets the outline. Keyboard focus stays in the search field; only the outline is added
  - This matches Pixel Launcher's search. AOSP Launcher3 does not have it (Launcher3 only remembers the first result as the Enter target and shows no outline)
- The arrow keys can move focus out of the search field. The outline follows focus, and Enter launches that item (or opens it, for a folder)
- When a folder is opened with a key, focus moves to the first item in the folder, as in Launcher3, and the arrow keys select items inside the folder. When the folder closes, focus returns to the folder icon. When the folder is opened by touch, the search field keeps focus (and the keyboard stays shown)
- Typing a character while an item has focus moves focus back to the search field, and that character is entered (same as Launcher3)
- While an item has focus, the keyboard is hidden. Back navigation at this time clears the input and returns to the search field, as in [1.4](#14-back-navigation) (if a folder is open, the folder is closed first)

### 2.7 Text sharing

The typed text can be shared to other apps (`ACTION_SEND` with `text/plain`). This is meant for handing it to web search or LLM apps (Gemini, ChatGPT, Claude and so on). The research and discussion are in [Handing the search field's text to other apps](text-handoff-research.md).

- **Share buttons**: the icons of the apps the user chose (up to 3) are lined up at the right end inside the search field, in the order they were chosen. When there is no input (including whitespace only), they are shown with the disabled look (Material's disabled opacity, 38%), and tapping them does nothing. A tap that shares gives haptic feedback (`VIRTUAL_KEY`)
  - Long-pressing a button opens the "Share text" dialog whether or not there is input (see "How to choose" below). Since long press opens it, the buttons have no tooltip. In TalkBack, while there is no input the tap action is removed, and the long-press action is named "Share text"
  - The icon and label are the ones the app gave its share target (the `ResolveInfo` icon and label, the same as the share sheet). The label is used as the button's description and tooltip
  - Tapping shares the typed text (with leading and trailing whitespace removed) to that app. As with launching an app, the input is cleared after the launched app covers the screen ([1.2](#12-clearing-the-input)). It is not recorded for launch learning ([3](#3-learning-from-launches))
  - What the receiving app does is up to the app. LLM apps only put the text in their input box, and the user presses send
  - The behavior of Enter ([2.4](#24-launching-with-enter)) does not change
  - The buttons also appear in search within the all apps list ([6.5](#65-searching-within-the-list))
  - If a chosen app is uninstalled or stops accepting shares, its button is not shown
- **The first button**: a new install starts with the default browser's share target, so that the buttons are seen. It is set once, with the home screen's first app ([5.1](#51-grid)): the browser is found as there (`CATEGORY_APP_BROWSER`), and its first activity that takes the text is used. When the browser takes none, there is no button. A button the user removes does not come back, and an existing install does not get one
- **How to choose**: "Share text" in the long-press menu of an empty area ([5.3](#53-editing-actions-following-launcher3)) opens a dialog
  - The dialog lists the chosen apps. Drag a row's handle to reorder, and × removes one. In TalkBack, the row actions "Move up" and "Move down" reorder
  - "Add" shows the apps that accept shares (the ones that appear in the share sheet, minus those already chosen) in the dialog, in the same grid as the Android share sheet. The tapped app is added to the end. Once 3 are chosen, "Add" can no longer be pressed
    - The look and rules are the share sheet's (AOSP IntentResolver) (see [What we take from IntentResolver](launcher3-porting.md#what-we-take-from-intentresolver) in the Launcher3 porting policy). Up to 5 per row (fewer if they do not fit in the dialog). Each cell is an icon with the app name below it. If the share target's name (the Activity label) differs from the app name, it is shown below in a lighter color (the app name takes 1 line, or up to 2 lines if there is no target name). As in the share sheet, apps that hold the permission to substitute the name and icon (`SUBSTITUTE_SHARE_TARGET_APP_NAME_AND_ICON`) show the share target's name and icon (such as Google's "Save")
    - If the same app has several share targets with the same name, they are merged into one cell with ▼ to the right of the name. Pressing it shows a small dialog, as in the share sheet, with the app's icon and name and the share target names listed below, and the choice is made there
    - The order is by app name (as in the share sheet, the collation order of the device language)
    - The share buttons' descriptions and the rows of "Share text" use the same app name and share target name
    - The OS app picker (`ACTION_PICK_ACTIVITY`, the Settings app's `ActivityPicker`) is not used, because its look is old and has not been updated. The share sheet and the 「アプリケーションを選択」 ("Choose an app") screen launch the chosen app, so they cannot be used just for choosing
  - While the dialog is open, the keyboard is hidden, and when it closes the search field gets focus back
  - When the dialog opens, apps that no longer accept shares are removed from the chosen ones

---

## 3. Learning from launches

### 3.1 What is recorded

When an app is launched from search results, the following pair is recorded.

`(normalized query, app) → (score, lastUpdated)`

- An app is identified by `ComponentName` and `UserHandle`
- Launches from the home screen layout with no input are not recorded

### 3.2 Score (frequency weighted toward recent launches)

Instead of the raw launch count, a score that decays over time is used. Let the half-life be `H`.

- **On launch**: compute `score = score × 0.5^((now − lastUpdated) / H) + 1`, and set `lastUpdated = now`
- **When sorting**: use `score × 0.5^((now − lastUpdated) / H)` as the value at that time

This approach has the following properties.

- Without storing the full launch history, two values per record express both "how often" and "how recently"
- Pairs that have not been used for a while drop in rank naturally
- The initial value of `H` is 14 days, to be tuned through use
- Records whose computed score falls below a set value (for example 0.05) are deleted

---

## 4. Editing search keywords

- Each app can have several search keywords added and removed
- Opening the edit screen gives focus to the field for adding one, and the keyboard comes up. A registered keyword can be removed with the × on its right
- The entry point for editing is "Search keywords" in the app's long-press menu ([5.3](#53-editing-actions-following-launcher3)). It can be opened from anywhere: the home screen, search results, or the all apps list
- There is no settings screen ([8. Out of scope](#8-out-of-scope)). Appearance settings are left to "Wallpaper & style" ([7. Icons and themes](#7-icons-and-themes))
- Registered keywords are matched with the same normalization as [2.2](#22-normalization). A keyword registered in katakana is treated the same as hiragana

---

## 5. Home screen layout (when nothing is typed)

The user can place any apps, widgets and folders. The basics follow the standard settings and interactions of AOSP Launcher3, and only the points written below differ. Parts that affect how it feels bring over Launcher3's implementation ([Launcher3 porting policy](launcher3-porting.md)).

### 5.1 Grid

- The number of columns follows Launcher3's standard grid settings (`grid-option` in `res/xml/device_profiles.xml`). The way it is chosen is also the same as Launcher3's `InvariantDeviceProfile`: among the candidates (`display-option`) that fit the device type (phone, foldable, tablet), the column count of the one closest to the device's width and height is used. For example, a Pixel 6a gets 5 columns. Pixel Launcher uses Google's own settings (4 columns on a Pixel 6a), so the grids do not match
- The sizes are those of Launcher3's responsive grid (Android 17 Launcher3 always uses it), worked out for the window as Launcher3's `DeviceProfileBuilder` does, from its fallback specs (`spec_fallback_*.xml`): the icons are 57dp (the visible part 52dp), the margins at the left and right are about 6.6% of the width each, the space between the columns about 1.25% of the width, the space above the grid 1%, below it 5.5% and between the rows 2% of the height, and the cells take the rest. The search field takes the place of Launcher3's hotseat in this. The all apps list and the search results also have Launcher3's sizes (the icons, their names and the cell height; `spec_fallback_all_apps*.xml`)
  - As in Launcher3, if there are candidates with the same column count as the grid the items were placed on (`DeviceGridState`), the choice is made among them (`DisplayOption.parseWeightedPredefinedDisplayOption`, `filterColumnCount`). Even when the display size or navigation mode changes, the column count is kept where possible (the row count may change)
  - Unlike Launcher3, the name of the chosen grid (`GRID_NAME`) is not remembered; it is decided again from the display every time. There is no setting to choose a grid either. The tablet grid does not scale to fit the screen (`isScalable`)
- App names are not shown by default
  - Turning on "Show app names" in the OS "Wallpaper & style" ([7.3](#73-themed-icons-and-icon-shape)) shows the names below the icons of apps, shortcuts and folders on the home screen, as Launcher3's hide-labels setting (`WORKSPACE_ITEMS_LABEL_HIDDEN`, added in Android 17) does when off. Launcher3 shows them by default; this launcher hides them by default. The setting is saved by the launcher, and the home screen is recreated when it changes
  - The names do not change the row count, the cell size or how far the home screen scrolls: the icon and its name are centered in the same cells. The text size and the space between the icon and the name are Launcher3's (the responsive grid's cell spec), and the look is the same as the names in search results over the wallpaper. When the icon and its name do not fit in the cell, they are made smaller as in Launcher3 (`CellContentDimensions.resizeToFitCellHeight`: the space between them first, then the icon a step at a time, then the text), so all icons get a little smaller; with the names shown, this happens on most devices at the normal font size, and more at a large one
  - A folder's name is shown below its icon in the same way. A folder with no name keeps the space of one, so it lines up with the app icons
  - In an open folder, the apps always show their names, in the folder's text color, as in Launcher3 (the setting applies only to the home screen's cells), and the cells are Launcher3's (`spec_fallback_folder.xml`)
- The area where items can be placed is, like one page of the Launcher3 home screen, from below the status bar to above the hotseat (in this launcher, the search field). It is measured with the keyboard hidden
  - The row count is the largest number of rows for which the responsive grid gives a row pitch (the cell height and the space between two rows) of at least the icon and 12dp above and below it (57dp + 24dp = 81dp). The cells and the spaces between them are then the responsive grid's for that row count, as in Launcher3
  - Launcher3 takes the row count from the grid settings (`numRows`), which gives a phone 5 rows, with cells far taller than the icons when the names are hidden (the default here). This launcher counts the rows instead; it is the only part of choosing the grid that differs from Launcher3. The sizes worked out for that grid differ from Launcher3's only where this section says so: the cell height in the split screen (below) and the all apps list's columns on a two-panel screen ([5.5](#55-two-panel-layout-inner-screen-of-a-foldable))
  - As in Launcher3's `InvariantDeviceProfile`, the column and row counts are determined by the device's displays, not the current window. They are computed from the smallest width and height usable on any built-in display in any orientation (an estimate that excludes the status bar and navigation bar; for a phone in landscape, width and height are swapped; on a two-panel screen ([5.5](#55-two-panel-layout-inner-screen-of-a-foldable)) half the width is counted), so they do not change with screen rotation, folding, split screen or the keyboard
    - The row count looks only at the windows the home screen is shown in: a large screen in every orientation, but a phone (and the outer screen of a foldable) only upright, as the home screen does not rotate there (`RotationHelper`). Upside down, a phone's cutout is at the bottom and its window is smaller (817dp instead of 845dp on a Pixel 10), which would cost a row that is never shown. The column count stays as Launcher3 chooses it, over every orientation
    - The size of the built-in display that is not in use (the outer or inner screen of a foldable, whichever is not being used) is obtained with `DisplayManager.DISPLAY_CATEGORY_BUILT_IN_DISPLAYS` (added in Android 16 QPR2). minSdk was set to 37 to use this (AGP's minSdk cannot be set to 36.1)
    - Built-in displays too small to show the home screen (smaller than Launcher3's smallest setting, 255×400dp, such as the small outer screen of a device that folds vertically) are not counted
    - On large screens, a cutout is counted as being at the top in every orientation. A cutout in a corner can stay on the top edge after rotation, and rotating it with the orientation as Launcher3's estimate does would make the grid change depending on the orientation at launch
  - When the window is smaller than the display (split screen), the cell height is the one the window would have without the split on the same display in the same orientation (`WindowManager.getMaximumWindowMetrics`), and the home screen scrolls vertically. Launcher3 fits the rows in the window and makes the icons smaller, but this launcher already shows what is behind the keyboard by vertical scrolling, so it does the same here. The width follows the window, as in Launcher3, and the icons get smaller in a narrow window (`getIconSmallerThan`)
  - While the keyboard is shown, the visible area is smaller, so the home screen scrolls vertically. It can scroll only down to the lowest row that has items, and the empty rows below that stay hidden behind the keyboard. The area itself does not grow
  - Items outside the area, and items that overlap other items, are deleted at load time, as in Launcher3 (`LoaderCursor.checkItemPlacement`)
  - When the grid changes (a change in display size or navigation mode, or a different display), items are moved to the new grid before loading, as in Launcher3's `GridSizeMigrationLogic`. When the columns are the same and rows increase, the added rows go on top and everything shifts down. Otherwise, items are placed again, packed from the left of the top row in order. Widgets are shrunk to the provider's minimum size (counted in cells of the new grid; 2×2 if the provider is unknown). Items that do not fit would go on a new page in Launcher3, but there is only one page, so they are deleted
    - Known behavior, accepted (2026-12-23): a change that lowers the row count packs the items and shrinks the widgets, and changing the setting back does not restore them. A larger display size does this (one step takes a Pixel 10 from 9 rows to 8), and so do going back from a smaller one and switching from gesture to 3-button navigation. Launcher3 does not move the items at such a change, as its rows are fixed per grid setting, and it keeps a database for each grid. Right after a change, the system may still report the old bar heights, and the rows counted then can be one too few until the app restarts. The measurements and the alternatives are in [research/grid-rows-migration](../research/grid-rows-migration/README.md)
  - After loading, the ids of widgets not on the home screen (such as ones removed by migration or by the placement check) are deleted from the widget host (Launcher3's `removeGhostWidgets`). Widgets in the middle of being added (while a permission or configuration screen is shown) are not deleted
- Screen orientation is the same as Launcher3's `RotationHelper`. On phones, the home screen stays portrait (the device's natural orientation) even with auto-rotate on. On large-screen devices (shortest side 600dp or more) it rotates. The orientation is locked during a drag
- When the home screen can scroll vertically, a scrollbar stays shown at the right edge. Its color and thickness match the all apps list's scrollbar (in place of Launcher3's page indicator)
- The home screen starts with one app in the top-left cell, so that it is seen that apps can be placed there. It is placed once, when the database is created empty (a new install), as Launcher3 places its default layout (`loadDefaultFavoritesIfNecessary`); an app the user removes does not come back. The browser's share button is set at the same time ([2.7](#27-text-sharing)). No app is on every device, so it is the first of these roles that the device has an app for, found by its intent as Launcher3's default layout finds its apps (`AutoInstallsLayout`): the browser (`CATEGORY_APP_BROWSER`), the camera (`STILL_IMAGE_CAMERA`), the phone (`ACTION_DIAL`) and Settings (`ACTION_SETTINGS`, which the CDD requires). The role's default app is used; when there is no default, the one system app among the choices, or the next role. The app's launcher activity is placed

### 5.2 What can be placed

- **Apps**: take 1 cell. The app name is not shown by default ([5.1](#51-grid))
- **App shortcuts**: placed from the app's long-press menu ([5.3](#53-editing-actions-following-launcher3)). They take 1 cell and carry the app's badge in the corner of the icon (as in Launcher3). The name is not shown by default ([5.1](#51-grid)). Tapping launches it. While placed, it is pinned with the system, and removing it unpins it. Shortcuts that disappear on the app's side are also removed from the home screen
- **Widgets**: take several cells. Shown with `AppWidgetHost`, and the size when added and resizing follow Launcher3. Scrolling inside widgets is not considered
  - Widgets are added from "Widgets" in the long-press menu of an empty area. This opens the same widget picker as Launcher3 (Android 17) (the Compose version, `WidgetPickerActivity`). The left side shows lists of suggestions, apps and categories (such as conversations) with search, the right side shows a preview of the selection, and tapping the preview shows "Add", which places it on the home screen (the picker closes). Long-pressing the preview and dragging closes the picker and moves to the home screen, as in Launcher3, and places it in the cell where the finger is lifted (other items are pushed aside; dropping on "Cancel" in the position of the trash stops it). For shortcuts in the list (an app's shortcut creation screen, `ACTION_CREATE_SHORTCUT`), placing them with "Add" or by drag opens that app's creation screen, as in Launcher3, and places the shortcut it creates (nothing is placed if the user backs out of the creation screen). The position is the first empty cell for "Add", or the dropped cell for a drag. If that cell is taken by the time the creation screen returns, it goes in the first empty cell (Launcher3 makes a folder when dropped on an icon, but CaretLauncher does not). Pin requests from other apps are not supported yet
  - When adding, if the launcher lacks permission to create widgets, the OS confirmation screen (`ACTION_APPWIDGET_BIND`) is shown (Launcher3 holds the permission as a system app, so it does not show this). So that the confirmation or configuration screen is not lost in the switch to the home screen when the picker closes, the add process starts after the home screen is back in front. Widgets with a configuration screen are added through it, as in Launcher3 (widgets that declare the configuration can be skipped do not go through it). If the user backs out partway, the widget is not added
    - Even if the home screen is recreated while the confirmation or configuration screen is shown (an orientation or theme change, for example), the in-progress state is saved, as in Launcher3, and continues on return
  - The position for "Add" is the first empty cell on the home screen, the same as apps added from a menu. For a drag, it is the dropped cell, as in Launcher3 (other items are pushed aside, and if there is not enough room the widget is shrunk down to the minimum size it declares). The size is determined as in Launcher3, by dividing the size the widget declares by the home screen cell size (`LauncherAppWidgetProviderInfo.initSpans`). The position and size are decided when "Add" is pressed in the picker (when dropped, for a drag), and are still used after returning from the confirmation or configuration screen (if that cell has been taken in the meantime, the first empty cell at that time). If there is no room, "No room on this home screen" is shown and the widget is not added (Launcher3 adds a page)
  - Widgets get the same padding around them as in Launcher3: 6dp less the space between the cells, where that space is narrower than 6dp
  - Long-pressing shows a menu and a resize frame, as in Launcher3 (Android 17). The menu has "Remove", and "Settings" for widgets that can be reconfigured (opens the widget's configuration screen). Moving without lifting the finger closes the menu and frame and switches to a drag, so it can be moved. On switching to a drag, as in Launcher3, it shrinks to its size on the home screen as shrunk during editing, minus 5% of its original size (so it fits inside the drop target's outline; not smaller than 70dp in either direction). Dropping on Remove takes it off the home screen
  - The resize frame is the same as Launcher3's Compose version (`AppWidgetResizeFrameCompose`). Dragging the round handles at the middle of the frame's four sides changes the size by whole cells (from a corner, both directions at once). Tapping a handle shows "＋／−" buttons that make it one cell bigger or smaller (an Android 17 change so that it can be operated with single-finger taps alone). Other items are pushed aside, as in Launcher3. The size range comes from the minimum and maximum sizes the widget declares (`LauncherAppWidgetProviderInfo.initSpans`), and the widget is told every time its size changes
  - The resize frame appears on long press, after a drop, and right after adding (same as Launcher3). Tapping outside the frame closes it (and the menu too, if shown). When the home screen scrolls or moves with the keyboard, the frame follows the widget
  - Widgets whose provider app is gone are deleted at load time
- **Unavailable items**: shown in gray, as in Launcher3. A shortcut disabled by the app that created it shows a message on tap that it cannot be used. For apps that are suspended or restricted, tapping shows the system's explanation (the same in search results). When shortcuts cannot be queried, the item keeps showing with the remembered icon or a default icon
- **When an app is gone** (same as Launcher3): uninstalled apps are removed from the home screen and folders. When an app on an SD card is temporarily unavailable, it stays with its remembered icon in gray, and tapping shows a message that it cannot be used (it returns when it becomes available). When an app's launch activity changes (such as a switch to an alternate icon), the item is moved to that app's current launch activity and kept
  - On app add, update, removal or suspension, shortcut changes, and icon updates, only the changed items are updated, as in Launcher3. The whole home screen is not rebuilt, so unrelated drags and open folders stay as they are (a drag is canceled only when the item being dragged, or the contents of the folder it was dragged from, disappear). The long-press menu closes, as in Launcher3's `dismissInvalidPopup`, when its item disappears, or when anything is updated while a folder or widget menu (items without shortcuts) is open. The whole screen is rebuilt only for icon theme or shape changes, and for changes during loading
- **When there is no room**: if there is no empty cell when adding with "＋" in the long-press menu or when dropping, "No room on this home screen" is shown and nothing is placed, as in Launcher3 (Launcher3 adds a page for "＋", but the home screen has one page, so it only shows the message). Making a folder by dropping onto an app, and putting items into a folder, still work
- **Folders**:
  - They can be named, as in Launcher3. The bottom row of an open folder has the name field. While the name is empty, it shows "Edit Name" faintly. Tapping it (or moving the focus to it with the arrow keys) edits the name in place, with the whole name selected
    - While the name is being edited, the keyboard types into it, and typing does not close the folder or search. Pressing the keyboard's done key, the back button, touching outside the field, or closing the folder ends the editing and saves the name (an empty name clears it). The keyboard then goes back to the search field, as the folder stays open
    - The back gesture (gesture navigation), as in Launcher3, also saves the name and then closes the folder: its touch at the screen's edge ends the editing as a touch outside the field, and the gesture itself then closes the folder as back does ([1.4](#14-back-navigation))
    - Names are suggested as in Launcher3 (AOSP's `FolderNameProvider`): the app's name when everything inside is from the same app (an app and its shortcuts). When a folder that has never had a name is made or gets an item and there is such a suggestion, it becomes the name. Starting to edit an empty name fills in the suggestion, selected, and the keyboard gets the other suggestions. The "Work" suggestion for a folder of work apps does not occur, since work profiles are not supported ([8](#8-out-of-scope))
    - The name is kept across restarts. The folder icon's name below it follows "Show app names" ([5.1](#51-grid)); TalkBack reads it, or "Unnamed folder" for a folder with no name, as in Launcher3
  - The icon is a preview of the apps inside (as in Launcher3)
  - Tapping opens the contents. Apps inside show their names, whether or not the home screen does ([5.1](#51-grid))
  - The open folder is placed as in Launcher3: centered on its icon, kept inside the home screen's grid area (Launcher3's folder bounding box, the page's cells), and centered on the screen on a phone when it nearly fills the width. Here the grid area is the part of the home screen seen above the search field, inside the grid's padding (the padding below the grid leaves the same gap above the search field as Launcher3 leaves above the hotseat)
  - The folder's rows, columns and pages are Launcher3's and do not change with the keyboard. When the folder does not fit in that area above the keyboard, the whole folder (cells, padding and name row) is scaled down evenly until it fits, and is not scrolled. It opens from the icon and closes back to it with Launcher3's animation, growing to that scale as it opens. Taps, drags, reordering and page turns work as usual in a scaled folder. A Pixel 10 has room for four rows above the keyboard without scaling; on a foldable's inner screen and on a tablet in landscape, a full folder is scaled down (to about 0.9 on a Pixel Tablet)
  - The contents are split into pages, as in Launcher3. One page is the columns × rows of a Launcher3 folder (`FolderGridOrganizer`), and what does not fit goes on the next page. Swiping left and right turns pages, and the bottom row of the folder shows a page indicator (dots) and left and right arrows next to the name field (tapping an arrow also turns the page)
  - The folder icon's preview is made from the items on the first page, as in Launcher3. Closing the folder while a second or later page is open makes that page's items slide out sideways on the icon and get replaced by the first page's items (same as Launcher3)
  - Notification dots appear on items on any page, as in Launcher3, and the folder icon's dot is decided by the contents of all pages
  - Going past the edge of a page with the arrow keys turns to the next page and moves focus to that item (Launcher3's `PagedView`). Focus moves only inside the folder and does not go to home screen items behind it
  - The first time a folder with several pages is opened, the indicator's entrance animation plays once, as in Launcher3 (Launcher3 remembers this, but this launcher forgets it when the app restarts)
  - It closes on touching outside, back navigation, or typing (except into its name field). When an app inside is launched, it stays open, as in Launcher3, and closes when the launcher is hidden. Dragging an item inside does not close it ([5.3](#53-editing-actions-following-launcher3))
  - Folders themselves are not searched

### 5.3 Editing actions (following Launcher3)

- **Long-pressing an app** (the same on the home screen and in search results):
  - A menu appears in place
  - Moving a set distance without lifting the finger closes the menu and switches to a drag (the same as Pixel Launcher)
  - The menu items are "Search keywords" and "App info", followed by that app's shortcuts (up to 4, as in Launcher3). Tapping a shortcut launches it
    - Items take one line, as in Launcher3, and what does not fit is truncated at the end. "Search keywords" is a noun without "Edit …", and in languages where it still does not fit, the short form is used (「Keywords」 in English, 「キーワード」 in Japanese), the same as the long and short labels of Launcher3's app shortcuts (`DeepShortcutView`). The screen reader still reads the long form
  - Shortcuts can be long-pressed and dragged to the home screen or into a folder. Pressing the "+" at the right end of the row places it in the first empty cell on the home screen (when pressed from search results, the input is cleared and the home screen is shown; when pressed from the all apps list, the list closes with its animation first and then the item is placed, as in Launcher3, so the placed icon is seen bouncing)
  - The long-press menu of a shortcut placed on the home screen or in a folder has only "App info"
  - The menu's look, position, opening and closing match Launcher3's long-press menu. It is kept within the area above the keyboard so that it does not overlap the keyboard
- **Dragging from search results**: when the drag starts, the input is cleared and the display switches to the home screen layout. The item can be placed on the home screen as is (the equivalent of dragging from the app list in Launcher3)
- **Long-pressing a folder**: a menu appears in place, and moving without lifting the finger closes the menu and switches to a drag (same as Launcher3). The only menu item is "Remove", which takes the folder and its contents off the home screen
- **Dragging inside a folder** (same as Launcher3):
  - Long-pressing and moving an item inside an open folder keeps the folder open. The home screen behind it enters edit mode ([5.4](#54-edit-mode))
  - Moving over the folder makes other items move out of the way so the gap moves (after a 250ms pause), and the item is placed where it is released. The order is saved
  - When there are several pages, bringing the icon's center close to the left or right edge of the folder (within 45% of a cell's width) shifts the page slightly to reveal the next page (a hint), and holding it there for 500ms turns to the next page. Once the page turn finishes (750ms and 150ms for the page turn), reordering continues on that page, so items can be placed across pages
  - Moving it out of the folder closes the folder after 400ms, and it can then be placed on the home screen. Coming back cancels the close
  - When released where it cannot be dropped (including a cancel), it goes back to its original position in the folder
  - Holding a home screen item, an app from search results or the all apps list, or a shortcut from a long-press menu over a folder icon on the home screen opens the folder after 800ms, and the item can be placed anywhere inside. The folder opens at the last page that has room. Moving out of the open folder closes it
- **Long-pressing a widget**: shows the menu and resize frame, and moving the finger switches to a drag ([5.2](#52-what-can-be-placed))
- **Remove and uninstall**: during a drag, dropping on "Remove" at the top takes the item off the home screen, and dropping on "Uninstall" uninstalls it. While dragging something not yet on the home screen (an app from search results, a shortcut from a menu), "Remove" becomes "Cancel". Uninstall is not shown for shortcuts, widgets or system apps. It is also not shown for apps of a user whose device admin forbids controlling or uninstalling apps (`DISALLOW_APPS_CONTROL`, `DISALLOW_UNINSTALL_APPS`) (same as Launcher3's `SecondaryDropTarget`)
- **Creating and dissolving folders**: dropping an app or shortcut onto another app or shortcut makes a folder. When a folder is down to one item, the folder is dissolved
- **Long-pressing an empty area**: shows a menu (Launcher3's `WorkspaceTouchListener` and `WorkspaceLongPressOptions`). The items are as follows, in the same order as Launcher3 (there is no "Home settings"; "Share text" is in its position). As in Launcher3, the menu closes when the launcher is hidden (in this launcher, `onStop`). Dialog-style screens (such as choosing the wallpaper app) do not hide the launcher, so the menu stays during them (the same in Launcher3)
  - "Wallpaper & style": opens the OS "Wallpaper & style" ([7. Icons and themes](#7-icons-and-themes)). As in Launcher3, it opens `ACTION_SET_WALLPAPER`. The setting that decides which app opens (`wallpaper_picker_package`) is filled in by the device on Pixel, but it is empty for this launcher, so if several apps can handle it, a chooser appears
  - "Widgets": adds a widget ([5.2](#52-what-can-be-placed))
  - "Share text": opens the dialog that chooses the apps for the share buttons ([2.7](#27-text-sharing)). In the position of Launcher3's "Home settings"
  - "Notification dots": shown only while notification access is not granted. Replaces "Notification dots" in Launcher3's "Home settings" ([7.5](#75-notification-dots)). Pressing it closes the menu and shows a dialog
  - "Apps list": opens [6. All apps list](#6-all-apps-list) with the usual animation ([6.3](#63-helping-users-discover-it)). On two panels ([5.5](#55-two-panel-layout-inner-screen-of-a-foldable)) the list is always shown, so this item is absent

### 5.4 Edit mode

While editing, the keyboard is hidden so the whole screen can be used for editing.

- **Starts**: when a drag starts, when a widget's resize frame appears, when adding from the widget list
- **Ends**: on drop, on tapping outside the frame while resizing, on back navigation, on pressing the home button, and when another screen comes to the front and the launcher pauses (the drag is canceled, as in Launcher3's `onPause`)
- **After it ends**: focus goes back to the search field and the keyboard is shown
- **Appearance**: the same as Launcher3 while editing (SpringLoadedState). The only difference is that there is just one home screen (scrolling vertically)
  - When editing starts, the layout immediately takes its size with the keyboard hidden (the whole area where items can be placed), without waiting for the keyboard to finish hiding
  - An open folder stays where it is, as in Launcher3, and only the home screen behind it shrinks. With the keyboard hidden, a folder that opens during a drag has more room and may not be scaled down ([5.2](#52-what-can-be-placed)). When editing ends and the keyboard comes back, the folder is placed and scaled again to fit above the search field, as when it opens
  - The home screen (the visible area) is scaled down to fit between below the Remove and Uninstall buttons at the top and 76dp above the search field. At least 48dp is left on each side (the width at which Launcher3 shows the neighboring pages). The scale-down takes 150ms with the ZOOM_OUT motion
  - The scaled-down home screen gets a rounded background (35% of the accent color), and a 2dp outline while a drag is over it
  - The wallpaper is darkened with Launcher3's drag scrim (20% of system_neutral1_900, 150ms linear)
  - The wallpaper is blurred by the amount of a 15% depth, as in Launcher3 (the same mechanism as the all apps list blur)
  - While the resize frame is shown, the keyboard is only hidden; the home screen is not scaled down and gets no background (in Launcher3 too, the resize frame does not enter SpringLoadedState). When the frame appears after a drop, it goes straight to the frame without showing the keyboard
- **Back navigation**: back navigation in edit mode only ends edit mode. The input clearing in [1.4](#14-back-navigation) is not done
- **Keyboard watching**: in edit mode, the keyboard is not shown again when it closes

### 5.5 Two-panel layout (inner screen of a foldable)

As in Launcher3, on a device with both a phone-sized display and a large-screen display (shortest side 600dp or more) (`TYPE_MULTI_DISPLAY`), the large-screen window is split into left and right panels (`DeviceProfile.isTwoPanels`). Launcher3 shows two pages side by side, but this launcher's home screen has one page, so the left is the all apps list and the right is the home screen. Large-screen-only devices (tablets) do not use two panels.

- The split is at the middle of the screen (same as Launcher3). The fold position (`FoldingFeature`) is not looked at
- The right panel is the home screen from [5.1](#51-grid). The grid is the same as on the outer screen, so the layout does not change when folding or unfolding
- The left panel is the all apps list (the sort order and display from [6.4](#64-open-state)), always shown. It looks like the sheet of Launcher3's large-screen all apps list (only the top corners are rounded, it extends to the bottom of the screen, and continues behind the search field and keyboard; the color is the same as the all apps list sheet). It has no handle, since there is no pull gesture (the space for it is kept). The list is cut off above the search field. Launcher3 lays its all apps list across both panels with the columns of both; this list is the left panel, so it has the columns of one (as many as the home screen)
- The Remove and Uninstall buttons during a drag appear above the right panel (the home screen)
- The search field spans the full width of the screen, right above the keyboard ([1.3](#13-placement-and-appearance)). Both panels end above it
- When there is input, search results are shown in place of the all apps list on the left (bottom-aligned as in [2.5](#25-search-result-display), with the first result closest to the search field). The home screen stays shown on the right
- There are no gestures to open or close the all apps list ([6.1](#61-opening), [6.6](#66-closing))
- An icon can be long-pressed in the list or search results on the left and dragged to the home screen on the right (unlike [6.4](#64-open-state), the list does not close)
- When folding, unfolding, entering split screen and so on changes whether two panels are used, the home screen switches in place, as Launcher3's does. The text in the search field and the home screen's scroll position stay (a search in the open all apps list goes on in the left panel); an open folder or menu closes. The text is still cleared if the launcher goes to the background on the way, as when folding turns the screen off ([1.2](#12-clearing-the-input))

### 5.6 Swipe down for the notification shade

As in Pixel Launcher (Launcher3 Quickstep's `StatusBarTouchController`), swiping down from anywhere on the home screen opens the notification shade.

- It counts as a swipe down when the vertical movement exceeds the touch slop and is larger than the horizontal movement. If the touch first moves past the touch slop horizontally, that touch does not open it
- Launcher3 hands the rest of the touch to System UI so the shade follows the finger, but that path (`SystemUiProxy`) is only available to the launcher that provides the recents screen. This launcher calls `StatusBarManager.expandNotificationsPanel` (the `EXPAND_STATUS_BAR` permission) as soon as it counts the touch as a swipe down, and the shade opens with its own animation. It does not follow the finger
- Since it does not follow the finger, the device vibrates as it opens (specific to this launcher; Launcher3's swipe down has no vibration). The vibration is the one Launcher3 plays when a swipe crosses its threshold (`MSDLToken.SWIPE_THRESHOLD_INDICATOR`, the same as the swipe that opens the all apps list)
- Since it overlaps with the home screen's vertical scrolling, it opens only when the home screen is scrolled all the way to the top. When scrolled down, the home screen scrolls back up as before
- It opens only in what corresponds to Launcher3's NORMAL state. It does not open while editing ([5.4](#54-edit-mode)), when there is input, or while the all apps list is shown
- When a folder or long-press menu is open, it receives the touch first, as in Launcher3, and touching outside closes it (that touch does not open the shade). A swipe down from inside an open folder opens it, as in Launcher3. It does not open while a widget's resize frame is shown
- On two panels ([5.5](#55-two-panel-layout-inner-screen-of-a-foldable)), a swipe that starts in the all apps list on the left does not open it (the list scrolls)
- A swipe that starts on the navigation bar does not open it (same as Launcher3)

---

## 6. All apps list

On a two-panel screen ([5.5](#55-two-panel-layout-inner-screen-of-a-foldable)), the all apps list is always shown in the left panel. The gestures for opening and closing and the presentation in this chapter are for all other screens.

To the user, it should look as if the all apps list is normally hidden below the keyboard and appears when the search field is pulled up along with it.

### 6.1 Opening

- Swipe up on the search field
- With the home screen layout scrolled all the way to the bottom, swipe up further
  - If the layout fits on the screen and does not scroll, swiping up from anywhere on the home screen opens it
  - Just arriving at the bottom by inertial scrolling (a fling) does not open it. It opens only when pulled with the finger
- A swipe that starts on the keyboard cannot be caught, because the keyboard is a separate window

### 6.2 Open and close feel

- Up to the threshold, the finger's movement meets resistance and moves things only a little (a feeling of being caught)
- The moment it crosses the threshold, a haptic plays, the search field pops up, and it switches to following the finger
- If the finger is lifted before the threshold, it springs back to its original position
- If the finger is lifted after crossing the threshold, it animates to the top and opens
- The keyboard is hidden at the same moment the field pops up past the threshold
- Closing ([6.6](#66-closing)) feels the same. Only the direction is downward; the resistance up to the threshold, the haptic at the threshold, and the spring back when released before it are the same
- When it returns to the original state (when released before the threshold, or when a close is pulled back to stay open), nothing changes, as in Launcher3. The typed text, focus and keyboard stay as they are
- Touching during the open or close animation grabs the sheet where it is, as in Launcher3, and it follows the finger. On release it opens or closes by the same rules. A tap does not leave it stopped partway either

### 6.3 Helping users discover it

The pull-up gesture is not shown anywhere on the screen. Instead, opening it from "Apps list" in the long-press menu of an empty area ([5.3](#53-editing-actions-following-launcher3)) also uses the usual animation. Showing the search field rising and the list coming out lets the user discover that "there is a list below the keyboard, and pulling up brings it out". As in Launcher3, a tap haptic (`TAP_HIGH_EMPHASIS`) plays as it starts to open in this case.

### 6.4 Open state

- The search field sticks to the top edge of the screen, and right below it is a sheet with a handle that contains the all apps list (the bottom sheet of Launcher3's `allAppsSheetForHandheld`; the same look as Pixel Launcher)
- The top edge of the sheet is always right below the search field. It rises as the search field moves from above the keyboard to the top of the screen, so the sheet looks as if it comes out from behind the keyboard where it was hidden (in Launcher3 and Pixel Launcher it comes up from the bottom of the screen, but this matches this launcher's "list hidden below the keyboard" structure)
- As it opens, the background (wallpaper and home screen) is blurred. The blur is the same as Launcher3's depth, up to 30dp at the bottom sheet's depth. The home screen shrinks to 0.97×. The blur grows gradually with the finger's movement. The sheet is translucent over the blur (the same color as Pixel Launcher; light in the light theme, dark in the dark theme). When the device does not support window blur, an opaque color is used, as in Launcher3 (system_accent2_200, or 800 in the dark theme), with no blur
- Focus is cleared and the keyboard is not shown (the keyboard watching in [1.4](#14-back-navigation) also stops)
- **Sort order**: by app name (the same as Launcher3's `AlphabeticalAppsList`). Moving the scrollbar thumb shows a bubble with the section heading, A to Z for letters and あ・か・さ… (the kana rows a, ka, sa…) for kana, and jumps to that heading. No heading rows are shown in the list (same as Launcher3)
- **Display**: each app's icon and app name. As in Launcher3, themed icons and the chosen shape apply only to icons on the home screen and in folders; icons in the list and search results are the regular icons in the OS shape (the same in Pixel Launcher)
- **Long press**: the same as [5.3](#53-editing-actions-following-launcher3). A menu appears, and moving a set distance switches to a drag. When the drag starts, the list closes and the display switches to the home screen layout

### 6.5 Searching within the list

- Tapping the search field gives it focus, brings up the keyboard, and starts searching within the list
- The sort order and launching with Enter are the same as [2.3](#23-sort-order) and [2.4](#24-launching-with-enter). Learning is also recorded, as in [3](#3-learning-from-launches)
- Results are lined up top-aligned from right below the field. The first result comes in the position closest to the field
- Switching between the list and search results has no animation (for the same reason as [2.5](#25-search-result-display))
- Back navigation behaves normally. The first press while the keyboard is shown only closes the keyboard, keeps the input, and shows the filtered list without focus. The second closes the list ([6.6](#66-closing))
- While searching within the list, the keyboard watching in [1.4](#14-back-navigation) (clearing the input and showing the keyboard again when it closes) is not done

### 6.6 Closing

- The OS back navigation (when the keyboard is shown, the first closes the keyboard and the second closes the list)
- Swipe down on the search field
- With the list scrolled all the way to the top, swipe down further. When searching within the list, with the search results scrolled all the way to the top (Launcher3's `getActiveRecyclerView`)
- The home button
- On closing, the input is cleared, the search field goes back right above the keyboard, and it gets focus with the keyboard shown
- When an app was launched from the list, the list is closed when the user comes back to the home screen

---

## 7. Icons and themes

Appearance settings are left to the OS as much as possible, and the launcher keeps no settings of its own.

### 7.1 Wallpaper

- Choosing the wallpaper is left to the OS "Wallpaper & style"
- The launcher only makes its background transparent to show the wallpaper (enable `windowShowWallpaper` in the theme)
- It can be opened from "Wallpaper & style" in the long-press menu of an empty area ([5.3](#53-editing-actions-following-launcher3))

### 7.2 Theme colors

- How colors are decided (automatically from the wallpaper, or by choosing a basic color) is left to the OS settings
- Text shown over the wallpaper (app names in search results) and the status bar and navigation bar icons are decided by the wallpaper's color hints, as in Launcher3 (`WallpaperColorHints`, `Themes.getActivityThemeRes`). On wallpapers that suit dark text, the text is black (no shadow); otherwise it is white with a shadow. It is not decided by whether light mode is on. When the wallpaper changes and its hints change, the launcher's screen is recreated
- The launcher's own UI follows the system's dynamic color
  - Covers: the search field, result highlighting, menus and so on

### 7.3 Themed icons and icon shape

- Turning them on or off and choosing the shape are done in the OS "Wallpaper & style"
- For this, the launcher exposes a ContentProvider shaped like AOSP Launcher3's (details in the implementation notes in the Appendix)
  - **Themed icons**: when on, icons on the home screen and in folders show the monochrome icon the app provides (`AdaptiveIconDrawable.getMonochrome()`), tinted with the system palette. They are not applied in search results or the all apps list ([6.4](#64-open-state)). Off by default, as in Launcher3
  - **Apps without a monochrome icon**: when themed icons are on, a monochrome icon is generated automatically and tinted the same way (the same behavior as Pixel Launcher)
  - **Icon shape**: icons on the home screen and in folders are clipped to the chosen shape. It applies to both themed and regular icons. The default is a circle
  - **App names** ("Show app names"): shows the names of the home screen's items ([5.1](#51-grid)). Off by default (Launcher3 shows them)
- **Custom icons** (Pixel's AI-made icons) are not supported. "Wallpaper & style" on Pixel offers them whatever the home app is, so when they are applied, a toast says that they only work with Pixel Launcher (details in the Appendix)
- **Implementation baseline**: icon generation and display follow the AOSP Launcher3 implementation at the baseline tag ([Launcher3 porting policy](launcher3-porting.md))
  - Covers: themed icons, automatic monochrome icon generation, clipping to a shape
  - References: Launcher3 and its icon library `frameworks/libs/systemui/iconloaderlib` (`MonochromeIconFactory` and others)
  - Even if automatic generation sits behind a feature flag in Launcher3 and is off by default, this launcher turns it on
- **Scope**: every place that shows icons
  - The home screen layout
  - Folder previews and contents
  - Search results
  - The all apps list
- **Status**: this is not a public API but an internal AOSP convention. An OS update may make it stop working
- **How to proceed**:
  - Early in implementation, check on a real Pixel (Android 17) whether the options appear in "Wallpaper & style"
  - If they do not appear, or stop working, switch to the launcher's own settings

### 7.4 Supported languages

- The default is English. Strings specific to this launcher are translated into every language Launcher3 is translated into (83 locales besides English), plus Romansh (a Google Play listing language that Launcher3 lacks)
- "Search apps", "App info", "Remove" and "Uninstall" use Launcher3's translation for each language as is (to use the same terms as Pixel). Romansh has no Launcher3 translation, so "Search apps" and "Search" are translated by this project, and the other Launcher3 strings (such as "App info" in the long-press menu) appear in English

### 7.5 Notification dots

As in Launcher3, a dot is shown at the top right of the icon of an app that has notifications.

- Covers icons on the home screen, inside folders, in the all apps list, and in search results. For folders, if anything inside has a notification, the folder icon also gets a dot. An app shortcut placed on the home screen gets one only when there is a notification aimed at that shortcut
- Which notifications count is also the same as Launcher3. Notifications whose channel does not allow dots, notifications with neither title nor text, and group summary notifications are not counted
- When notifications arrive or go away, the icons on screen change right away (dots enter and leave with a scale animation)
- The color is the theme's third accent color (`system_accent3_200` in light, `system_accent3_100` in dark). The position matches the top right corner of the icon shape
- If the OS "Notification dot on app icon" setting is off, dots are not shown (as in Launcher3, the launcher stops receiving notifications, and resumes when it is turned back on)
- Dots need the OS "Notification access" permission (Pixel Launcher is a system app, so it does not). While it is not granted, "Notification dots" appears in the long-press menu of an empty area (5.3). Pressing it shows the same "Notification access needed" dialog as Launcher3's settings screen, and "Change settings" opens the OS notification access screen. Once granted, the item no longer appears. It is also not shown when the OS notification dot setting is off
- Rows that list notification contents in the long-press menu (Launcher3's notification rows) are not included, since Pixel Launcher does not have them either

---

## 8. Out of scope

| Item | Reason |
|---|---|
| Initial-letter matching (such as `gm` for Google Maps) | Search keywords registered by the user are enough |
| Fixed assignments for exact matches | Exact matches on search keywords already come first, so registering one does the same thing |
| Searching anything other than apps (shortcuts, contacts, the web and so on) | Not included by policy. Handing the typed text to a web search or LLM app is done with the share buttons in [2.7](#27-text-sharing) |
| Searching folders | Not included by policy |
| Fitting the home screen layout above the keyboard (fewer rows or smaller icons) | The rows behind the keyboard are reached by scrolling vertically ([5.1](#51-grid)). Fewer rows would leave much less room for items, and smaller icons would change size as the keyboard comes and goes and differ from Launcher3's sizes |
| Scrolling inside widgets | Not considered |
| Showing app names in the home screen layout | Not shown by default; rows are made shorter instead. They can be turned on in "Wallpaper & style" ([5.1](#51-grid)) |
| Work profile | Not supported for now. Records are keyed by the app and `UserHandle` pair, so it can be added later |
| Private Space | Not supported. `ACCESS_HIDDEN_PROFILES` is not declared, so apps inside are not visible. While this launcher is the default, Private Space cannot be opened from this launcher |
| Settings screen | None. Search keywords are edited from the app's long-press menu, and the share button apps ([2.7](#27-text-sharing)) are chosen from the long-press menu of an empty area. Appearance settings are left to "Wallpaper & style". Choosing the default home app is done in the OS settings, or from the dialog shown when the app is opened from its icon ([1.5](#15-opening-from-the-app-icon)). The licenses (NOTICE and Apache License 2.0) are shown from "Additional settings in the app" in the OS "App info" (`ACTION_APPLICATION_PREFERENCES`). The screen it opens looks like the OS settings and has only a "Licenses" row, which shows the license text when pressed. The version is not shown, since the OS "App info" shows it. There is no entry point inside the launcher |
| Resetting learning data, exporting and importing search keywords | Not included, since there is no settings screen |
| Cloud backup (restoring from Google backup, reinstalling) | Not done (`allowBackup="false"`). Launcher3's BackupAgent and its handling of apps being restored are not ported, so restoring would give a home screen where apps and widgets not yet installed at load time are gone. After a restore or reinstall, it starts from scratch. Device-to-device transfer (moving data from an old device by cable or wirelessly) is not stopped by `allowBackup`, so it is left to that, and the app's data is moved in full. `res/xml/data_extraction_rules.xml` (`android:dataExtractionRules`, for Android 12 and later) says the same: it excludes everything from cloud backup and leaves device transfer to include everything. Right after a transfer, apps and widgets not yet installed may disappear for the same reason |
| The recents (App Switcher) screen | Cannot be built. This screen is drawn by Pixel Launcher (Quickstep) regardless of the default launcher. While CaretLauncher is the default, it becomes Quickstep's fallback screen (`RecentsActivity` with `OverviewBlurFallbackStyle`), and its background is an opaque color (`overviewScrimColorFallback`) instead of a blurred wallpaper |

---

## 9. Open questions

None at this time.

---

## Appendix: Implementation notes

- Manifest
  - Give the home Activity an intent-filter with `MAIN` + `HOME` + `DEFAULT`
  - Set `launchMode="singleTask"`
  - Set `windowSoftInputMode="stateAlwaysVisible|adjustResize"`
- Package visibility: declare the `MAIN`/`LAUNCHER` intent in `<queries>`. For the icons and labels of the share buttons ([2.7](#27-text-sharing)), also declare `SEND` with `text/plain`
- App additions, removals and updates are detected with `LauncherApps.Callback`
- Showing the keyboard: use `WindowInsetsControllerCompat.show(WindowInsetsCompat.Type.ime())`
- Watching the keyboard's visibility: use the IME visibility from `WindowInsetsCompat`
- Detecting vertical swipes on the search field:
  - Detect them in the parent ViewGroup's `onInterceptTouchEvent`
  - Once the movement passes the touch slop and the vertical distance is larger than the horizontal, the parent intercepts the touch (the EditText receives `ACTION_CANCEL`)
  - A single-line EditText does not scroll vertically, so there is no conflict. Tap to focus, horizontal cursor movement, and long-press selection still reach the EditText
- Detecting the pull after reaching the edge of the home screen layout:
  - An upward swipe is caught as opening or closing the all apps list only when the home screen can no longer scroll down at the moment the finger touches down (decided at the start of the touch, as in Launcher3's `AllAppsSwipeController.canInterceptTouch`). Just arriving at the bottom by a fling does not make that touch an open or close
  - The pull at the top of the all apps list is the same: it is caught only when the list is at the top at the moment the finger touches down (`shouldContainerScroll`)
- The open and close motion:
  - The catch is expressed by applying damping (Launcher3's `OverScroll.dampedScroll`) to the movement up to the threshold (48dp). After crossing the threshold, the search field catches up with the finger in 150ms
  - The spring back and the motion to fully open use animations whose duration is set from the velocity at release, as in Launcher3 (`BaseSwipeDetector.calculateDuration`, `scrollInterpolatorForVelocity`)
  - The keyboard's showing and hiding is synchronized with `WindowInsetsAnimationCompat`
- Haptics: as in Launcher3, play `SWIPE_THRESHOLD_INDICATOR` from `msdllib` (see [Where haptics play](launcher3-porting.md#where-haptics-play) in the Launcher3 porting policy)
- Integration with "Wallpaper & style" ([7.3](#73-themed-icons-and-icon-shape)):
  - This was checked against the AOSP `android-17.0.0_r1` source (Launcher3's `graphics/LauncherCustomizationProvider.kt`, `graphics/GridCustomizationsProxy.java`, `shapes/ShapesProvider.kt`, and ThemePicker's `res/values/strings.xml`)
  - **How it is found**: add meta-data to the home Activity whose value is the Provider's authority (in Launcher3, `<applicationId>.grid_control`)
    - `com.android.launcher3.grid.control`: the one in Launcher3's manifest
    - `com.android.launcher3.themedicon.option`: the one ThemePicker uses to find where to query themed icons
  - **Permissions**: the Provider is exported, and the caller is checked in code (the same as Launcher3's `enforceCallerPermission`). A call is accepted if the caller holds `android.permission.BIND_WALLPAPER` or `<applicationId>.permission.GRID_CONTROL` (declared in the manifest as `signature|knownSigner`, with the allowed signatures in `grid_control_known_signers`), or, as a stopgap until migration, if the SHA-256 of the caller's signature is in `grid_control_known_signers`. `grid_control_known_signers` is empty, as upstream, so for now only callers holding `BIND_WALLPAPER` and callers with the same signature as this launcher get through
  - **Reads (query)**:
    - `/icon_themed`, `/get_icon_themed`: return one row with a `boolean_value` column (1/0)
    - `/shape_options`: columns `shape_key`, `shape_title`, `path` (a 100×100 SVG path), `is_default`. The selected shape is the `is_default` one
    - `/list_options` (grid): return null. No grid options are offered
    - `/workspace_items_label_hidden`, `/get_workspace_items_label_hidden` (the setting that hides app names on the home screen, added in Android 17; "Show app names" in "Wallpaper & style" is its opposite): return one row with a `boolean_value` column (1 = hidden, the default here). Launcher3 answers only when `com.android.systemui.shared.Flags.workspaceItemsLabelHidden` is on, which the release config of the baseline tag (`cp1a`) leaves off and `cp2a` turns on; this launcher always answers
  - **Writes (update)**: on success, return 1 and call `notifyChange`
    - `/icon_themed`, `/set_icon_themed`: save `boolean_value`
    - `/shape`: save `shape_key`
    - `/set_workspace_items_label_hidden`: save `boolean_value`
    - `/icon_theme_id` (Pixel's custom icons, not in AOSP; checked on a Pixel 6a with Android 17 QPR2, 2026-12-24): show the toast when `string_value` (the theme's id) is not empty, and return 0. Pixel Launcher saves the id and gets each icon from the app that makes them (`com.google.android.apps.ai.icons`, gRPC over Binder), but that app answers only callers that are on its list of Google packages and signed by Google, so this launcher cannot get the icons
    - `/default_grid`: return 0 (the grid cannot be changed)
  - **Shape options** (`ShapesProvider.kt`): five, `circle` (the default), `square`, `four_sided_cookie`, `seven_sided_cookie` and `arch`. The SVG paths are ported as is when brought over
  - **Preview** (`get_preview` via `call`): as in Launcher3, draw a preview of the home screen into a `SurfaceControlViewHost` and return the `SurfacePackage` and a `Messenger` that receives notices of new selections. What is drawn is the home screen with the keyboard hidden (the home screen page and the search field); the keyboard is not drawn. "Wallpaper & style" draws the wallpaper underneath. When the shape or themed icons are chosen again, the setting changes at the moment of the choice, as upstream, and the preview is redrawn. The names follow the request's `workspace_items_label_hidden` (the saved setting when it is missing), and the preview is redrawn when the setting changes. The still image `get_preview_bitmap` is not returned
  - Known issue (from a third-party launcher's implementation, [pie-launcher-remake #28](https://github.com/jgoedde/pie-launcher-remake/issues/28)): "Wallpaper & style" caches the launcher it connects to. Right after switching home apps, it may connect to the previous launcher until that process ends
