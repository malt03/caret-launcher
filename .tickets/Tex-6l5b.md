---
id: Tex-6l5b
status: closed
deps: []
links: []
created: 2026-12-22T09:18:29Z
type: task
priority: 1
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home]
---
# InvariantDeviceProfile が端末の全画面分のデバイスプロファイルを持つようにする（supportedProfiles）

上流の InvariantDeviceProfile は、initGrid で端末のすべての画面・向き（displayInfo.supportedBounds）のデバイスプロファイルを作って supportedProfiles に持ち、getDeviceProfile（getBestMatch）が今の画面のものを選ぶ。こちらは一覧の作成を削っていて、ホーム画面（HomeActivityContext）が GridSpec で作った今の画面の1つを setDeviceProfile で外から入れる。端末全体を表すクラスが今の画面のことしか知らないので、supportedProfiles を読む取り込みコードの結果が上流と違う:

- WidgetSizeHandler: ウィジェットに今の画面の大きさしか伝えない（上流は全画面分）。折りたたみの開閉でずれる
- LauncherAppWidgetProviderInfo.initSpans: ウィジェットの最小の大きさ（セル数）が、開いた画面と閉じた画面で変わりうる
- WorkspaceItemProcessor.processFolderItems: フォルダのプレビューに要るアイコンを今の画面の分しか見ない

やること:
- initGridForDisplayOption に、supportedBounds ごとに DeviceProfileBuilder で作る処理を上流から戻す。検索欄の高さ（setHotseatBarSize。下のインセットは画面ごと）とラベルの設定は、行数（RowCounter）と同じく端末の側から渡す
- getDeviceProfile・getBestMatch を上流のものに戻し、setDeviceProfile をなくす。GridInitializer が要らなくなるかも見る
- 分割画面でセルの高さを全画面のまま保つ CaretLauncher の処理（GridSpec.from の windowBounds）は、選んだ後の調整として残す
- プレビュー（HomePreviewRenderer）とグリッドの変化の確認は、これまでどおり自分用の IDP を使い、アプリの IDP を変えない

Tex-ycc0（Activity を作り直さずにプロファイルを差し替える）の土台になる。2026-12-22 に、Fold の時計ウィジェットの左右が切れる不具合の検討で決めた。

## Acceptance Criteria

- [x] supportedProfiles が supportedBounds の全部の分を持ち、今の画面のプロファイルは getBestMatch で選ばれる
- [x] setDeviceProfile がなくなっている
- [x] Pixel 10・Fold（開閉）・タブレット（縦横）・分割画面で、セルの大きさ・間隔・余白・行数・列数が変更の前後で同じ（数値で比べる）
- [x] ウィジェットの最小の大きさが、Fold の開閉で変わらない
- [x] UPSTREAM.md と docs/launcher3-porting.md（one profile の記述）が直っている


## Notes

**2026-12-23T02:18:22Z**

supportedProfiles の作成と getDeviceProfile・getBestMatch を上流から戻し、setDeviceProfile をなくした。端末の側が決めること（行数、ホームを出す画面、検索欄の高さとラベルの設定）は InvariantDeviceProfile.HomeGrid にまとめて渡す（RowCounter を置き換えた）。上流と違い、一覧にはホームを出す画面だけを入れる（スマートフォンと折りたたみの外側は縦だけ）。行数が上流より多いので、横向きのプロファイルを作ると、出すことのない低いセルの大きさがウィジェットに伝わるため（initSpans は上流でもスマートフォンの横向きを除いている）。GridInitializer は残した（上流はコンストラクタで initGrid するが、こちらはホームかピッカーが最初に使うときに作る）。

確かめ方: GridSpec の全項目（WorkspaceProfile・FolderProfile・AllAppsProfile・余白）と DeviceProperties を、変更の前後のビルドでログに出して比べた。Pixel 10、Fold の内側（縦・横）と閉じた状態、タブレット（横・縦）の6状態で、全画面・幅1/2・幅1/3 がすべて一致。分割画面は、実際の分割ではなく、その幅を与えて計算した値で比べた。ウィジェットの最小の大きさ（initSpans）は、Fold の内側と閉じた状態で一致。GridSpec.from の時間は、Fold で約 35ms から約 75ms に増えた（プロファイル5つ分。エミュレータ、デバッグ ビルド、負荷のある状態）
