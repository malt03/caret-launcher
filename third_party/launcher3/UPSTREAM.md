# packages/apps/Launcher3 から取り込んだコード

方針: [docs/launcher3-porting.md](../../docs/launcher3-porting.md)

`scripts/update-upstream.sh` は、次のブロックを読んで更新する。パスは、このディレクトリと上流のリポジトリで同じ。ただし上流の `res/` は、ここでは `res-caretlauncher/` に置く（`res_dir`）。`derived=` の行は、上流のファイルから使わない部分を削り、変更に `CaretLauncher:` の印を付けて作った互換クラスで、同じく3方向マージで更新する（`PopupContainerWithArrow` は上流から削っただけ。`PopupContainer` は削ったうえで、キーボードの出入りで落とし先の層の高さが変わってもメニューの画面上の位置を保つ。`AppWidgetResizeFrame` は `IntRange` と `showForWidget` の Compose 版への経路だけを残した（17_r2 で上流も View 版を消した）。`ResizeManager` は2パネルの隣の `CellLayout` の処理・保留中のウィジェット・記録を削り、ウィジェットのスパンを `Launcher` の互換クラス経由でアプリから受ける（モデルの保存は上流と同じく `CellLayout.commitTempPlacement`）。`AppWidgetResizeFrameCompose` はアクセシビリティのデリゲートを削り、ホームのスクロールとキーボードの出入りに枠を追従させ、開閉を `Launcher` に知らせる（編集モード）。`ItemClickHandler` はアプリペア・ウィジェット・インストール中のアイコン・プライベートスペースの部分を削った。`IconCache` は Dagger・LoaderTask の一括読み込み・ホームのファイル・インストール中のセッション・アーカイブされたアプリ・インスタントアプリの部分を削った（ウィジェットピッカーの分類の名前とアイコンは残す）。ピン留めの要求（ほかのアプリの「ホームに追加」）は `AddItemActivity`（ロギングを削り、`LauncherWidgetHolder` の代わりにホームと同じ id の `AppWidgetHost` でバインドの許可を開く）・`PinItemDragListener`（`Launcher` が Context でないので `asContext()`）・`ItemInstallQueue`（Dagger と元に戻すスナックバーを削る）・`WorkspaceItemSerializer`（インストールのセッションを削る）・`WorkspaceItemSpaceFinder` と `AddWorkspaceItemsTask`（ページが1つなので、いっぱいなら置かない）。`WidgetPickerAddItemListener` は `Launcher` が Context でないので `asContext()` を使い、追加の前に設定画面を開く流れ（`Flags.widgetConfigThenAdd`。リリース設定で無効）を削った。ピッカーからのドラッグの `WidgetPickerDragItemListener` は同じく `asContext()` を使い、StateManager の代わりに `Launcher.goToNormalState` でホームの通常の状態に戻ってからドラッグを始める。`PendingItemDragHelper` は、ドラッグ中にウィジェットを先に作っておく部分（`WidgetHostViewLoader`。ウィジェットは落としてから作る）を削り、`NavigableAppWidgetHostView.setScaleToFit` の代わりにプレビューの拡大率を直接設定する。`LauncherComponentProvider` は `LauncherApplication` とセーフモードを、`LauncherAppComponent` は自前の `LauncherAppModule` を使う。`Preconditions` はタスクバーの確認を、`PendingAddWidgetInfo` は記録を、`WidgetAddFlowHandler` は `LauncherWidgetHolder` の代わりにバインドの許可と設定画面の Activity を自分で開く。`PinShortcutRequestActivityInfo` はホームへの追加と設定画面を、`WidgetManagerHelper` は `WIDGETS_ENABLED`・カスタムウィジェット・復元の部分を削った。`WidgetSizeHandler` はホットシートの QSB ウィジェットとテーマの設定を削り、伝えてある値との比較を大きさだけにした（上流が比べるほかの項目は QSB ウィジェットのもの。`appWidgetCategory` はシステムがどのウィジェットにも設定するので、比べると大きさが同じでも毎回更新される）。`SettingsCache` は `DaggerSingletonTracker` と jsr305 の注釈を削った。`WidgetCreatorAppPackageProvider` も `DaggerSingletonTracker`（受信は閉じない）と Guava・jsr305 の注釈を削った。`BlurBackgroundHelper` は Dagger を削って `ActivityComponent` の互換クラスが1つ持ち、ぼかしは何もしない上流の基底クラスのまま（`isBlurEnabled` は false）なので、ぼかしの上に重ねる `customColorSurfaceEffect0`（システムの非公開の色）を削った。全アプリ一覧の `AlphabeticalAppsList`・`BaseAllAppsAdapter` は仕事用プロファイル・プライベートスペース・記録・文字の一覧の部分を削った。`AllAppsRecyclerView` は記録・マウス操作（`Flags.enableCursorDrivenWorkflows`）・文字の一覧の部分を削り、列の数をデバイスプロファイルから取り、一覧の上に見出しがないのでスクロールバーを一覧の上端から始める。`WindowManagerProxy` は Dagger と、`DisplayController` を使うインセットの補正（`normalizeWindowInsets(Context, WindowInsets, Rect)`）を削った。内蔵ディスプレイは `DisplayManager` から数え、大画面のカットアウトは向きによらず上に取る。`ModelDbController` は Dagger・復元・空のデータベースの印・既定のレイアウト・グリッドごとのデータベースとその移し替えを削り、`DatabaseHelper` の代わりにアプリのデータベースを受けて、その id の数え方をクラスの末尾に持つ。`LauncherDbUtils` はワークスペースのページ・表のコピー・古いショートカットとバックアップのアイコンの移し替えを削った。`InvariantDeviceProfile` は Dagger・設定（グリッドの名前・横向き固定・全アプリ一覧の2行のラベル）・変更の通知・パートナーの上書き・外部ディスプレイを削り、`initGrid` にディスプレイ情報（`LauncherDisplayInfo`）と、アイテムが置かれたグリッドの列数（`DeviceGridState`）をアプリから渡す。ホームの行数は、上流の `closestProfile.numRows` の代わりに、アプリが `initGrid` に渡す `HomeGrid`（`GridSpec`）が数える。デバイスプロファイルは上流と同じく、対応する画面と向きごとに `supportedProfiles` に作り、`getBestMatch` で今のものを選ぶ（ホームを出さない向きは `HomeGrid.isShownIn` で除く）。アプリはアプリ全体の IDP（`LauncherAppState.getIDP`）に `initGrid` する（ホームのプレビューとグリッドが変わったかの確かめは、別の IDP で作る）。デバイスプロファイルの `DeviceProfile`・`DeviceProfileBuilder`・`WorkspaceProfile` は、ホットシート・タスクバー・オーバービュー・システム UI のプロファイルを削り、ホットシートのバーの代わりにアプリの検索欄の高さを受ける（`setHotseatBarSize`）。`WorkspaceProfile` は、名前を隠す設定を `Flags.workspaceItemsLabelHidden`（リリース設定で無効）によらず効かせる。`DeviceProfile` は、編集モードの縮小率・ページの高さ・縮小時の上端をアプリから受ける（ホームのレイアウトから決まる）。`RotationHelper` は `DisplayController` とデバイスプロファイルの通知の代わりに、Activity から構成の変化を受け取る。全アプリ一覧の開閉の `AllAppsTransitionController` は、スクリム・透明度・デバイスプロファイルの変化・システム UI・見出しの拡大・検索からの戻るアニメーションを削り、進み具合でアプリの検索フィールドとその下のシートを置く（`Host`。移動の幅はフィールドの開いた位置から、キーボードに付いて動く閉じた位置まで）。スワイプでは閾値のハプティックをスワイプに任せる。開閉のジェスチャーの `AbstractStateChangeTouchController` と `AllAppsSwipeController` は記録・トラックパッド・マウス・デスクトップ・一覧の引っ張りを削り、進み具合を指が運んだフィールドの位置から出し、48dp の溜めとその後の追いつき（docs/spec.md 6.2）を足し、状態を変える `dispatchOnStart` を溜めを越えたとき（開くとき）か指を離したときまで遅らせ、元の状態に戻るときは成功のリスナーだけに取り消しを伝えて `StateManager` の互換クラスの `onUserControlledTransitionStart`／`End` で状態を戻す。始められる場所（検索フィールドか、下端までスクロールしたホーム）とドラッグ中でないことの確認も足した。`FolderPagedView` はビューのキャッシュ・アプリペアを削った（アイコンの確認 `verifyHighRes` は上流のまま。全アプリ一覧や検索結果から入れたアプリは、テーマ付きのアイコンをここで読み直す）。ページ送りとそのヒント、ページのインジケーターは上流のまま。ページは上流と同じく `folder_page.xml` の `CellLayout` で（ビューのキャッシュはないので毎回読み込む）、`setFixedSize` で大きさを決める。`PagedView` は Studio ビルドだけのアニメーションの倍率を削った。ホームのモデルは上流と同じくモデルのスレッド（`MODEL_EXECUTOR`）にある。`LauncherModel` は Dagger・モデルの委譲と初期化・インストールのキュー・ウィジェットのモデル・ダンプを削り、アプリが1つ作って `LauncherAppState` に置く（`LoaderTask` はアプリが渡すファクトリーで作る）。`ModelWriter`・`ModelWriterFactory`・`IModelWriter` は `CollectionInfo` の代わりに `FolderInfo`（アプリペアがないので）、ウィジェットのホストに `AppWidgetHost` を使う（`enableTransactionalModelWriter` はリリース設定で無効）。`BgDataModel` は Dagger・ダンプ・ウィジェット・追加のアイテム・ショートカットの数・文字列のキャッシュ・リポジトリを削り、`Callbacks` は上流と同じ（増分ダウンロード・ウィジェット・追加のアイテム・文字列のキャッシュの通知を除く）。`ModelTaskController`・`BaseLauncherBinder`・`ModelLauncherCallbacks`・`PackageUpdatedTask`・`PackageTaskFactory`・`CacheDataUpdatedTask`・`ShortcutsChangedTask` は、インストールのセッション・増分ダウンロード・約束のアイコンと復元・ウェブ UI のショートカット・ウィジェットのモデル・ショートカットの数を削った（`ShortcutsChangedTask` は、システムに問い合わせられないときは何も消さない）。`LoaderTask`・`LoaderCursor`・`WorkspaceItemProcessor` は、復元・インストールのセッション・セーフモード・既定のレイアウト・ホーム画面のファイル・アプリのペア・カスタムと保留中のウィジェット・仕事用とプライベートのプロファイル・まとめてのアイコンの読み込みを削り、グリッドの移し替え（`attemptMigrateDb` の場所）とゴーストのウィジェットの削除はアプリの `HomeLoaderHooks`（`LoaderTask.Hooks`）が行う。ウィジェットは `WidgetInflater` の代わりに提供元が見つかるかで残すかを決める。`WorkspaceData` はページと予測の部分を削った。`AllAppsList` は Dagger・アプリの一覧のリポジトリとそのフラグ・インストールの進捗・ユーザーのキャッシュ・アーカイブ・自動化を削り、新しい起動画面の `AppInfo` を `LauncherActivityInfo` と `UserHandle` から作る。ドラッグ中の上部のボタンの `DropTargetBar` は、バーの置き場所（アプリの `LauncherRootLayout` が決める）と2パネルでの分け方を削り、`ButtonDropTarget`・`DeleteDropTarget`・`SecondaryDropTarget`・`ItemDeleteHandler` はアクセシビリティの操作・ツールチップ・元に戻す・ホーム画面のファイル・ウィジェットの設定し直し・予測・アプリのペア・記録の部分を削った（`ItemDeleteHandler` は Dagger の代わりにアプリが作って `ActivityComponent` の互換クラスに置き、ビューは `Workspace` の互換クラスで探して外す）。アンインストールの結果は上流と同じく、`Launcher` の互換クラスの `addEventCallback(EVENT_RESUMED)` でホームに戻るのを待つ。空き領域の長押しの `WorkspaceTouchListener` はボックス選択・分割の選択・記録と、画面の端とインセットでの除外を削り、ページ送りの `Workspace` の代わりにホームのスクロールに付ける（`isHandlingTouch` はスクロールしたかで見る）。`WorkspaceLongPressOptions` は編集モード・condo planner・ホーム画面のファイル・「ホームの設定」を削り、その代わりにアプリが作る「テキスト共有」と、通知へのアクセスを欠くときの「通知ドット」を足した）。

