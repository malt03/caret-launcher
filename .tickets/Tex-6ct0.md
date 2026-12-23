---
id: Tex-6ct0
status: open
deps: []
links: []
created: 2026-12-18T02:03:42Z
type: epic
priority: 2
assignee: Koji Murata
tags: [launcher3, upstream, home]
---
# ホームのアイコンとフォルダの名前まわりを上流の作りに合わせる

2026-12-18 に、ホームのアプリ名を「壁紙とスタイル」で出せるようにした（2d12cd3）。その実装の中で上流（Launcher3）と違う作りになっている箇所を洗い出した。ここでは、それを上流に合わせる作業と、フォルダの名前付けをまとめる。

残り（2026-12-23）: 文字の影（Tex-pggn）と、設定が変わったときのプロファイルの差し替え（Tex-ycc0）。ほかは済んだ。

上流と違う箇所（始めたときの状態）と、それを受け持つタスク:
- 済（Tex-34xx） FolderIcon の中央寄せ: 上流は名前の View（mFolderName）から高さを測る。こちらは名前の View がないので、デバイスプロファイルの文字サイズから計算している
- 済（Tex-zlnr） ホームのアイコンの文字サイズ・間隔、収まらないときの処理: 上流の2つの処理（間隔を詰める処理、ラベルを隠す処理）をこちらで組み合わせた独自の作り。上流でこの設定が効くのはレスポンシブ グリッドだけで、収める処理は CellContentDimensions.resizeToFitCellHeight（間隔 → アイコン → 文字の順に、グリッド全体で一律に縮める）
- 済（Tex-9ev7） 開いたフォルダのセル: 上流の FolderProfile を呼ばず、式を書き写している。幅はアイコン＋24dp で、上流の r1 の非レスポンシブの値（アイコン＋9dp×2）とも違う
- 済（Tex-9ev7） フォルダの中の名前: 上流はホームのラベル設定に関係なく、いつも出す。こちらは設定に合わせて出し分けている
- 残り（Tex-pggn） 文字の影: 上流のホームのアイコンは DoubleShadowBubbleTextView（2重の影）。こちらはホームも検索結果も1重の影（文字色は上流と同じ workspaceTextColor）
- 残り（Tex-ycc0） 設定が変わったとき: 上流はデバイスプロファイルを差し替えてバインドし直す（Launcher.onHandleConfigurationChanged）。こちらは Activity を作り直す

上流の状況（2026-12-18 に調べた）:
- 当時の取り込み元の android-17.0.0_r1（今は r2。Tex-6585）では、スマートフォンのグリッドは非レスポンシブ。レスポンシブなのは横向き固定モードだけ
- android-17.0.0_r2（2026-11 のタグ）の「Enforcing Responsive grid in all configurations」（bf8daefcc2）で非レスポンシブの処理が消え、すべてのグリッドがレスポンシブになった。専用の仕様ファイルがないグリッドは spec_fallback_*.xml を使う
- r2 では DeviceProfile が Kotlin になり（a23743dbbc）、WorkspaceProfile・FolderProfile・AllAppsProfile などの部品を DeviceProfileBuilder が組み立てる形になった。r1 の非レスポンシブの経路に合わせる作業は r2 で無駄になるので、ホームとフォルダの寸法は r2 に上げてから合わせる

