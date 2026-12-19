# レビュー結果（3d26758〜f6ceea6）

（レビューを担当したエージェントの報告の原文）

前提: 上流は `$TMPDIR/caretlauncher-upstream/` のキャッシュ（Launcher3 の android-17.0.0_r1 と r2、build/release）を使い、ネットワークには出ていません。`python3 scripts/check-upstream.py third_party/launcher3` は「matches android-17.0.0_r2」で通りました。`derived=` のうち DeviceProfile.kt、DeviceProfileBuilder.kt、WorkspaceProfile.kt、ItemDeleteHandler.kt は上流 r2 と全体を diff しました。InvariantDeviceProfile.java、Utilities.java、FolderIcon.java、wm/shell/Flags.java は、このコミット範囲の差分を読みました。ビルドとエミュレータでの確認はしていません。コードは読むだけで、ファイルは変更していません。

---

## 指摘

### 1. 【直すべき】ウィジェットの追加・ドロップ・サイズ変更で NPE になる見込みが高い
- **場所**:
  - `compat/launcher3-internal/com/android/launcher3/widget/util/WidgetSizeHandler.kt:117`
  - `compat/launcher3-internal/com/android/launcher3/InvariantDeviceProfile.java:377-382`（`setDeviceProfile`）
  - `app/src/main/java/com/malt03/caretlauncher/ui/home/HomeActivityContext.kt:75, 238`
- **何が問題か**:
  - 3d26758 の r2 マージで、`getWidgetSizeOptions` が `context.resources` から上流 r2 の `idp.displayInfo.context.resources` に変わりました。
  - この `idp` は Dagger 経由の `LauncherAppState.getIDP()`（`new InvariantDeviceProfile()`）です。このインスタンスは `initGrid` を一度も通りません。`initGrid` を通るのは `GridSpec.from` が作る別のインスタンスだけです。
  - グローバルの IDP は `setDeviceProfile` を受けるだけで、`displayInfo` は null のままです。
  - そのため、次の箇所から呼ばれたときに Kotlin 側の `.context` で NPE になるはずです。
    - `Launcher.java:753`（`getDefaultSizeOptions`）
    - `Launcher.java:627`、`Workspace.java:1169`、`Workspace.java:1832`（`updateSizeRanges`。UI_HELPER_EXECUTOR 上で実行されるので、プロセスが落ちます）
  - 1ff2d17 で状況がさらに分かれました。`setDeviceProfile` は `deviceProfile.inv = this` をやめ、`numColumns`/`numRows` だけをグローバルへ写すようになりました。いまはプロファイルの `inv`（初期化済みの別インスタンス）と、アプリ全体の IDP（列と行だけ）の2つが並んでいます。上流は IDP が1つです。
- **根拠**: 上流 r2 の `WidgetSizeHandler.getWidgetSizeOptions` は、`initGrid` 済みの唯一の IDP を前提にしています（`InvariantDeviceProfile.java:223` の `this.displayInfo = displayInfo`）。
- **直し方の案**:
  - 本筋は、IDP を1つにすることです。`GridSpec.from` が `LauncherAppState.getIDP()` に `initGrid` するか、`setDeviceProfile` でプロファイルの `inv` の状態（少なくとも `displayInfo`）を取り込みます。
  - ただし、プレビュー（`HomePreviewRenderer`）はアプリの IDP を書き換えない方針なので、プレビュー用は別インスタンスのまま残す必要があります。
  - 実機かエミュレータで、ピッカーからの追加・ドロップ・リサイズを一度確認してください（チケットに記録があるのはドラッグの確認だけでした）。

### 2. 【検討】ウィジェットの余白の計算が、上流のプロファイルと二重になった
- **場所**: `compat/launcher3-internal/com/android/launcher3/ShortcutAndWidgetContainer.java:113-117, 132-137, 257-278`（`getWidgetPadding`）
- **何が問題か**:
  - `WorkspaceProfile.widgetPadding` の計算を、ここで書き写しています。理由のコメントは「there is no DeviceProfile to hold it」ですが、この変更で本物の `WorkspaceProfile` が入ったので、理由が成り立たなくなりました。
  - `WidgetSizes`（path=）と `LauncherAppWidgetProviderInfo.initSpans` は、プロファイルの `getWidgetPadding()` を読みます。いまは式が同じなので値は一致しますが、出どころが2つあります。
- **根拠**: 上流 r2 の `ShortcutAndWidgetContainer.measureChild`/`setupLp` は `dp.getWorkspaceProfile().getWidgetPadding()` を使います。
- **直し方の案**: 上流どおり `mActivity.getDeviceProfile().getWorkspaceProfile().getWidgetPadding()` に戻し、`getWidgetPadding` と `MIN_WIDGET_PADDING_DP` は削除します。