上流のコードを抱える互換クラス（`Folder`、`FolderIcon`、`FolderPagedView`、`PagedView`、`BubbleTextView`、`CellLayout`、`ShortcutAndWidgetContainer`、`DragLayer`、`ItemInfo`・`ItemInfoWithIcon`・`WorkspaceItemInfo`・`AppInfo`、`AllAppsStore`、`PopupDataProvider`、`SystemShortcut`、`BaseActivity`、`ActivityContext`、`LauncherAnimUtils`、`Utilities`、`DropTargetBar`・`ButtonDropTarget`・`DeleteDropTarget`・`SecondaryDropTarget`・`ItemDeleteHandler`、`WorkspaceTouchListener`、`WorkspaceLongPressOptions`）も `derived=` にしてある。どれも上流のファイルを上流の順と書き方のまま削ったもので、変えたところには `CaretLauncher:` の印を付け、CaretLauncher だけのメンバーはクラスの最後の `// CaretLauncher: members CaretLauncher adds.` の下にまとめた。こちらで削った部分を上流が変えると、マージでは衝突になる（16_r4 → 17_r1 では、こうした衝突がファイルごとに数か所〜30か所ほど出る）。名前とシグネチャだけの互換クラス（`Launcher`、`Workspace` など）は `ref=` で追う。上流で Kotlin に書き直された `LauncherAppWidgetHostView` と、上流では quickstep の `protolog/` にしか残っていない `StateManagerProtoLogProxy`（17_r1 の `src_no_quickstep` 版を写したもの）も `ref=` で追う。17_r2 で写したコードが使うようになった `DefaultsValueProvider`（デスクトップでないときの値だけ。Caret Launcher にデスクトップモードはない）・`PackageManagerHelper`（`parseTargetForAppInfo` だけ）・`SystemDragListener`（`DragController` が見る名前だけ。システムのドラッグ `Flags.enableSystemDrag` はリリース設定で無効）も `ref=` で追う。`ic_chevron_left_rounded_700.xml` は 17_r2 で `res/` から composelib に移った（大きさは `@dimen/folder_arrow_icon_length` から同じ 24dp の直書きに）が、コピーした `PaginationArrow` は `com.android.launcher3.R` で引く（Gradle の R クラスは依存先のリソースを含まない）ので、composelib のものと同じ内容を `res-caretlauncher/` に置き、`ref=` で追う。

`responsive/HotseatSpecsProvider.kt` は、ホットシートの仕様を使わないので呼ばないが、取り込んだ `ResponsiveSpecGroup.kt` が `HotseatSpec`（このファイルにある）を参照するので取り込む。`GridSpec` が書き写しているのは、`DisplayOption.kt` の `determineGridSizeInDPs`（全部の向きのうち一番小さい大きさ。行数を数える大きさに使う）で、その上流の差分を `ref=` で追う（`availableResponsiveHeight` の式は `derived=` の `DeviceProfileBuilder` で追う）。

ブロックのほかの行は `scripts/check-upstream.py` が読み、マージの対象にならないものを上流と突き合わせる（使い方は docs/launcher3-porting.md の「更新の手順」）。

- `path=` はファイルかディレクトリ。ディレクトリ（`modules/widgetpicker/src` など）は中のファイルをすべて対象にし、上流で増えたファイルも取り込む
- `ref=<上流のパス> <こちらのパス>`：上流のファイルを元に書いたが、マージはしないもの（互換層の代わりのクラス、アプリ側に書き写したもの、`Android.bp` とこちらの `build.gradle.kts`）。更新時に上流の差分を出す
- `values_root=`：`res-caretlauncher/` に抜き出した値を突き合わせる上流のリソースのディレクトリ。後に書いたものが前のものを上書きする（上流のビルドでは quickstep が `res/` を上書きするため）。別のリポジトリのものは URL を前に付ける。行の最後に `@<タグ>` を付けると、基準のタグの代わりにそのタグ（`--to` でも同じ）と突き合わせる（`frameworks/libs/systemui` の `dynamiccolors/res` は `android-17.0.0_r1` に固定してある。android-17.0.0_r2 からは `materialColor*` などの色がソースになく、`Android.bp` がビルドのときに `monet_dynamiccolors_generator` で作る `colors.xml` になったため。抜き出した `materialColor*`・`customColorSurfaceEffect*` は r1 の値と突き合わせる）。わざと変えた値と上流にない値は、要素の直前に `CaretLauncher:` で始まるコメントを付ける
- `release_repo=`、`release_config=`：機能フラグの値を引く `build/release` と、基準タグのリリース設定（継承をたどる）
- `flags_file=<ファイル> <パッケージ>`：`Flags` の互換クラス。`return true;` / `return false;` をリリースの値と比べる
- `flag=<パッケージ>.<名前> ENABLED|DISABLED`：コードの代わりにこちらで決め打ちした機能フラグ（`Flags` の互換クラスにないもの）

