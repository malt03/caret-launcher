# Launcher3 のスマートフォンのグリッドは、レスポンシブでどう決まるか

## 経緯

ホームのグリッドをレスポンシブ グリッドに移す方針（Tex-zlnr）を考えていて、「キーボードが出ていない画面全体で、上流とまったく同じ処理でグリッドを決める」案が出た。ところが AOSP の Launcher3 では、Pixel 10 くらいの縦長のスマートフォンも `5_by_5`（5行5列）になり、セルが縦に間延びする。Pixel Launcher が同じはずはないので、Pixel Launcher の実際のグリッド、AOSP の今後の計画、フォークのやり方を調べた（2026-12-18）。

## 方法

- AOSP の Launcher3 の git（`https://android.googlesource.com/platform/packages/apps/Launcher3`、blob なしで clone）で、`res/xml/device_profiles.xml` と `res/xml/spec_*` の履歴、android-17.0.0_r2 の中身とテストのダンプを読んだ
- Web の調査（Pixel Launcher のグリッド、AOSP の Gerrit と課題、フォーク、`one_grid_specs` フラグ）はサブエージェントに任せた。報告の原文は [subagent-report.md](subagent-report.md)。主な点（OneGrid のコミット、r2 の属性、Lawnchair と crDroid のグリッド）は手元の git と取得したファイルで確かめた

## 結果

### AOSP の Launcher3

- スマートフォンのグリッドは、android-14.0.0_r1 から android-17.0.0_r2 まで、ずっと `3_by_3`・`4_by_4`・`5_by_5` の3つだけ（サブエージェントの報告。r1 と r2 は手元で確認）
  - 候補の中で一番大きいのは `5_by_5` の「Large Phone」（406×694dp）。今の縦長のスマートフォンはどれもこれが一番近く、5行5列になる
- r2（2026-11 のタグ）で非レスポンシブの処理が消え、スマートフォンも `spec_fallback_*.xml` を使うレスポンシブになった（bf8daefcc2、2026-04-09、Sunny Goyal）
  - その途中で、スマートフォンのグリッドに仕様ファイルを当てる変更が「誤って入れた仮の変更」として消されている（8e2f918743、2026-04-22、「Removing accidentally submitted placeholder xml changes」。`4_by_4` に `spec_fallback_*`、`3_by_3` と `5_by_5` に横向き固定モードの `spec_handheld_*_3_row` を当てていた。「デバッグ用のコード」とある）
  - `spec_fallback_workspace_cell.xml` の縦向きの部分には「TODO: remove portrait specs」とある
- r2 のテストのダンプ（`tests/assets/dumpTests/DeviceProfileDumpTest/phonePortrait.txt`。1080×2400px、2.625 倍、約 411×914dp のスマートフォン）
  - `inv.numRows : 5`、`inv.numColumns : 5`
  - ホームのセル: 幅 176px（約 67dp）、高さ 328px（約 125dp）。アイコン 150px（約 57dp）、文字 32px、アイコンと文字の間隔 0
  - セル同士の隙間: 横 14px、縦 38px
  - 開いたフォルダ: 4行4列、セル 173×210px
- 公開の場での計画は見つからなかった（サブエージェントの報告）
  - Gerrit（android-review.googlesource.com）には、2026-04 以降スマートフォンのグリッドや仕様ファイルに関わる変更がない。外部からの小さな修正だけ
  - Launcher3 の開発は Google の中で行われ、コードはリリースのタグでまとめて出てくる。gitiles の `main` は 2025-03-10 で止まっている
  - バグ番号（489141317 など）は Google の社内の課題管理の番号で、中身は読めない
  - Pixel Launcher に 6×5・6×6 のグリッドを求める要望が課題管理に出ていると報じられたが（2024-04）、番号は見つからなかった

### OneGrid（Pixel Launcher のグリッドの仕組み）