### 3. 【検討】アイコンを縦の中央に置く仕組みが、上流のプロファイルを使わずに強制されている
- **場所**:
  - `compat/launcher3-internal/com/android/launcher3/folder/FolderIcon.java:515-517`（`shouldCenterIcon = true`）
  - `ShortcutAndWidgetContainer.java:141-142`
  - `app/.../ui/home/HomeItemViews.kt:32`
- **何が問題か**:
  - r2 のレスポンシブ グリッドでは、縦向きは `iconCenterVertically = isVerticalLayout`（false）です。中央へ寄せるのは `cellYPaddingPx`（(cellHeight − 中身の高さ)/2）の役目です。
  - こちらは `cellYPaddingPx` を捨て、FolderIcon で `true` を決め打ちしています。
  - 以前は自前の DeviceProfile が `iconCenterVertically=true` を返していたので、今回の移行で決め打ちに変わった形です。印は付いていますが、上流のプロファイルが入ったいまは不要な差分です。
- **根拠**: 上流 r2 の `ShortcutAndWidgetContainer.measureChild` 178-182 行と、`WorkspaceProfile` の `cellYPaddingPx` の計算（compat の 305-310 行）。
- **直し方の案**:
  - 上流の `cellYPaddingPx` の分岐を戻し、FolderIcon と BubbleTextView はプロファイルの値のままにします。
  - 名前を隠したときも `cellContentDimensions` の高さで中央に寄るので、見た目は変わらないはずです（未確認）。

### 4. 【検討】UPSTREAM.md の GridSpec の `ref=` が、実際の写し元と合っていない
- **場所**: `third_party/launcher3/UPSTREAM.md:518`（`ref=src/com/android/launcher3/InvariantDeviceProfile.java app/.../GridSpec.kt`）
- **何が問題か**: GridSpec はもう IDP の処理を写していません。いま写しているのは次の2つです。
  - `GridSpec.kt:203-220`: 上流 r2 の `deviceprofile/parser/DisplayOption.kt` の `determineGridSizeInDPs`（119-135 行の最小サイズのループ。「For split displays, take half width per page」まで同じ）
  - `GridSpec.kt:159-161`: `DeviceProfileBuilder` の `availableResponsiveHeight` の式

  これらが上流で変わっても、`check-upstream.py --to` は差分を出しません。
- **根拠**: docs/launcher3-porting.md の更新手順2（`ref=` は書き写した元の上流差分を出すためのもの）。
- **直し方の案**: `ref=src/com/android/launcher3/deviceprofile/parser/DisplayOption.kt app/.../GridSpec.kt` を足します（`DeviceProfileBuilder.kt` は derived= で追っているので、どちらでも構いません）。IDP の行は外すか残すかを判断してください。

### 5. 【軽微】行の数え方の入力が、DeviceProfileBuilder と少しずれている
- **場所**: `app/.../ui/GridSpec.kt:161-168`
- **何が問題か**: `countRows` は、`DeviceProfileBuilder` と次の2点で入力が違います。
  - **縦横比**: こちらは使える領域（2パネルなら幅の半分）から出しています。ビルダーは `widthPx/heightPx`（窓全体。2パネルなら両方）から出します。
  - **セル spec の高さ**: こちらは `availableHeightPx` で引いています。ビルダーは `deviceProperties.heightPx` で引きます。

  いまの fallback の spec では結果は変わりません。workspace の spec はグループが1つ、cell spec は `maxAvailableSize=9999dp` で、縦横のどちらでもアイコンは 52dp だからです。ただ、spec が変わると、数えた行数と実際のセルがずれる余地があります。
- **直し方の案**: ビルダーと同じ式（窓全体の縦横比と `heightPx`）にそろえるか、わざと違えている理由をコメントに書きます。

### 6. 【軽微】derived= の中に、印のない変更がある
- `compat/.../deviceprofile/DeviceProfileBuilder.kt:298-299`: 上流の `hotseatProfileInitialValues.isQsbInline` を `false` に置き換えていますが、`CaretLauncher:` の印がありません（引数コメントの位置もずれています）。
- `compat/.../Utilities.java:277-289`: 足した `pxFromSp`×2 と `getIconSizeWithOverlap` について。
  - 上流（r2 の 500-511 行。`getNormalizedIconDrawablePadding` より後ろ）と違い、`getIconVisibleSizePx` と `getNormalizedIconDrawablePadding` の間に置かれています。
  - `ICON_OVERLAP_FACTOR` は上流の static import の代わりに、完全修飾名に書き換えられています。
  - import も上流の位置ではありません。

  3方向マージで衝突しやすくなるので、上流の順と書き方に寄せることを勧めます（ただし Utilities は以前から import の順が崩れています）。
- `compat/.../dragndrop/ItemDeleteHandler.kt:2`: 上流 r2 は「Copyright (C) 2026」ですが、こちらは「2025」です（ライセンスのヘッダーは上流のままにする決まり）。47-48 行の KDoc からアプリペアの文を削った部分にも印がありません。