```upstream
repo=https://android.googlesource.com/platform/packages/apps/Launcher3
tag=android-17.0.0_r2
res_dir=res-caretlauncher
path=src/com/android/launcher3/anim/KeyboardInsetAnimationCallback.java
path=src/com/android/launcher3/shapes/ShapesProvider.kt
path=src/com/android/launcher3/shapes/IconShapeModel.kt
path=src/com/android/launcher3/celllayout/ReorderAlgorithm.java
path=src/com/android/launcher3/celllayout/ItemConfiguration.kt
path=src/com/android/launcher3/celllayout/ViewCluster.kt
path=src/com/android/launcher3/celllayout/ReorderParameters.kt
path=src/com/android/launcher3/celllayout/CellLayoutLayoutParams.java
path=src/com/android/launcher3/util/GridOccupancy.java
path=src/com/android/launcher3/util/RotationUtils.java
path=src/com/android/launcher3/util/WindowBounds.java
path=src/com/android/launcher3/util/window/CachedDisplayInfo.java
path=src/com/android/launcher3/display/LauncherDisplayInfo.kt
path=src/com/android/launcher3/display/PortraitSize.kt
path=src/com/android/launcher3/util/NavigationMode.java
path=src/com/android/launcher3/util/FlagDebugUtils.kt
path=src/com/android/launcher3/GridType.kt
path=src/com/android/launcher3/deviceprofile/parser/DeviceTypedMap.kt
path=src/com/android/launcher3/deviceprofile/parser/GridOption.kt
path=src/com/android/launcher3/deviceprofile/parser/DisplayOption.kt
path=src/com/android/launcher3/deviceprofile/parser/DisplayOptionSpec.kt
path=src/com/android/launcher3/responsive/ResponsiveSpec.kt
path=src/com/android/launcher3/responsive/ResponsiveSpecGroup.kt
path=src/com/android/launcher3/responsive/ResponsiveSpecsParser.kt
path=src/com/android/launcher3/responsive/ResponsiveSpecsProvider.kt
path=src/com/android/launcher3/responsive/HotseatSpecsProvider.kt
path=src/com/android/launcher3/responsive/ResponsiveCellSpecsProvider.kt
path=src/com/android/launcher3/responsive/SizeSpec.kt
path=src/com/android/launcher3/util/CellContentDimensions.kt
path=src/com/android/launcher3/util/IconSizeSteps.kt
path=src/com/android/launcher3/util/ResourceHelper.kt
path=src/com/android/launcher3/deviceprofile/AllAppsProfile.kt
path=src/com/android/launcher3/deviceprofile/FolderProfile.kt
path=src/com/android/launcher3/deviceprofile/DeviceProperties.kt
path=src/com/android/launcher3/deviceprofile/BottomSheetProfile.kt
path=res/xml/spec_fallback_all_apps.xml
path=res/xml/spec_fallback_all_apps_cell.xml
path=res/xml/spec_fallback_folder.xml
path=res/xml/spec_fallback_workspace.xml
path=res/xml/spec_fallback_workspace_cell.xml
path=shared/src/com/android/launcher3/testing/shared/ResourceUtils.java
path=src/com/android/launcher3/util/CellAndSpan.java
path=src/com/android/launcher3/util/FlingBlockCheck.java
path=src/com/android/launcher3/folder/ClippedFolderIconLayoutRule.java
path=src/com/android/launcher3/celllayout/ReorderPreviewAnimation.kt
path=src/com/android/launcher3/Reorderable.kt
path=src/com/android/launcher3/util/MultiTranslateDelegate.java
path=src/com/android/launcher3/util/MultiPropertyFactory.java
path=src/com/android/launcher3/util/Thunk.java
path=src/com/android/launcher3/CellLayoutContainer.java
path=src/com/android/launcher3/util/ParcelableSparseArray.java
path=src/com/android/launcher3/statemanager/BaseState.java
path=src/com/android/launcher3/statemanager/StatefulContainer.java
path=src/com/android/launcher3/anim/AnimatorPlaybackController.java
path=src/com/android/launcher3/anim/AnimatedPropertySetter.java
path=src/com/android/launcher3/anim/PropertySetter.java
path=src/com/android/launcher3/anim/AnimatorListeners.java
path=src/com/android/launcher3/anim/PendingAnimation.java
path=res/layout/folder_page.xml
path=res/layout/folder_application.xml
path=res/layout/folder_icon.xml
path=res/layout/app_icon.xml
path=res/layout/all_apps_icon.xml
path=res/animator/all_apps_fastscroll_icon_anim.xml
path=src/com/android/launcher3/anim/SpringAnimationBuilder.java
path=src/com/android/launcher3/anim/AnimationSuccessListener.java
path=src/com/android/launcher3/folder/FolderAnimationSpringBuilderManager.kt
path=src/com/android/launcher3/folder/FolderSpringAnimatorSet.kt
path=src/com/android/launcher3/folder/FolderAnimationData.kt
path=src/com/android/launcher3/folder/ClipRevealData.kt
path=src/com/android/launcher3/folder/IconAnimationData.kt
path=src/com/android/launcher3/folder/FolderOpenCloseAnimationListener.kt
path=src/com/android/launcher3/folder/FolderScrimAnimationListener.kt
path=src/com/android/launcher3/folder/FolderAnimationCreator.kt
path=src/com/android/launcher3/folder/PreviewBackground.java
path=src/com/android/launcher3/folder/FolderGridOrganizer.java
path=src/com/android/launcher3/folder/FolderNameProvider.java
path=src/com/android/launcher3/folder/FolderNameInfos.java
path=src/com/android/launcher3/folder/FolderNameSuggestionLoader.kt
path=src/com/android/launcher3/folder/FolderNameEditText.java
path=src/com/android/launcher3/ExtendedEditText.java
path=src/com/android/launcher3/graphics/ShapeDelegate.kt
path=src/com/android/launcher3/graphics/PathWrapper.kt
path=src/com/android/launcher3/celllayout/DelegatedCellDrawing.kt
path=src/com/android/launcher3/views/ClipPathView.java
path=src/com/android/launcher3/util/MultiScalePropertyFactory.java
path=src/com/android/launcher3/dragndrop/DragController.java
path=src/com/android/launcher3/dragndrop/DragView.java
path=src/com/android/launcher3/dragndrop/BaseItemDragListener.java
path=src/com/android/launcher3/widget/RoundedCornerEnforcement.java
path=src/com/android/launcher3/pm/PinRequestHelper.java
path=src/com/android/launcher3/dragndrop/DragDriver.java
path=src/com/android/launcher3/dragndrop/DragOptions.java
path=src/com/android/launcher3/dragndrop/DraggableView.java
path=src/com/android/launcher3/dragndrop/DragOnLongClickListener.kt
path=src/com/android/launcher3/dragndrop/ResizeParams.kt
path=src/com/android/launcher3/DropTarget.java
path=src/com/android/launcher3/DragSource.java
path=src/com/android/launcher3/util/TouchController.java
path=src/com/android/launcher3/util/RunnableList.java
path=src/com/android/launcher3/preview/PreviewLifecycleObserver.kt
path=src/com/android/launcher3/util/TouchUtil.java
path=src/com/android/launcher3/CheckLongPressHelper.java
path=src/com/android/launcher3/util/ViewEx.kt
path=src/com/android/launcher3/graphics/DragPreviewProvider.java
path=src/com/android/launcher3/Alarm.java
path=src/com/android/launcher3/OnAlarmListener.java
path=src/com/android/launcher3/InterruptibleInOutAnimator.java
path=src/com/android/launcher3/folder/PreviewItemManager.java
path=src/com/android/launcher3/folder/FolderPreviewItemAnim.java
path=src/com/android/launcher3/folder/PreviewItemDrawingParams.java
path=src/com/android/launcher3/AbstractFloatingView.java
path=src/com/android/launcher3/AbstractFloatingViewHelper.kt
path=src/com/android/launcher3/InsettableFrameLayout.java
path=src/com/android/launcher3/Insettable.java
path=src/com/android/launcher3/anim/AnimatedFloat.java
path=src/com/android/launcher3/popup/ArrowPopup.java
path=src/com/android/launcher3/popup/RoundedArrowDrawable.java
path=src/com/android/launcher3/popup/Popup.kt
path=src/com/android/launcher3/popup/IconViewController.kt
path=src/com/android/launcher3/popup/Poppable.kt
path=src/com/android/launcher3/popup/PopupPopulator.java
path=src/com/android/launcher3/popup/ui/PopupUiState.kt
path=src/com/android/launcher3/shortcuts/ShortcutRequest.java
path=src/com/android/launcher3/shortcuts/DeepShortcutTextView.java
path=src/com/android/launcher3/shortcuts/ShortcutDragPreviewProvider.java
path=src/com/android/launcher3/keyboard/ItemFocusIndicatorHelper.java
path=src/com/android/launcher3/keyboard/FocusIndicatorHelper.java
path=src/com/android/launcher3/keyboard/FocusedItemDecorator.java
path=src/com/android/launcher3/keyboard/ViewGroupFocusHelper.java
path=src/com/android/launcher3/views/BubbleTextHolder.java
path=src/com/android/launcher3/views/DoubleShadowBubbleTextView.java
path=src/com/android/launcher3/views/DoubleShadowIconDrawable.kt
path=src/com/android/launcher3/views/ShadowInfo.kt
path=src/com/android/launcher3/views/FloatingIconViewCompanion.java
path=src/com/android/launcher3/shortcuts/DeepShortcutView.java
path=src/com/android/launcher3/shortcuts/ShortcutKey.java
path=src/com/android/launcher3/util/ItemInfoMatcher.java
path=src/com/android/launcher3/util/IntSet.java
path=src/com/android/launcher3/util/IntArray.java
path=src/com/android/launcher3/icons/CacheableShortcutInfo.kt
path=src/com/android/launcher3/util/CancellableTask.kt
path=src/com/android/launcher3/FastScrollRecyclerView.java
path=src/com/android/launcher3/MotionEventsUtils.java
path=src/com/android/launcher3/touch/BaseSwipeDetector.java
path=src/com/android/launcher3/touch/SingleAxisSwipeDetector.java
path=src/com/android/launcher3/touch/OverScroll.java
path=src/com/android/launcher3/views/RecyclerViewFastScroller.java
path=src/com/android/launcher3/graphics/FastScrollThumbDrawable.java
path=src/com/android/launcher3/allapps/AllAppsFastScrollHelper.java
path=src/com/android/launcher3/allapps/LetterListTextView.java
path=src/com/android/launcher3/allapps/AllAppsGridAdapter.java
path=src/com/android/launcher3/allapps/AppInfoComparator.java
path=src/com/android/launcher3/allapps/search/SearchAdapterProvider.java
path=src/com/android/launcher3/allapps/search/DefaultSearchAdapterProvider.java
path=src/com/android/launcher3/compat/AlphabeticIndexCompat.java
path=src/com/android/launcher3/util/LabelComparator.java
path=src/com/android/launcher3/util/ScrollableLayoutManager.java
path=src/com/android/launcher3/states/StateAnimationConfig.java
path=src/com/android/launcher3/anim/AlphaUpdateListener.java
path=src/com/android/launcher3/deviceprofile/DropTargetProfile.kt
derived=src/com/android/launcher3/touch/ItemClickHandler.java compat/launcher3-internal/com/android/launcher3/touch/ItemClickHandler.java
derived=quickstep/src/com/android/launcher3/uioverrides/touchcontrollers/StatusBarTouchController.java compat/launcher3-internal/com/android/launcher3/uioverrides/touchcontrollers/StatusBarTouchController.java
derived=src/com/android/launcher3/popup/PopupContainer.kt compat/launcher3-internal/com/android/launcher3/popup/PopupContainer.kt
derived=src/com/android/launcher3/popup/PopupContainerWithArrow.kt compat/launcher3-internal/com/android/launcher3/popup/PopupContainerWithArrow.kt
derived=src/com/android/launcher3/icons/IconCache.kt compat/launcher3-internal/com/android/launcher3/icons/IconCache.kt
derived=src/com/android/launcher3/allapps/AlphabeticalAppsList.java compat/launcher3-internal/com/android/launcher3/allapps/AlphabeticalAppsList.java
derived=src/com/android/launcher3/allapps/BaseAllAppsAdapter.java compat/launcher3-internal/com/android/launcher3/allapps/BaseAllAppsAdapter.java
derived=src/com/android/launcher3/allapps/AllAppsRecyclerView.java compat/launcher3-internal/com/android/launcher3/allapps/AllAppsRecyclerView.java
derived=src/com/android/launcher3/util/window/WindowManagerProxy.java compat/launcher3-internal/com/android/launcher3/util/window/WindowManagerProxy.java
derived=src/com/android/launcher3/InvariantDeviceProfile.java compat/launcher3-internal/com/android/launcher3/InvariantDeviceProfile.java
derived=src/com/android/launcher3/model/ModelDbController.kt compat/launcher3-internal/com/android/launcher3/model/ModelDbController.kt
derived=src/com/android/launcher3/provider/LauncherDbUtils.kt compat/launcher3-internal/com/android/launcher3/provider/LauncherDbUtils.kt
derived=src/com/android/launcher3/states/RotationHelper.java compat/launcher3-internal/com/android/launcher3/states/RotationHelper.java
derived=src/com/android/launcher3/AppWidgetResizeFrame.kt compat/launcher3-internal/com/android/launcher3/AppWidgetResizeFrame.kt
derived=src/com/android/launcher3/widget/resize/ResizeManager.kt compat/launcher3-internal/com/android/launcher3/widget/resize/ResizeManager.kt
derived=src/com/android/launcher3/widget/resize/AppWidgetResizeFrameCompose.kt compat/launcher3-internal/com/android/launcher3/widget/resize/AppWidgetResizeFrameCompose.kt
derived=src/com/android/launcher3/widgetpicker/listeners/WidgetPickerAddItemListener.kt compat/launcher3-internal/com/android/launcher3/widgetpicker/listeners/WidgetPickerAddItemListener.kt
derived=src/com/android/launcher3/widgetpicker/listeners/WidgetPickerDragItemListener.kt compat/launcher3-internal/com/android/launcher3/widgetpicker/listeners/WidgetPickerDragItemListener.kt
derived=src/com/android/launcher3/widget/PendingItemDragHelper.java compat/launcher3-internal/com/android/launcher3/widget/PendingItemDragHelper.java
derived=src/com/android/launcher3/dagger/LauncherComponentProvider.kt compat/launcher3-internal/com/android/launcher3/dagger/LauncherComponentProvider.kt
ref=quickstep/src_dagger/com/android/launcher3/dagger/LauncherAppComponent.java compat/launcher3-internal/com/android/launcher3/dagger/LauncherAppComponent.java
derived=src/com/android/launcher3/util/Preconditions.java compat/launcher3-internal/com/android/launcher3/util/Preconditions.java
derived=src/com/android/launcher3/widget/PendingAddWidgetInfo.java compat/launcher3-internal/com/android/launcher3/widget/PendingAddWidgetInfo.java
derived=src/com/android/launcher3/dragndrop/PinShortcutRequestActivityInfo.java compat/launcher3-internal/com/android/launcher3/dragndrop/PinShortcutRequestActivityInfo.java
derived=src/com/android/launcher3/widget/WidgetManagerHelper.java compat/launcher3-internal/com/android/launcher3/widget/WidgetManagerHelper.java
derived=src/com/android/launcher3/widget/util/WidgetSizeHandler.kt compat/launcher3-internal/com/android/launcher3/widget/util/WidgetSizeHandler.kt
derived=src/com/android/launcher3/util/SettingsCache.java compat/launcher3-internal/com/android/launcher3/util/SettingsCache.java
derived=src/com/android/launcher3/widgetpicker/datasource/WidgetCreatorAppPackageProvider.kt compat/launcher3-internal/com/android/launcher3/widgetpicker/datasource/WidgetCreatorAppPackageProvider.kt
derived=src/com/android/launcher3/util/BlurBackgroundHelper.kt compat/launcher3-internal/com/android/launcher3/util/BlurBackgroundHelper.kt
derived=src/com/android/launcher3/model/data/ItemInfo.java compat/launcher3-internal/com/android/launcher3/model/data/ItemInfo.java
derived=src/com/android/launcher3/model/data/ItemInfoWithIcon.java compat/launcher3-internal/com/android/launcher3/model/data/ItemInfoWithIcon.java
derived=src/com/android/launcher3/model/data/WorkspaceItemInfo.java compat/launcher3-internal/com/android/launcher3/model/data/WorkspaceItemInfo.java
derived=src/com/android/launcher3/model/data/AppInfo.java compat/launcher3-internal/com/android/launcher3/model/data/AppInfo.java
derived=src/com/android/launcher3/allapps/AllAppsStore.java compat/launcher3-internal/com/android/launcher3/allapps/AllAppsStore.java
derived=src/com/android/launcher3/popup/PopupDataProvider.java compat/launcher3-internal/com/android/launcher3/popup/PopupDataProvider.java
derived=src/com/android/launcher3/popup/SystemShortcut.java compat/launcher3-internal/com/android/launcher3/popup/SystemShortcut.java
derived=src/com/android/launcher3/LauncherAnimUtils.java compat/launcher3-internal/com/android/launcher3/LauncherAnimUtils.java
derived=src/com/android/launcher3/touch/AbstractStateChangeTouchController.java compat/launcher3-internal/com/android/launcher3/touch/AbstractStateChangeTouchController.java
derived=src/com/android/launcher3/touch/AllAppsSwipeController.java compat/launcher3-internal/com/android/launcher3/touch/AllAppsSwipeController.java
derived=src/com/android/launcher3/allapps/AllAppsTransitionController.java compat/launcher3-internal/com/android/launcher3/allapps/AllAppsTransitionController.java
derived=src/com/android/launcher3/BaseActivity.java compat/launcher3-internal/com/android/launcher3/BaseActivity.java
derived=src/com/android/launcher3/views/ActivityContext.java compat/launcher3-internal/com/android/launcher3/views/ActivityContext.java
derived=src/com/android/launcher3/ShortcutAndWidgetContainer.java compat/launcher3-internal/com/android/launcher3/ShortcutAndWidgetContainer.java
derived=src/com/android/launcher3/dragndrop/DragLayer.java compat/launcher3-internal/com/android/launcher3/dragndrop/DragLayer.java
derived=src/com/android/launcher3/Utilities.java compat/launcher3-internal/com/android/launcher3/Utilities.java
derived=src/com/android/launcher3/statemanager/StateManager.java compat/launcher3-internal/com/android/launcher3/statemanager/StateManager.java
derived=src/com/android/launcher3/Workspace.java compat/launcher3-internal/com/android/launcher3/Workspace.java
derived=src/com/android/launcher3/WorkspaceLayoutManager.java compat/launcher3-internal/com/android/launcher3/WorkspaceLayoutManager.java
derived=src/com/android/launcher3/dragndrop/LauncherDragController.java compat/launcher3-internal/com/android/launcher3/dragndrop/LauncherDragController.java
derived=src/com/android/launcher3/popup/PopupController.kt compat/launcher3-internal/com/android/launcher3/popup/PopupController.kt
path=src/com/android/launcher3/celllayout/CellPosMapper.java
path=src/com/android/launcher3/celllayout/CellInfo.kt
path=src/com/android/launcher3/util/IntSparseArrayMap.java
derived=src/com/android/launcher3/LauncherState.java compat/launcher3-internal/com/android/launcher3/LauncherState.java
derived=src/com/android/launcher3/states/SpringLoadedState.java compat/launcher3-internal/com/android/launcher3/states/SpringLoadedState.java
derived=quickstep/src/com/android/launcher3/uioverrides/states/AllAppsState.java compat/launcher3-internal/com/android/launcher3/uioverrides/states/AllAppsState.java
path=src/com/android/launcher3/anim/SpringProperty.java
derived=src/com/android/launcher3/folder/FolderIcon.java compat/launcher3-internal/com/android/launcher3/folder/FolderIcon.java
derived=src/com/android/launcher3/BubbleTextView.java compat/launcher3-internal/com/android/launcher3/BubbleTextView.java
derived=src/com/android/launcher3/CellLayout.java compat/launcher3-internal/com/android/launcher3/CellLayout.java
derived=src/com/android/launcher3/folder/Folder.java compat/launcher3-internal/com/android/launcher3/folder/Folder.java
derived=src/com/android/launcher3/folder/FolderPagedView.java compat/launcher3-internal/com/android/launcher3/folder/FolderPagedView.java
derived=src/com/android/launcher3/PagedView.java compat/launcher3-internal/com/android/launcher3/PagedView.java
derived=src/com/android/launcher3/model/ModelWriter.kt compat/launcher3-internal/com/android/launcher3/model/ModelWriter.kt
derived=src/com/android/launcher3/model/IModelWriter.kt compat/launcher3-internal/com/android/launcher3/model/IModelWriter.kt
derived=src/com/android/launcher3/model/BgDataModel.kt compat/launcher3-internal/com/android/launcher3/model/BgDataModel.kt
derived=src/com/android/launcher3/model/AllAppsList.java compat/launcher3-internal/com/android/launcher3/model/AllAppsList.java
derived=src/com/android/launcher3/widget/WidgetAddFlowHandler.java compat/launcher3-internal/com/android/launcher3/widget/WidgetAddFlowHandler.java
derived=src/com/android/launcher3/dragndrop/AddItemActivity.kt compat/launcher3-internal/com/android/launcher3/dragndrop/AddItemActivity.kt
derived=src/com/android/launcher3/dragndrop/PinItemDragListener.java compat/launcher3-internal/com/android/launcher3/dragndrop/PinItemDragListener.java
derived=src/com/android/launcher3/model/ItemInstallQueue.java compat/launcher3-internal/com/android/launcher3/model/ItemInstallQueue.java
derived=src/com/android/launcher3/model/WorkspaceItemSerializer.kt compat/launcher3-internal/com/android/launcher3/model/WorkspaceItemSerializer.kt
derived=src/com/android/launcher3/model/WorkspaceItemSpaceFinder.java compat/launcher3-internal/com/android/launcher3/model/WorkspaceItemSpaceFinder.java
derived=src/com/android/launcher3/model/tasks/AddWorkspaceItemsTask.java compat/launcher3-internal/com/android/launcher3/model/tasks/AddWorkspaceItemsTask.java
derived=src/com/android/launcher3/LauncherModel.kt compat/launcher3-internal/com/android/launcher3/LauncherModel.kt
derived=src/com/android/launcher3/model/ModelWriterFactory.kt compat/launcher3-internal/com/android/launcher3/model/ModelWriterFactory.kt
derived=src/com/android/launcher3/model/ModelTaskController.kt compat/launcher3-internal/com/android/launcher3/model/ModelTaskController.kt
derived=src/com/android/launcher3/model/ModelLauncherCallbacks.kt compat/launcher3-internal/com/android/launcher3/model/ModelLauncherCallbacks.kt
derived=src/com/android/launcher3/model/BaseLauncherBinder.java compat/launcher3-internal/com/android/launcher3/model/BaseLauncherBinder.java
derived=src/com/android/launcher3/model/LoaderTask.java compat/launcher3-internal/com/android/launcher3/model/LoaderTask.java
derived=src/com/android/launcher3/model/LoaderCursor.kt compat/launcher3-internal/com/android/launcher3/model/LoaderCursor.kt
derived=src/com/android/launcher3/model/WorkspaceItemProcessor.kt compat/launcher3-internal/com/android/launcher3/model/WorkspaceItemProcessor.kt
derived=src/com/android/launcher3/model/tasks/PackageUpdatedTask.java compat/launcher3-internal/com/android/launcher3/model/tasks/PackageUpdatedTask.java
derived=src/com/android/launcher3/model/tasks/PackageTaskFactory.kt compat/launcher3-internal/com/android/launcher3/model/tasks/PackageTaskFactory.kt
derived=src/com/android/launcher3/model/tasks/CacheDataUpdatedTask.java compat/launcher3-internal/com/android/launcher3/model/tasks/CacheDataUpdatedTask.java
derived=src/com/android/launcher3/model/tasks/ShortcutsChangedTask.kt compat/launcher3-internal/com/android/launcher3/model/tasks/ShortcutsChangedTask.kt
derived=src/com/android/launcher3/model/data/WorkspaceData.kt compat/launcher3-internal/com/android/launcher3/model/data/WorkspaceData.kt
derived=src/com/android/launcher3/DropTargetBar.java compat/launcher3-internal/com/android/launcher3/DropTargetBar.java
derived=src/com/android/launcher3/ButtonDropTarget.java compat/launcher3-internal/com/android/launcher3/ButtonDropTarget.java
derived=src/com/android/launcher3/DeleteDropTarget.java compat/launcher3-internal/com/android/launcher3/DeleteDropTarget.java
derived=src/com/android/launcher3/SecondaryDropTarget.java compat/launcher3-internal/com/android/launcher3/SecondaryDropTarget.java
derived=src/com/android/launcher3/dragndrop/ItemDeleteHandler.kt compat/launcher3-internal/com/android/launcher3/dragndrop/ItemDeleteHandler.kt
derived=src/com/android/launcher3/touch/WorkspaceTouchListener.java compat/launcher3-internal/com/android/launcher3/touch/WorkspaceTouchListener.java
derived=src/com/android/launcher3/popup/WorkspaceLongPressOptions.kt compat/launcher3-internal/com/android/launcher3/popup/WorkspaceLongPressOptions.kt
derived=src/com/android/launcher3/WorkspaceStateTransitionAnimation.java compat/launcher3-internal/com/android/launcher3/WorkspaceStateTransitionAnimation.java
derived=src/com/android/launcher3/accessibility/BaseAccessibilityDelegate.java compat/launcher3-internal/com/android/launcher3/accessibility/BaseAccessibilityDelegate.java
derived=src/com/android/launcher3/accessibility/LauncherAccessibilityDelegate.java compat/launcher3-internal/com/android/launcher3/accessibility/LauncherAccessibilityDelegate.java
derived=src/com/android/launcher3/accessibility/WorkspaceAccessibilityHelper.java compat/launcher3-internal/com/android/launcher3/accessibility/WorkspaceAccessibilityHelper.java
derived=src/com/android/launcher3/accessibility/DragViewStateAnnouncer.java compat/launcher3-internal/com/android/launcher3/accessibility/DragViewStateAnnouncer.java
derived=src/com/android/launcher3/UtilitiesKt.kt compat/launcher3-internal/com/android/launcher3/UtilitiesKt.kt
derived=src/com/android/launcher3/touch/ItemLongClickListener.java compat/launcher3-internal/com/android/launcher3/touch/ItemLongClickListener.java
derived=src/com/android/launcher3/popup/PopupItemDragHandler.kt compat/launcher3-internal/com/android/launcher3/popup/PopupItemDragHandler.kt
derived=src/com/android/launcher3/popup/PopupControllerAppIcons.kt compat/launcher3-internal/com/android/launcher3/popup/PopupControllerAppIcons.kt
derived=src/com/android/launcher3/popup/PopupControllerForExtraHomeScreenItems.kt compat/launcher3-internal/com/android/launcher3/popup/PopupControllerForExtraHomeScreenItems.kt
derived=src/com/android/launcher3/popup/PopupDataRepository.kt compat/launcher3-internal/com/android/launcher3/popup/PopupDataRepository.kt
derived=src/com/android/launcher3/popup/PopupDataSource.kt compat/launcher3-internal/com/android/launcher3/popup/PopupDataSource.kt
derived=src/com/android/launcher3/popup/PopupDataMapper.kt compat/launcher3-internal/com/android/launcher3/popup/PopupDataMapper.kt
derived=src/com/android/launcher3/graphics/GridCustomizationsProxy.java compat/launcher3-internal/com/android/launcher3/graphics/GridCustomizationsProxy.java
derived=src/com/android/launcher3/preview/PreviewSurfaceRenderer.java compat/launcher3-internal/com/android/launcher3/preview/PreviewSurfaceRenderer.java
path=src/com/android/launcher3/popup/PopupResizeStrategy.kt
path=src/com/android/launcher3/accessibility/DragAndDropAccessibilityDelegate.java
path=src/com/android/launcher3/accessibility/AccessibleDragListenerAdapter.kt
path=src/com/android/launcher3/accessibility/FolderAccessibilityHelper.java
path=src/com/android/launcher3/accessibility/WidgetResizePopupDataSource.kt
path=src/com/android/launcher3/anim/PropertyListBuilder.java
path=src/com/android/launcher3/touch/PagedOrientationHandler.java
path=src/com/android/launcher3/touch/DefaultPagedViewHandler.java
path=src/com/android/launcher3/util/EdgeEffectCompat.java
path=src/com/android/launcher3/pageindicators/PageIndicator.java
path=src/com/android/launcher3/pageindicators/PageIndicatorDots.java
path=src/com/android/launcher3/pageindicators/PaginationArrow.kt
path=src/com/android/launcher3/pageindicators/HorizontalPagerDotsView.kt
path=src/com/android/launcher3/pageindicators/HorizontalPagerDotsWithArrowsView.kt
path=src/com/android/launcher3/pageindicators/PageIndicatorDotsWithArrows.kt
path=res/layout/page_indicator_dots_with_arrows.xml
path=res/drawable/page_indicator_rounded_background.xml
path=res/drawable/ic_circle.xml
path=src/com/android/launcher3/widget/resize/ResizeFrame.kt
path=src/com/android/launcher3/widget/resize/ResizeFrameViewModel.kt
path=src/com/android/launcher3/util/compose/TestModifiers.kt
path=src/com/android/launcher3/PopupTouchHandler.kt
path=res/layout/app_widget_resize_frame_compose.xml
path=res/drawable/ic_setting.xml
path=modules/widgetpicker/annotations/src
path=modules/widgetpicker/component/src
path=modules/widgetpicker/cui_reporter/src
path=modules/widgetpicker/data/src
path=modules/widgetpicker/domain/src
path=modules/widgetpicker/event_listeners/src
path=modules/widgetpicker/shared/src
path=modules/widgetpicker/ui/src
path=modules/widgetpicker/ui_components/src
path=modules/widgetpicker/ui_data_types/src
path=modules/widgetpicker/ui_theme/src
path=modules/widgetpicker/ui_components/res
path=modules/widgetpicker/AndroidManifest.xml
path=modules/widgetpicker/ui/AndroidManifest.xml
path=modules/widgetpicker/ui_components/AndroidManifest.xml
path=modules/widgetpicker/ui_theme/AndroidManifest.xml
path=modules/composelib/src
path=modules/composelib/res
path=modules/composelib/AndroidManifest.xml
path=res/layout/drop_target_bar.xml
path=res/color/drop_target_text.xml
path=res/color/popup_shade_first.xml
path=res/color/popup_shade_second.xml
path=res/color/popup_shade_third.xml
path=res/drawable/bg_letter_list_text.xml
path=res/drawable/ic_apps.xml
path=res/drawable/ic_palette.xml
path=res/drawable/ic_widget.xml
path=res/drawable-v28/bg_celllayout.xml
path=res/color/cell_layout_bg_color.xml
path=res/drawable/deep_shortcuts_text_placeholder.xml
path=res/drawable/drop_target_background.xml
path=res/drawable/drop_target_frame.xml
path=res/drawable/drop_target_frame_hover.xml
path=res/drawable/gm_edit_24.xml
path=res/drawable/ic_add_circle_filled.xml
path=res/drawable/ic_deepshortcut_placeholder.xml
path=res/drawable/ic_remove_no_shadow.xml
path=res/drawable/ic_uninstall_no_shadow.xml
path=res/drawable/info_24px.xml
path=res/drawable/ic_widget_height_decrease.xml
path=res/drawable/ic_widget_height_increase.xml
path=res/drawable/ic_widget_width_decrease.xml
path=res/drawable/ic_widget_width_increase.xml
path=res/drawable/middle_item_primary.xml
path=res/drawable/popup_background.xml
path=res/drawable/round_rect_folder.xml
path=res/drawable/single_item_primary.xml
path=res/layout/deep_shortcut.xml
path=res/layout/deep_shortcut_container.xml
path=res/layout/system_shortcut.xml
path=res/layout/system_shortcut_content.xml
path=res/layout/system_shortcut_icon_only.xml
path=res/layout/system_shortcut_icon_only_end.xml
path=res/layout/system_shortcut_icon_only_start.xml
path=res/layout/system_shortcut_icons_container.xml
path=res/layout/system_shortcut_rows_container.xml
path=res/layout/system_shortcut_spacer.xml
path=src/com/android/launcher3/widgetpicker/NoOpWidgetPickerModule.kt
path=src/com/android/launcher3/widgetpicker/WidgetPickerConfig.kt
path=src/com/android/launcher3/widgetpicker/LauncherWidgetPickerModule.kt
path=src/com/android/launcher3/widgetpicker/WidgetPickerActivity.kt
path=src/com/android/launcher3/widget/picker/OWNERS
path=src/com/android/launcher3/widgetpicker/datasource/FeaturedWidgetsDataSource.kt
path=src/com/android/launcher3/widgetpicker/datasource/InMemoryWidgetsSearchAlgorithm.kt
path=src/com/android/launcher3/widgetpicker/datasource/WidgetsSearchAlgorithm.kt
path=src/com/android/launcher3/widgetpicker/datasource/ConfigResourceFeaturedWidgetsDataSource.kt
path=src/com/android/launcher3/widgetpicker/repository/WidgetsRepositoryImpl.kt
path=src/com/android/launcher3/widgetpicker/repository/WidgetUsersRepositoryImpl.kt
path=src/com/android/launcher3/widgetpicker/repository/WidgetAppIconsRepositoryImpl.kt
path=src/com/android/launcher3/widgetpicker/theme/LauncherWidgetPickerTypography.kt
path=src/com/android/launcher3/widgetpicker/theme/LauncherWidgetPickerTheme.kt
path=src/com/android/launcher3/widgetpicker/theme/LauncherWidgetPickerColors.kt
path=src/com/android/launcher3/widgetpicker/logging/LauncherWidgetPickerCuiReporter.kt
path=src/com/android/launcher3/widget/picker/util/WidgetPreviewContainerSizes.kt
path=src/com/android/launcher3/widget/picker/util/WidgetPreviewContainerSize.kt
path=dagger/src/com/android/launcher3/dagger/ApplicationContext.java
path=dagger/src/com/android/launcher3/dagger/LauncherAppSingleton.java
path=modules/concurrent/src/com/android/launcher3/concurrent/annotations/BackgroundContext.kt
path=modules/concurrent/src/com/android/launcher3/concurrent/annotations/Background.kt
path=src/com/android/launcher3/util/LifecycleHelper.kt
path=src/com/android/launcher3/util/compose/TextStyleFromResource.kt
path=src/com/android/launcher3/model/WidgetItem.java
path=src/com/android/launcher3/pm/ShortcutConfigActivityInfo.java
path=src/com/android/launcher3/widget/util/WidgetSizes.java
path=src/com/android/launcher3/widget/util/WidgetDragScaleUtils.java
path=src/com/android/launcher3/widget/WidgetSections.java
path=src/com/android/launcher3/PendingAddItemInfo.java
path=src/com/android/launcher3/widget/PendingAddShortcutInfo.java
path=src/com/android/launcher3/AppFilter.java
path=src/com/android/launcher3/model/WidgetsModel.java
path=src/com/android/launcher3/widget/DatabaseWidgetPreviewLoader.java
path=src/com/android/launcher3/util/ActivityLifecycleCallbacksAdapter.java
path=src/com/android/launcher3/util/ContextTracker.java
path=src/com/android/launcher3/util/XmlElement.kt
path=src/com/android/launcher3/widget/LauncherAppWidgetProviderInfo.java
path=res/layout/widget_picker_activity.xml
path=src/com/android/launcher3/model/StringCache.kt
path=res/xml/widget_sections.xml
path=res/xml/device_profiles.xml
path=res/drawable/ic_conversations_widget_category.xml
path=res/drawable/ic_note_taking_widget_category.xml
path=res/color-v31/folder_background_light.xml
path=res/color-v31/folder_preview_light.xml
path=res/color-v31/popup_shade_first.xml
path=res/color-v31/popup_shade_second.xml
path=res/color-v31/popup_shade_third.xml
path=res/color-night-v31/folder_background_dark.xml
path=res/color-night-v31/folder_preview_dark.xml
path=res/color-night-v31/popup_shade_first.xml
path=res/color-night-v31/popup_shade_second.xml
path=res/color-night-v31/popup_shade_third.xml
path=res/drawable-v28/round_rect_folder.xml
path=src/com/android/launcher3/dot/DotInfo.kt
path=src/com/android/launcher3/dot/FolderDotInfo.java
path=src/com/android/launcher3/notification/NotificationKeyData.java
path=src/com/android/launcher3/notification/NotificationGroup.java
path=src/com/android/launcher3/notification/NotificationListener.java
path=src/com/android/launcher3/notification/NotificationRepository.kt
path=src/com/android/launcher3/util/DaggerSingletonObject.java
path=src/com/android/launcher3/util/SimpleBroadcastReceiver.kt
path=modules/concurrent/src/com/android/launcher3/concurrent/annotations/LightweightBackground.kt
path=src/com/android/launcher3/util/PackageUserKey.java
path=src/com/android/launcher3/util/ContentWriter.java
path=src/com/android/launcher3/util/SQLiteTable.kt
path=src/com/android/launcher3/model/data/AppsListData.kt
path=src/com/android/launcher3/model/data/CollectionInfo.kt
path=src/com/android/launcher3/model/data/IconRequestInfo.kt
path=src/com/android/launcher3/model/ModelCursorWrapper.kt
path=src/com/android/launcher3/model/LoaderMemoryLogger.java
path=src/com/android/launcher3/ui/LauncherUiStateNotifier.kt
path=src/com/android/launcher3/ui/DefaultLauncherUiStateNotifier.kt
path=src/com/android/launcher3/util/IOUtils.java
path=src/com/android/launcher3/LauncherConstants.java
path=src/com/android/launcher3/util/ActivityResultInfo.java
path=src/com/android/launcher3/util/PendingRequestArgs.java
path=src/com/android/launcher3/widgetpicker/WidgetPickerComposeWrapper.kt
path=src/com/android/launcher3/widgetpicker/WidgetPickerComposeWrapperImpl.kt
path=src/com/android/launcher3/dragndrop/PinWidgetFlowHandler.java
path=src/com/android/launcher3/util/PersistedItemArray.kt
path=src/com/android/launcher3/util/ListStore.kt
path=src/com/android/launcher3/model/data/WorkspaceItemCoordinates.kt
path=res/layout/add_item_confirmation_activity_compose.xml
values_root=res
values_root=quickstep/res
values_root=https://android.googlesource.com/platform/frameworks/libs/systemui dynamiccolors/res @android-17.0.0_r1
release_repo=https://android.googlesource.com/platform/build/release
release_config=cp1a
flags_file=compat/launcher3/src/main/java/com/android/launcher3/Flags.java com.android.launcher3
flags_file=compat/launcher3-internal/com/android/wm/shell/Flags.java com.android.wm.shell
flags_file=compat/launcher3-internal/com/android/window/flags/Flags.java com.android.window.flags
flag=com.android.launcher3.all_apps_sheet_for_handheld ENABLED
flag=com.android.launcher3.expandable_long_press_menu DISABLED
flag=com.android.launcher3.enable_support_for_archiving ENABLED
flag=com.android.launcher3.enable_transactional_model_writer DISABLED
flag=com.android.launcher3.home_screen_edit_improvements ENABLED
flag=android.appwidget.flags.generated_previews ENABLED
derived=src/com/android/launcher3/DeviceProfile.kt compat/launcher3-internal/com/android/launcher3/DeviceProfile.kt
derived=src/com/android/launcher3/deviceprofile/DeviceProfileBuilder.kt compat/launcher3-internal/com/android/launcher3/deviceprofile/DeviceProfileBuilder.kt
derived=src/com/android/launcher3/deviceprofile/WorkspaceProfile.kt compat/launcher3-internal/com/android/launcher3/deviceprofile/WorkspaceProfile.kt
ref=src/com/android/launcher3/widget/LauncherAppWidgetHostView.kt compat/launcher3-internal/com/android/launcher3/widget/LauncherAppWidgetHostView.java
ref=protolog/src/com/android/launcher3/util/StateManagerProtoLogProxy.java compat/launcher3-internal/com/android/launcher3/util/StateManagerProtoLogProxy.java
ref=src/com/android/launcher3/Hotseat.java compat/launcher3-internal/com/android/launcher3/Hotseat.java
ref=src/com/android/launcher3/Launcher.java compat/launcher3-internal/com/android/launcher3/Launcher.java
ref=src/com/android/launcher3/LauncherAppState.kt compat/launcher3-internal/com/android/launcher3/LauncherAppState.java
ref=src/com/android/launcher3/preview/LauncherPreviewRenderer.java compat/launcher3-internal/com/android/launcher3/preview/LauncherPreviewRenderer.java
ref=src/com/android/launcher3/graphics/LauncherCustomizationProvider.kt app/src/main/java/com/malt03/caretlauncher/provider/CustomizationProvider.kt
ref=src/com/android/launcher3/LauncherSettings.java compat/launcher3-internal/com/android/launcher3/LauncherSettings.java
ref=src/com/android/launcher3/pm/UserCache.kt compat/launcher3-internal/com/android/launcher3/pm/UserCache.java
ref=src/com/android/launcher3/compat/AccessibilityManagerCompat.java compat/launcher3-internal/com/android/launcher3/compat/AccessibilityManagerCompat.java
ref=src/com/android/launcher3/util/ApiWrapper.java compat/launcher3-internal/com/android/launcher3/util/ApiWrapper.java
ref=src/com/android/launcher3/util/ApplicationInfoWrapper.kt compat/launcher3-internal/com/android/launcher3/util/ApplicationInfoWrapper.java
ref=src/com/android/launcher3/util/Executors.java compat/launcher3-internal/com/android/launcher3/util/Executors.java
ref=src/com/android/launcher3/util/LauncherBindableItemsContainer.kt compat/launcher3-internal/com/android/launcher3/util/LauncherBindableItemsContainer.kt
ref=src/com/android/launcher3/util/LooperExecutor.kt compat/launcher3-internal/com/android/launcher3/util/LooperExecutor.java
ref=src/com/android/launcher3/util/MSDLPlayerWrapper.java compat/launcher3-internal/com/android/launcher3/util/MSDLPlayerWrapper.java
ref=src/com/android/launcher3/util/ScreenOnTracker.java compat/launcher3-internal/com/android/launcher3/util/ScreenOnTracker.java
ref=src/com/android/launcher3/util/ShortcutUtil.java compat/launcher3-internal/com/android/launcher3/util/ShortcutUtil.java
ref=src/com/android/launcher3/util/PackageManagerHelper.java compat/launcher3-internal/com/android/launcher3/util/PackageManagerHelper.java
ref=src/com/android/launcher3/util/DefaultsValueProvider.kt compat/launcher3-internal/com/android/launcher3/util/DefaultsValueProvider.kt
ref=src/com/android/launcher3/dragndrop/SystemDragListener.kt compat/launcher3-internal/com/android/launcher3/dragndrop/SystemDragListener.kt
ref=modules/composelib/res/drawable/ic_chevron_left_rounded_700.xml third_party/launcher3/res-caretlauncher/drawable/ic_chevron_left_rounded_700.xml
ref=src/com/android/launcher3/util/SystemUiController.java compat/launcher3-internal/com/android/launcher3/util/SystemUiController.java
ref=src/com/android/launcher3/util/Themes.java compat/launcher3-internal/com/android/launcher3/util/Themes.java
ref=src/com/android/launcher3/util/WallpaperColorHints.kt compat/launcher3-internal/com/android/launcher3/util/WallpaperColorHints.kt
ref=src/com/android/launcher3/util/WallpaperThemeManager.kt compat/launcher3-internal/com/android/launcher3/util/WallpaperThemeManager.kt
ref=src/com/android/launcher3/util/WindowBlurState.kt compat/launcher3-internal/com/android/launcher3/util/WindowBlurState.kt
ref=src/com/android/launcher3/util/window/RefreshRateTracker.kt compat/launcher3-internal/com/android/launcher3/util/window/RefreshRateTracker.java
ref=src/com/android/launcher3/config/FeatureFlags.java compat/launcher3-internal/com/android/launcher3/config/FeatureFlags.java
ref=src/com/android/launcher3/dagger/LauncherAppModule.kt compat/launcher3-internal/com/android/launcher3/dagger/LauncherAppModule.kt
ref=src/com/android/launcher3/dagger/LauncherBaseAppComponent.java compat/launcher3-internal/com/android/launcher3/dagger/LauncherBaseAppComponent.java
ref=src/com/android/launcher3/folder/LauncherDelegate.java compat/launcher3-internal/com/android/launcher3/folder/LauncherDelegate.java
ref=src/com/android/launcher3/apppairs/AppPairIcon.kt compat/launcher3-internal/com/android/launcher3/apppairs/AppPairIcon.java
ref=src/com/android/launcher3/apppairs/AppPairIconDrawingParams.kt compat/launcher3-internal/com/android/launcher3/apppairs/AppPairIconDrawingParams.java
ref=src/com/android/launcher3/apppairs/AppPairIconGraphic.kt compat/launcher3-internal/com/android/launcher3/apppairs/AppPairIconGraphic.java
ref=shared/src/com/android/launcher3/testing/shared/TestProtocol.java compat/launcher3-internal/com/android/launcher3/testing/shared/TestProtocol.java
ref=src/com/android/launcher3/icons/LauncherIcons.kt compat/launcher3-internal/com/android/launcher3/icons/LauncherIcons.kt
ref=src/com/android/launcher3/model/data/AppPairInfo.kt compat/launcher3-internal/com/android/launcher3/model/data/AppPairInfo.java
ref=src/com/android/launcher3/model/data/FolderInfo.java compat/launcher3-internal/com/android/launcher3/model/data/FolderInfo.java
ref=src/com/android/launcher3/model/data/LauncherAppWidgetInfo.java compat/launcher3-internal/com/android/launcher3/model/data/LauncherAppWidgetInfo.java
ref=src/com/android/launcher3/model/data/PackageItemInfo.java compat/launcher3-internal/com/android/launcher3/model/data/PackageItemInfo.java
ref=src/com/android/launcher3/graphics/AutomatedIconDelegate.kt compat/launcher3-internal/com/android/launcher3/graphics/AutomatedIconDelegate.java
ref=src/com/android/launcher3/graphics/PreloadIconDelegate.kt compat/launcher3-internal/com/android/launcher3/graphics/PreloadIconDelegate.java
ref=src/com/android/launcher3/graphics/ThemeManager.kt compat/launcher3-internal/com/android/launcher3/graphics/ThemeManager.java
ref=src/com/android/launcher3/views/BaseDragLayer.java compat/launcher3-internal/com/android/launcher3/views/BaseDragLayer.java
ref=src/com/android/launcher3/views/ScrimView.java compat/launcher3-internal/com/android/launcher3/views/ScrimView.java
ref=src/com/android/launcher3/logging/FileLog.kt compat/launcher3-internal/com/android/launcher3/logging/FileLog.java
ref=src/com/android/launcher3/logging/InstanceId.java compat/launcher3-internal/com/android/launcher3/logging/InstanceId.java
ref=src/com/android/launcher3/logging/InstanceIdSequence.java compat/launcher3-internal/com/android/launcher3/logging/InstanceIdSequence.java
ref=src/com/android/launcher3/logging/StatsLogManager.kt compat/launcher3-internal/com/android/launcher3/logging/StatsLogManager.java
ref=src/com/android/launcher3/dragndrop/FolderAdaptiveIcon.java compat/launcher3-internal/com/android/launcher3/dragndrop/FolderAdaptiveIcon.java
ref=src/com/android/launcher3/dragndrop/SimpleDragLayer.java compat/launcher3-internal/com/android/launcher3/dragndrop/SimpleDragLayer.java
ref=src/com/android/launcher3/settings/NotificationDotsPreference.java app/src/main/java/com/malt03/caretlauncher/ui/home/NotificationAccessConfirmation.kt
ref=src/com/android/launcher3/model/GridSizeMigrationLogic.kt app/src/main/java/com/malt03/caretlauncher/ui/home/GridSizeMigration.kt
ref=src/com/android/launcher3/model/DbReader.kt app/src/main/java/com/malt03/caretlauncher/ui/home/GridSizeMigration.kt
ref=src/com/android/launcher3/deviceprofile/parser/DisplayOption.kt app/src/main/java/com/malt03/caretlauncher/ui/GridSpec.kt
ref=src/com/android/launcher3/ModelCallbacks.kt app/src/main/java/com/malt03/caretlauncher/ui/home/HomeController.kt
ref=src/com/android/launcher3/widget/LauncherWidgetHolder.kt app/src/main/java/com/malt03/caretlauncher/ui/home/HomeWidgets.kt
ref=src/com/android/launcher3/model/DatabaseHelper.java app/src/main/java/com/malt03/caretlauncher/ui/home/HomeWidgets.kt
ref=quickstep/src/com/android/launcher3/statehandlers/DepthController.java app/src/main/java/com/malt03/caretlauncher/ui/statehandlers/DepthController.kt
ref=quickstep/src/com/android/quickstep/util/BaseDepthControllerImpl.java app/src/main/java/com/malt03/caretlauncher/ui/statehandlers/DepthController.kt
ref=modules/widgetpicker/build.gradle.kts third_party/launcher3/modules/widgetpicker/build.gradle.kts
ref=modules/widgetpicker/Android.bp third_party/launcher3/modules/widgetpicker/build.gradle.kts
ref=modules/composelib/build.gradle.kts third_party/launcher3/modules/composelib/build.gradle.kts
ref=modules/composelib/Android.bp third_party/launcher3/modules/composelib/build.gradle.kts
ref=Android.bp third_party/launcher3/build.gradle.kts
ref=AndroidManifest-common.xml app/src/main/AndroidManifest.xml
```