- `one_grid_specs` フラグ: 「OneGrid に基づくグリッドの新しい仕様を定める」（bug 364711064）
  - ebc10c9ecc「OneGrid Grid Option Updates」（2024-09-03）で、グリッドの候補に見出し（選択画面用）と、画面のピクセルの大きさで行数を選ぶ仕組みが入った
  - 72dc958b9f（2025-02-07）に「XL and large grid icons were showing up with the flag off」とある。AOSP の `device_profiles.xml` に XL・Large という名前のグリッドはないので、Pixel Launcher のグリッドは AOSP の外（非公開の上書き）で定められていると考えられる
- r2 では `one_grid_specs` は aconfig から消えた（正式に有効になったか、片付けられた）。`gridType` の値も `one_grid`・`non_one_grid` から `standard`・`desktop_*` に変わった
- 画面の大きさで行数・列数を選ぶ仕組みは r2 にも残っている: `gridSizeSpecsId` が指す `GridSizeSpecs`（`GridSize` ごとに `minDeviceWidthPx`・`minDeviceHeightPx`・`numGridRows`・`numGridColumns`・`dbFile`・`defaultLayoutId`）。AOSP で使っているのは横向き固定モードの `spec_col_count_3_row.xml` だけで、画面の高さが 2093px 以上なら 8×3、それ未満なら 7×3

### Pixel Launcher

- Android 16 QPR1（2025-09）から、グリッドの選択肢は Small・Medium・Large・XL の4つで、既定は Medium（9to5Google、MakeUseOf）。名前はアイコンの大きさを表す
- それぞれの行数・列数を示す確かな資料は見つからなかった
  - 「Small にすると1行に5つ並ぶ」（MakeUseOf）ので、Medium は4列と考えられる
  - Pixel 8 Pro の Medium で「ドックの上に6行ちょうど入る」という、他のランチャーの開発者の観察がある（測り方は不明）
- それ以前は 5×5（Pixel 5 のころの既定）、4×5（Android 12 で追加され、のちに既定）

### フォーク

調べたフォークはどれも、縦長のスマートフォン用に6行・7行のグリッドを自分で足している。仕様ファイルで決めているものはなく、どれも行数を固定した非レスポンシブのグリッド。

| フォーク | スマートフォンのグリッド | 備考 |
|---|---|---|
| Lawnchair（`16-dev`） | `4_by_6`（既定） | 折りたたみ用の `practical`（4×6、仕様ファイルあり、出どころの記載なし）。行数・列数を利用者が自由に変えられる。2020 年に「Pixel Launcher から 4x4 と 5x5 のプロファイルを写す」コミットがある |
| crDroid（`17.0`） | 2×2〜5×7、6×7 | 2024-12 に「Pixel Launcher からグリッドの大きさを最小限取り込む」コミット。`spec_fallback_*` はなく、r1 以前が土台 |
| LineageOS Trebuchet（`lineage-22.2`、Android 15） | 4×5、5×5、5×6、5×7、6×6 など | 5×6 以上も「Large Phone」の候補を使い回し、行数だけ変えている |

## 結論

- AOSP の Launcher3 だけでは、縦長のスマートフォンに合うグリッドは得られない。r2 でレスポンシブに移ったが、スマートフォンのグリッドの定義（行数）は古いままで、`spec_fallback_*` は横向き固定モードの値を流用した仮のものに見える（「TODO」と、誤って入れたとして消された変更）
- Pixel Launcher は、AOSP にある OneGrid の仕組み（グリッドの見出し、画面の大きさで行数を選ぶ `GridSizeSpecs`、仕様ファイル）を使い、非公開のグリッドの定義を持っている。中身（行数やセルの値）は公開されていない
- AOSP に縦長のスマートフォン用の定義が入る計画は、公開の場では見つからなかった。待っても入るとは限らない
- フォークは行数を固定したグリッドを自分で足して済ませている。レスポンシブの仕様ファイルを自分で書いている例は見つからなかった
- このため、レスポンシブに移すなら、行数（と必要なら仕様ファイルの値）は Caret Launcher が自分で決めることになる。そのときは、AOSP にある `GridSizeSpecs`（画面の大きさで行数・列数を選ぶ）の仕組みに載せれば、決め方は上流の作りのままにできる