### 7. 【軽微】docs やコメントに、r2 で消えた上流の名前が残っている
- **場所**:
  - `docs/launcher3-porting.md:57`（`getPredefinedDeviceProfiles`、`filterByColumnCount`、`invDistWeightedInterpolate`）と `:58`（`invDistWeightedInterpolate`）
  - `docs/spec.md:221`（`filterByColumnCount`）
  - `GridSpec.kt:197`
  - `GridSizeMigration.kt:36`
- **根拠**: r2 の `src/` にはこれら3つの名前がありません（r1 にはあります）。r2 では `InvariantDeviceProfile.parseWeightedPredefinedDisplayOption` と `DisplayOption.kt`（`determineGridSizeInDPs` など）に移っています。
- **直し方の案**: r2 の名前に書き直します。

### 8. 【軽微】spec.md の「行数だけが Launcher3 と違う」という書き方が不正確
- **場所**: `docs/spec.md:230`（「it is the only part of the sizes that differs from Launcher3」）
- **何が問題か**: 実際には、このほかにも次の点が上流と違います。
  - 分割画面で分割前の高さを使う（236 行）
  - 名前を隠すとフォルダの名前も隠し、セルを正方形にする
  - 2パネルで全アプリ一覧が1パネル分の列になる
  - 中央寄せの方法（指摘3）
- **直し方の案**: 「グリッドの選び方の差は行数だけ」のように範囲を限るか、ほかの差の節を参照させます。

### 9. 【軽微】使っていない path= のファイルがある
- **場所**: `third_party/launcher3/UPSTREAM.md:47`（`path=.../responsive/HotseatSpecsProvider.kt`）
- **何が問題か**: このファイルを参照しているのは自分自身だけです（DeviceProfileBuilder は「no hotseat specs」）。依存をたどった取り込みの範囲から外れています。
- **直し方の案**: 外すか、残す理由（将来の追従のためなど）を書きます。

---

## 問題なしと確認した範囲

- **値リソース**: 抜き出した値（`iconSize*dp`、`aspect_ratio_*`、`dynamic_grid_edge_margin`、`cell_layout_padding` の各修飾子、`config_*Duration`、`declare-styleable` など）と `spec_fallback_*.xml` は、check-upstream.py が r2 と一致すると報告しました。`config_wallpaperMaxScale` には `CaretLauncher:` の理由が付いています。
- **WorkspaceProfile.kt**: 上流との差はホットシートの削除、`hotseatBarSizePx` への置き換え、ラベルのフラグの外しだけで、どれにも印と理由があります。
- **DeviceProfile.kt**: 削除とアプリから受ける3つの Supplier（縮小率、ページの高さ、縮小時の上端）は、印付きでクラス末尾にまとまっています。
- **DeviceProfileBuilder.kt**: 2パネルの全アプリの列（`/ panelCount`）とフォルダの名前隠しには印があり、docs/spec 5.5 と 5.1 に対応しています。2パネルのとき上流の GridOption は `numAllAppsColumns` を2倍にしているので、半分にすると1パネル分の列（= `numColumns`）に戻り、整合しています。
- **責務の分担（app 側）**:
  - GridSpec の `pagePadding` は、上流の workspacePadding と cellLayoutPadding から検索欄の分を引いたものです。`hotseatBarSizePx` は `searchBar + insets.bottom` で、上流の `workspacePadding.bottom` の式と合います。
  - HomeScrollView のセル寸法は、`WorkspaceProfile.cellSize` と `cellLayoutBorderSpacePx` を読んでいます。
  - 旧 `newDeviceProfile` での自前の計算（フォルダのセル、全アプリの寸法、開閉の時間の定数）は消え、上流のプロファイルに任されています。
  - `countRows` はアプリの仕様（docs/spec 5.1）なので app 側に置き、compat には `RowCounter` という継ぎ目だけを足しています。この形は妥当です。
  - 2パネルの判定は、`DeviceProperties.isTwoPanels` に一本化されています。
- **編集中の縮小率とページの高さ**: アプリが Supplier で渡すのは、キーボードとレイアウトに依存する部分だけで、印付きです。
- **Flags（wm.shell）**: 追加した2つのフラグは check-upstream.py の照合を通っています。

## 全体の所感

上流の DeviceProfileBuilder、WorkspaceProfile、レスポンシブの spec に寸法を任せた移行は、全体として方針どおりです。app 側から寸法計算の重複が大きく減り、上流との差も印付きで局所化されています。

一方で、「プロファイルが本物になった」ことの帰結が、周辺にまだ行き届いていません。IDP が2つあり、グローバル側は初期化されていない（指摘1。ウィジェットで落ちる可能性が高い）こと、プロファイルが無い前提の写し（指摘2、3）が残っていること、写し元の `ref=` と docs の上流名が古いこと（指摘4、7）です。指摘1はリリース前に直して、動作を確かめることを勧めます。