## 取り込んでいないもの

| 上流のパス | 理由 |
|---|---|
| `build.gradle.kts`、`AndroidManifest.xml` | 自前のもの（`build.gradle.kts`、`CaretLauncherManifest.xml`）を置く |
| `res/` | 丸ごとは取り込まない。そのままコピーした `color/`・`drawable/`・`layout/` のファイルは上のブロックに載せ、`res-caretlauncher/` に置く。コピーしたコードが使う値は抜き出して `res-caretlauncher/` に置く（`values/strings.xml`、`values-ja/strings.xml` の `*_shape_title`、各言語の `values-*/strings.xml` の `app_info_drop_target_label`、`action_deep_shortcut`、`action_add_to_workspace`、`action_add_shortcut_to_workspace`、空き領域の長押しメニューとウィジェットの追加の `styles_wallpaper_button_text`・`widget_button_text`・`all_apps_button_label`・`out_of_space`・`msg_disabled_by_admin`、ウィジェットの長押しメニューとリサイズ枠の `remove_system_shortcut_label`・`widget_settings`・`action_increase_width`・`action_decrease_width`・`resize_handle_*`・`tap_to_show_resize_buttons`・`widget_frame_name`・`widget_resize_frame_keyboard_instruction`・`widget_resize_state`、`values/launcher3.xml` と `values-night/launcher3.xml` にまとめたフォルダ（ページ送りとページのインジケーターを含む）、ドラッグ、落とし先の枠、削除・アンインストールのボタン、長押しメニュー、キーボードのフォーカス枠、全アプリ一覧のスクロールバーと開閉のジェスチャー、ウィンドウの大きさの見積もり、ウィジェットのリサイズ枠用の attr・色・寸法・時間・スタイル、「壁紙とスタイル」連携の呼び出し元の確認の `grid_control_known_signers`、`values/widget_picker.xml` にまとめたウィジェットピッカー（`WidgetPickerActivityTheme`、色・寸法・整数・真偽値・`default_featured_widget_apps`・`filtered_components`・`WidgetSections` の styleable）、各言語の `values-*/strings.xml` の `StringCache` の文字列・`activity_not_found`・`widget_category_conversations`・`widget_category_note_taking`・`safemode_widget_error`、通知ドットの `dotted_app_label`・`disabled_app_label`・`notification_dots_service_title`・`notification_dots_title`・`title_missing_notification_access`・`msg_missing_notification_access`・`title_change_settings`、フォルダのページの `paginate_left`・`paginate_right`・`default_scroll_format`、フォルダのアイコンの読み上げの `folder_name_format_*`、フォルダの名前の `folder_hint_text`・`work_folder_name`・`folder_renamed`、ウィジェットの有無の `config_widgets_enabled`、長押しメニューの並びの `sorted_popup_types` と id の `menu_option_app_info`、`values/widget_resize_paths.xml` の2つのパス、`values/launcher3.xml` の `notificationDotColor` と `notification_dot_color_*`（`values-v31` も）と `notification_dot_outline_themed`）。抜き出した値に上流が修飾子付きのディレクトリ（`values-v31`・`values-v34`・`values-night`・`values-land`・`values-sw600dp` など）で別の値を持つものは、同じ修飾子の `res-caretlauncher/values-*/launcher3.xml` に写す（v31 以降はシステムのダイナミックカラーを指すので、写さないとテーマの色に追従しない）。`WidgetPickerActivityTheme` の夜の版は `values-night/widget_picker.xml`。抜き出した値はマージの対象外で、`scripts/check-upstream.py` が上流（`values_root=`）と突き合わせる |

## 手を入れたファイル

なし。

## 互換層で受け止めている依存

`compat/launcher3-internal/`（`:launcher3` モジュールに含めてビルドする）にある。`iconloaderlib` も使う `Flags` と `UserType` だけは、別モジュールの `compat/launcher3/` にある（分け方は docs/launcher3-porting.md の「置き場所と記録」）。

| クラス | 使っているファイル |
|---|---|
| `com.android.launcher3.Utilities`（`mapRange`） | `anim/KeyboardInsetAnimationCallback.java` |
| `com.android.launcher3.CellLayout`（上流と同じく `ViewGroup` で、ホームの1ページとフォルダのページになる。自分で測って並べて描き、子の `ShortcutAndWidgetContainer` にアイテムを持つ。ホットシートの寸法、セルの位置の変換、アクセシブルなドラッグ（Tex-44r9）、ホットシートへの移し替えは削った。ホームのページはアプリの `HomeScrollView` が縦スクロールに入れ、セルの大きさ（`setCellDimensions`）と高さを渡す。コンテナは互換の `Workspace`（`CellLayoutContainer`、1ページ）） | `celllayout/ReorderAlgorithm.java`、`celllayout/ViewCluster.kt`、`celllayout/ReorderPreviewAnimation.kt`、`folder/PreviewBackground.java` |
| `com.android.launcher3.model.data.ItemInfo`、`ItemInfoWithIcon`、`WorkspaceItemInfo`、`FolderInfo`、`AppPairInfo` | `util/GridOccupancy.java`、ドラッグ、`folder/PreviewItemManager.java`。`ItemInfoWithIcon.newIcon` は元の処理を写した。上流の BgDataModel と同じく、ホームのモデルはこれらの ItemInfo そのもので（アプリ側の `data/HomeItemInfo.kt` と `HomeModel`）、View の tag にも ItemInfo が入る。無効の状態（`FLAG_DISABLED_*`、`isDisabled`、`isDisabledVersionLower`、`disabledMessage`）とショートカットからの更新（`updateFromDeepShortcutInfo`）、コピーコンストラクタと `clone` は上流から移した。アプリのショートカットは上流と同じく `WorkspaceItemInfo` のまま持ち、`ShortcutKey.fromItemInfo` で見分ける |
| `com.android.launcher3.LauncherAnimUtils`（`VIEW_TRANSLATE_X`、`VIEW_TRANSLATE_Y`） | `util/MultiTranslateDelegate.java` |
| `com.android.launcher3.Workspace`（`REORDER_TIMEOUT`） | `celllayout/ReorderPreviewAnimation.kt` |
| `com.android.launcher3.util.window.RefreshRateTracker`（`getSingleFrameMs`。ディスプレイのリフレッシュレートから計算） | `anim/SpringAnimationBuilder.java` |
| `com.android.launcher3.folder.Folder`、`FolderIcon`、`FolderPagedView`、`PagedView`、`LauncherDelegate` | フォルダのアニメーション、プレビュー、ドロップ（`folder/` 以下）、キーボードのフォーカス枠（`keyboard/`）。`Folder` は上流と同じく `AbstractFloatingView`（`TYPE_FOLDER`）で、フォルダのアイコンごとに1つ持ち、開いている間だけドラッグレイヤーに置く。開閉（`animateOpen`、`handleClose`、`animateClosed`、`closeComplete`）、外側のタッチで閉じる処理、ドラッグ元（`startDrag`、`onDragStart`、`onDropCompleted`、`notifyDrop`）、中身の出し入れ（`addFolderContent`、`removeFolderContent`）を `Folder.java` から、アイテムの View の作成と並べ方（`bindItems`、`createNewView`、`arrangeChildren`）とフォーカス枠、ページ送りとページのインジケーターを `FolderPagedView.java` から移した。フッターは `res-caretlauncher/layout/folder_footer.xml`（上流の `user_folder_icon_normalized.xml` のフッター。名前の欄 `FolderNameEditText` を含む）を `Folder` が読み込む。名前の編集（`startEditingFolderName`、`onBackKey`、`onEditorAction`、`onFocusChange`、`showLabelSuggestions`、`onBackInvoked`、編集中の外側のタッチ）と候補（`updateItemLocationsInDatabaseBatch`、`FolderIcon.onDrop` の `setLabelSuggestion`）は上流から移し、記録だけを削った。上流は名前の編集を終えるとキーボードを隠すが、アプリの `HomeFolder.onBackKey` がキーボードを検索欄に戻す。タッチで開いたときに上流はフォルダ自身にフォーカスを置くが、アプリのフォルダはタッチではフォーカスを取らない（`HomeFolder.requestFocus`）ので、名前の欄にも行かず、検索欄に残る。開いたフォルダの置き場所は上流と同じく `centerAboutIcon` が `ActivityContext.getFolderBoundingBox` と `updateOpenFolderPosition` で決め、アプリの `HomeActivityContext` がそれを上書きする（ホームの見えている部分のうち検索欄の上、ページの余白の内側。`DeviceProfile.getAbsoluteOpenFolderBounds` はない）。そこに収まらないフォルダは、行数・列数を変えずにフォルダ全体を左上を中心に一律に縮める（`mFitScale`。開閉のアニメーションは上流が縮めないフォルダで計算しているので、フォルダの拡大率を 1 から縮めた値まで一緒に動かす `playFitScaleAnimation`）。キーボードが戻って範囲が変わると、ドラッグ中でなければ `HomeFolder` が置き直す（`placeAgain`）。システムのジェスチャーの領域（`BaseDragLayer.mSystemGestureRegion`）は、ウィンドウのインセットがアプリのルートで止まるので、上流と同じ値（必須のジェスチャーの領域）をアプリが設定する。アイテムの View は上流と同じく `FolderPagedView.createNewView` が `folder_application.xml` から作る（`ViewCache` での使い回しはない）。`LauncherDelegate` の `beginDragShared` と `replaceFolderWithFinalItem` はアプリが上書きする。アプリ側の `HomeFolder` が `Folder` を継承し、フォーカスをタッチでは取らないことは `HomeFolder` が決める。`FolderIcon` のプレビュー描画、`onDrop`、`performCreateAnimation` などは `FolderIcon.java` から移した |
| `com.android.launcher3.BubbleTextView`、`apppairs.AppPairIcon` | フォルダのアニメーションと、アイコンの View。上流と同じくレイアウトから作る（ホームは `app_icon.xml`、フォルダの名前は `folder_icon.xml`、フォルダの中は `folder_application.xml`、全アプリ一覧は `all_apps_icon.xml`）。大きさと文字の大きさはコンストラクタがデバイスプロファイルから読む。壁紙の上の名前は `views/DoubleShadowBubbleTextView.java`（そのままのコピー）が2重の影で描く。壁紙の上の検索結果だけはアプリの `res/layout/search_result_icon.xml`（`all_apps_icon.xml` のセルに `BaseIcon.Workspace` の文字）を `BaseAllAppsAdapter.setIconLayout` で渡す。アイコンの描画（`setIcon`、`setIconVisible`）、縦の中央寄せ（`onMeasure`、`setCenterVertically`）、並び替えの揺れ（`Reorderable`）は `BubbleTextView.java` から、`FolderIcon` の中央寄せ（上流と同じく `FrameLayout` で、名前の View（`folder_icon.xml` の `folder_icon_name`）の文字の高さから測る）と `Reorderable` は `FolderIcon.java` から移した。`FolderIcon.inflateIcon` も上流から移した（フォルダを作って結び付けるのはアプリ）。ホームのセルの中での縦の位置は上流と同じく `ShortcutAndWidgetContainer.measureChild` が `cellYPaddingPx` で決め、`WorkspaceProfile.iconCenterVertically` のときだけアイコンとフォルダが自分で中央に寄せる。名前を隠すときは、上流と同じくデバイスプロファイルが文字の大きさとアイコンとの間隔を 0 にする |
| `com.android.launcher3.Launcher`、`Workspace`、`Hotseat`、`views.ScrimView` | フォルダの背景の暗転と縮小、`Launcher.getLauncher` と `instanceof Launcher`（`folder/`、`shortcuts/DeepShortcutView.java`）。上流と同じく `Launcher` が `ActivityContext` で、アプリ側の `HomeActivityContext` が継承する。`Activity` ではなく、`startActivitySafely`（アプリまたはアプリのショートカットを起動する）、`getDragLayer`、`getWorkspace`、`getHotseat`、`getScrimView`、`getAccessibilityDelegate`、`getStatsLogManager`、`getModel` だけを持つ。`Workspace` はホームのグリッドを、`Hotseat` は検索フィールドを包み、`isFinishedSwitchingState` と `persistRemoveItemsByMatcher`（更新が必要なショートカットのダイアログの「削除」）を持つ |
| `com.android.launcher3.LauncherModel`、`logging.StatsLogManager` | `shortcuts/DeepShortcutView.java`、`touch/ItemClickHandler.java`。`LauncherModel` は `updateAndBindWorkspaceItem` だけのインターフェースで、アプリ側が実装する。`LauncherAccessibilityDelegate` は上流から削った互換クラス（`derived=`）で、`Launcher` が作る。`StatsLogManager` は何も記録しない（上流もクイックステップのない構成では `NoOpLoggerModule` で何も記録せず、記録先の statsd と `InteractionJankMonitor` はシステムのアプリにしか使えない） |
| `com.android.launcher3.views.BaseDragLayer`、`views.ActivityContext`、`DeviceProfile` | フォルダの配置と寸法、ドラッグ、長押しメニュー。`BaseDragLayer` は元と同じく `InsettableFrameLayout` を継承し、タッチコントローラーの振り分け（開いている `AbstractFloatingView` を先に、次にドラッグ）を `BaseDragLayer.java` から移した。ホームの上に重ねた層なので、タッチは親から渡してもらう。ホームの上に重ねた層なので、層の外の View は親を通して座標を変換する。アプリは `BaseDragLayer` を継承した `dragndrop.DragLayer` の互換クラスを置き、こちらに `DragLayer.java` のドロップアニメーション（`animateViewIntoPosition`、`animateView`、`playDropAnimation`、`clearAnimatedView`）を移した。`Launcher` の互換クラスは上流と同じく `getDragLayer()` で `DragLayer` を返す。`DeviceProfile` は、フォルダの寸法（`FolderProfile`）、ホームのアイコンサイズ（`WorkspaceProfile`）、使える高さ（`DeviceProperties`）だけ |
| `com.android.launcher3.graphics.ThemeManager` | アイコンのテーマの有無と形状（アプリのアイコン読み込みが設定する）、アイコンとフォルダの形。アイコンの形は選んだアイコン形状のパスから `ShapeDelegate.pickBestShape` で、フォルダの形は `folderRadiusRatio` から作る（`ThemeManager.parseIconState` と同じ） |
| `com.android.launcher3.ShortcutAndWidgetContainer`（`ViewGroup`。セルの寸法、`getChildAt(cellX, cellY)`、`setupLp`、`measureChild`（ウィジェットの余白とアイコンのセルの余白はデバイスプロファイルから）、`layoutChild`、フォーカスした子を画面に入れる処理などを `ShortcutAndWidgetContainer.java` から移した。上流と同じく `CellLayout` が作って子に持つ） | `CellLayout`、`dragndrop/DragLayer`、フォルダのアニメーション（`folder/IconAnimationData.kt`） |
| `util.Themes`、`model.data.FolderInfo` | フォルダのアニメーションと `FolderGridOrganizer` |
| `com.android.launcher3.icons.IconCache`（`derived=`。`BaseIconCache` を継承し、アイコンを SQLite の `app_icons.db` とメモリに持つ）、`LauncherAppState`（`setIconCache` でアプリが作ったものを渡す。`getModel` は作られているホームの `Launcher.getModel` で、`pm/PinRequestHelper.java` が使う） | `folder/PreviewItemManager.java`、`popup/PopupPopulator.java`、アプリのアイコン読み込み（`AppIconLoader`。アプリのアイコンは `getTitleAndIcon`、ショートカットは `getShortcutIcon`、起動後の最初の表示のあとに LoaderTask と同じく `IconCacheUpdateHandler` で DB を更新、パッケージの変化で `updateIconsForPkg` / `removeIconsForPkg`、テーマの切り替えで `updateIconParams`） |
| `com.android.launcher3.icons.LauncherIcons`（`BaseIconFactory` のプール。アイコンの密度・大きさ・テーマは InvariantDeviceProfile と ThemeManager の代わりにアプリが渡す） | `IconCache` |
| `model.data.AppInfo`、`model.data.PackageItemInfo`（`IconCache` が引くのに使うメンバーだけ）、`Utilities`（`trim`、`postAsyncCallback`）、`util.Themes`（`getColorAccent`）、`util.ApplicationInfoWrapper`（`ApplicationInfo` から作るコンストラクタ） | `icons/CacheableShortcutInfo.kt`、`IconCache` |
| `com.android.launcher3.allapps.AllAppsStore`（アプリの配列と更新の通知だけ。アプリが `setApps` で渡す）、`model.data.AppInfo`（`sectionName`、`LauncherActivityInfo` からのコンストラクタ（停止中の状態だけ）、`COMPONENT_KEY_COMPARATOR`）、`pm.UserCache`（`getSerialNumberForUser` を `UserManager` に聞く）、`testing.shared.TestProtocol`（`SCROLL_FINISHED_MESSAGE` だけ。`AccessibilityManagerCompat.sendTestProtocolEventToTest` は何もしない）、`DeviceProfile.AllAppsProfile`（列数、セルの高さ、アイコンと文字の大きさ）、`ActivityContext`（`getAllAppsItemLongClickListener`、`startActivitySafely` の既定）、`BubbleTextView`（`DISPLAY_ALL_APPS`、`reset`、`applyFromApplicationInfo`、`verifyHighRes`、`reapplyItemInfo` を上流から移した）、`model.data.ItemInfo`（`appTitle`） | 全アプリ一覧（`allapps/`、`FastScrollRecyclerView.java`、`views/RecyclerViewFastScroller.java`） |
| `com.android.launcher3.util.WallpaperColorHints`（Dagger の代わりにアプリで1つ。登録はすぐメインスレッドで）、`util.WallpaperThemeManager`（ライフサイクルのコールバックは自前で書き、作り直しのフラグは保存しない）、`util.Themes`（`getActivityThemeRes`、`getAttrBoolean`）。`AppTheme` の各スタイルは `res-caretlauncher` で名前だけ宣言し、中身はアプリの `res/values/themes.xml` が上書きする | 壁紙の色のヒントでテーマを選び、壁紙の上の文字（検索結果）の色と影、システムバーのアイコンの明暗を決める（`LauncherActivity`） |
| `com.android.launcher3.Utilities`（`dpiFromPx`）、`R.dimen.taskbar_size`（上流の既定の 0dp）、`max_width_and_height_of_small_display_cutout` | `util/window/WindowManagerProxy.java`（`derived=`。`display/LauncherDisplayInfo.kt` と `InvariantDeviceProfile`（`derived=`）が各向きの見積もりからグリッドを選び、アプリの `GridSpec` が同じく一番小さい大きさからホームの行数を決める） |
| `com.android.launcher3.util.Executors`（`MODEL_EXECUTOR`・`UI_HELPER_EXECUTOR`・`MAIN_EXECUTOR`・`ORDERED_BG_EXECUTOR`） | `IconCache` のスレッド、長押しメニューのショートカットの問い合わせ（`PopupContainerWithArrow`）、`dragndrop/DragView.java`、ウィジェットピッカー |
| `com.android.launcher3.Flags` | `iconloaderlib`（`third_party/systemui/`）、`shapes/ShapesProvider.kt`、ドラッグ、フォルダ、`keyboard/`（`enableFocusOutline` は bp1a で有効）、全アプリ一覧（`letterFastScroller` はどのリリース設定にもなく、既定の無効） |
| `com.android.launcher3.LauncherSettings`、`BuildConfig`、`dagger/`、`logging/`、`graphics.PreloadIconDelegate`、`graphics.AutomatedIconDelegate`、`apppairs/`、`widget.LauncherAppWidgetHostView` | ドラッグと `folder/PreviewItemManager.java`。CaretLauncher で起きない場合（App Pair、インストール中のアプリなど）は何もしないか、通らない |
| `com.android.launcher3.popup.PopupContainer`、`PopupContainerWithArrow`、`SystemShortcut`、`popup.PopupDataProvider`、`util.ApplicationInfoWrapper`、`util.ShortcutUtil`、`logging.FileLog`、`anim.PendingAnimation`、`compat.AccessibilityManagerCompat`、`com.android.wm.shell.Flags` | 長押しメニュー（`popup/ArrowPopup.java`、`AbstractFloatingView.java`、`popup/PopupPopulator.java`）。システムショートカットとアプリのショートカットの行を出す経路のメソッドを元のファイルから移した。ショートカット数は Launcher3 のモデルが裏で持つ代わりに、メニューを開くときに同じ条件で問い合わせる。Compose 版のメニュー（`Flags.expandableLongPressMenu` はリリース設定で無効）は持たない。`PopupItemDragHandler` と `LauncherPopupItemDragHandler` は上流から削った互換クラス（`derived=`）。`shortcuts/DeepShortcutView.java` はそのままコピーし、追加ボタンとバッジ付きのコピーは `Launcher` の互換クラス（`getAccessibilityDelegate().addToWorkspace`、`getModel().updateAndBindWorkspaceItem`）を通してアプリが受ける。`BubbleTextView` は元と同じく `TextView` を継承し、`IconViewController` を実装する |
| `com.android.launcher3.util.MSDLPlayerWrapper`（Dagger の代わりに `INSTANCE.get(context)` でアプリに1つのプレイヤーを返す。履歴の dump は持たない） | ドラッグのハプティック（`CellLayout`、`HomeWorkspace`、`ButtonDropTarget`。`msdllib` は `third_party/systemui/msdllib/`） |
| `com.android.users.UserType` | `iconloaderlib`（`third_party/systemui/`） |
| `popup.PopupDataProvider`（通知ドットの `getDotInfoForItem` と更新（`updateNotificationDots`）を上流から移した。Dagger の代わりにアプリが通知のリポジトリと `AllAppsStore` を渡し、`closeOnDestroy` の代わりに `close` を呼ぶ）、`dagger.ActivityComponent`（`AllAppsStore` を1つ持つ。上流の `@ActivityContextSingleton`）、`allapps.AllAppsStore`（`registerIconContainer`・`updateNotificationDots`）、`util.LauncherBindableItemsContainer`（`ItemOperator` と `mapOverItems` だけ）、`views.ActivityContext`（`getContent`・`getDotInfoForItem`）、`folder.Folder`（`mapOverItems`）、`model.data.FolderInfo`（`anyMatch`）、`BubbleTextView`・`folder.FolderIcon`（ドットの描画・`applyDotState`・`updateDotInfo`・`setForceHideDot` を上流から移した）、`graphics.ThemeManager`（`getIconShapeInfo`。選んだ形状のパスから）、`util.ShortcutUtil`（`getShortcutIdIfPinnedShortcut`・`getPersonKeysIfPinnedShortcut`）、`model.data.WorkspaceItemInfo`（`getPersonKeys`。システムアプリでないので常に空）、`util.SettingsCache`（`derived=`）、`dagger.LauncherAppModule`（`SettingsModule` の通知ドットの既定値、`@LightweightBackground(UI)` の `UI_HELPER_EXECUTOR`）、`Utilities`（`EMPTY_STRING_ARRAY`） | 通知ドット（`notification/`、`dot/`）。`NotificationListener` はアプリのマニフェストに上流と同じく宣言する |
| `com.android.launcher3.dagger.LauncherAppComponent`（r1 の `src_no_quickstep` 版。r2 で消え、quickstep 版を `ref=` で追う）、`LauncherBaseAppComponent`（ウィジェットピッカーが使う `getScreenOnTracker`・`getIDP`・`getWidgetPickerComposeWrapper` と、フォルダ名の候補の `getFolderNameSuggestionLoader` だけ）、`LauncherAppModule`（`LauncherWidgetPickerModule` と、移植していないモジュールの代わりの `CaretLauncherAppModule`。`@Background` は `Executors.ORDERED_BG_EXECUTOR`、グリッドとアイコンのキャッシュとモデルは `LauncherAppState` から）、`LauncherComponentProvider`（`derived=`） | ウィジェットピッカー（`widgetpicker/`）とフォルダ名の候補（`folder/FolderNameSuggestionLoader.kt`）。Dagger は KSP で生成する |
| `com.android.launcher3.BaseActivity`、`dragndrop.SimpleDragLayer`、`util.SystemUiController`、`util.ScreenOnTracker`、`util.WindowBlurState`、`util.ApiWrapper`（`createFadeOutAnimOptions`）、`InvariantDeviceProfile`（グリッドの列・行と、ホームを出す画面・向きごとのデバイスプロファイル `supportedProfiles`。今の画面の分は上流と同じ `getBestMatch` で選ぶ。行数・ホームを出す画面・検索欄の高さ・ラベルの設定は、アプリが `HomeGrid` で渡す。コンストラクタでは作らず、ホームが作られるときに `GridSpec` が `initGrid` を呼ぶ。ホームより先にピッカーが作られたときは `GridInitializer` が呼ぶ。構成の変化やラベルの設定の変化では、Activity が `onConfigChanged` を呼び、同じ `GridInitializer` で作り直してリスナーに伝える）、`DeviceProfile`（`inv`、セルの大きさ、ウィジェットの余白） | `widgetpicker/WidgetPickerActivity.kt` |
| `com.android.launcher3.Launcher`（`ACTIVITY_TRACKER`。`Launcher` は Activity でないので `ContextTracker.ActivityTracker` の代わりに `isStarted` を見る `ContextTracker`）、`widget.PendingAddWidgetInfo`（`derived=`）、`model.data.LauncherAppWidgetInfo`（中身はなく、ホームのウィジェットのアイテム `WidgetItemInfo` が継承する） | ピッカーの「追加」（`WidgetPickerAddItemListener`）。ホームは `LauncherAccessibilityDelegate.addToWorkspace` で受け、`Launcher.addAppWidgetFromDrop` と同じく bind・設定画面・配置をする。ピッカーからのドラッグ（`WidgetPickerDragItemListener`、`dragndrop/BaseItemDragListener.java`、`PendingItemDragHelper`）には、`Launcher` の `getRotationHelper`・`getIntent`・`setIntent`・`addPendingItem` と、StateManager の代わりの `goToNormalState`、`Workspace` の `estimateItemSize`・`estimateItemPosition`（ホームのグリッドの `CellLayout` で見積もる）を足した。落とし先は `HomeWorkspace.onDropExternal` が上流と同じく `PendingAddItemInfo` を受け、`Launcher.addPendingItem` に渡す |
| `com.android.launcher3.pm.UserCache`（プロファイル、種類（`LauncherApps.getLauncherUserInfo`）、休止中か。キャッシュは持たずに毎回聞く。ユーザーの変化（`getUserChanges`）は上流と同じプロファイルのブロードキャストを `UI_HELPER_EXECUTOR` で受け、前の状態と比べて変わったものを通知する）、`util.LooperExecutor`（Guava の代わりに `AbstractExecutorService`。優先度の引き上げはない）、`util.Preconditions`（`derived=`）、`config.FeatureFlags`（`IS_STUDIO_BUILD` は false。`PageIndicatorDots` の `FOLDABLE_SINGLE_PAGE` は上流と同じく無効）、`widget.WidgetManagerHelper`（`derived=`）、`dragndrop.PinShortcutRequestActivityInfo`（`derived=`）、`icons.IconCache`（`getTitleNoCache`）、`icons.LauncherIcons`（`obtain(Context)` はアイコンのキャッシュのプールから）、`Utilities`（`ATLEAST_T`・`ATLEAST_U`・`isBinderSizeError`・`allowBGLaunch`）、`model.data.ItemInfo`（`dumpProperties`） | `widgetpicker/repository/`、`model/WidgetsModel.java`、`widget/DatabaseWidgetPreviewLoader.java`、`model/WidgetItem.java`、`pm/ShortcutConfigActivityInfo.java` |
| `com.android.launcher3.widget.LauncherAppWidgetHostView`（`AppWidgetHostView` を継承し、長押しの判定、既定の余白を付けないこと（`NavigableAppWidgetHostView.setAppWidget`）、ドラッグの種類・範囲だけ。`getScaleToFit` は常に 1）、`ShortcutAndWidgetContainer.measureChild` のウィジェットの余白（`WorkspaceProfile.widgetPadding`）、`model.data.ItemInfo`（`minSpanX`、`minSpanY`）、`Utilities`（`pointInView`）、`com.android.window.flags.Flags`（`showHomeBehindDesktop`） | `graphics/DragPreviewProvider.java`、`CheckLongPressHelper.java`、アプリのウィジェット |
