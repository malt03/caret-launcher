---
id: Tex-pggn
status: closed
deps: []
links: []
created: 2026-12-18T02:04:04Z
type: task
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home, search]
---
# ホームのアイコンと検索結果の名前を DoubleShadowBubbleTextView（2重の影）で描く

上流のホームのアイコンは views/DoubleShadowBubbleTextView.java（約170行）で、BaseIcon.Workspace.Shadows の ambientShadowColor・keyShadowColor とそのぼかし・ずれを読んで、2重の影を描く。こちらはホームのアイコン（HomeItemViews.kt の AppIconView。名前を出すとき）も検索結果（ui/search/ResultIconView.kt。壁紙の上に出すとき）も普通の BubbleTextView で、android:shadowRadius 2.0 と workspaceShadowColor の1重の影だけを setShadowLayer で写している。文字色の workspaceTextColor と、壁紙の色のヒントでの切り替え（Tex-226d）は上流と同じなので変えない。

- DoubleShadowBubbleTextView をそのまま取り込む（依存は BubbleTextView、R、GraphicsUtils.setColorAlphaBound くらい）。UPSTREAM.md に path= で記録する
- 属性 ambientShadowColor・ambientShadowBlur・keyShadowColor・keyShadowBlur・keyShadowOffsetX/Y と、テーマの workspaceAmbientShadowColor（#40000000）・workspaceKeyShadowColor（#89000000）を足す。暗い文字のテーマ（DarkText）では上流と同じく透明
- AppIconView（ホーム。フォルダの中は上流と同じ folder_application の見た目のまま）と ResultIconView（壁紙の上のときだけ。全アプリ一覧のシートの上は BaseIcon.AllApps で影なしのまま）を DoubleShadowBubbleTextView にする。コードで作っているので、スタイルの値は上流のスタイルから写すか、スタイルを当てて作る

## Acceptance Criteria

- [x] DoubleShadowBubbleTextView が上流から取り込まれ、check-upstream.py が通る
- [x] ホームのアイコン名（名前を出す設定のとき）と、壁紙の上の検索結果の名前が2重の影で描かれる
- [x] 明るい壁紙（暗い文字）では、どちらも影なしの黒い文字のまま
- [x] 全アプリ一覧のシートの上とフォルダの中の名前は影なしのまま

## 結果（2026-12-23）

影のクラスだけを足すのではなく、アイコンの View の作り方ごと上流に戻した。

- アプリの AppIconView・ResultIconView・FolderIconView をなくし、上流のレイアウト（app_icon、all_apps_icon、folder_application、folder_icon）から作る。BubbleTextView は上流のコンストラクタに戻し、大きさをデバイスプロファイルから読む
- 名前を隠す処理もなくした。上流と同じく、プロファイルが文字の大きさを 0 にするだけで足りる
- アプリに残したのは search_result_icon.xml だけ（壁紙の上の検索結果。全アプリ一覧のセルにホームの文字）
- 見た目の変化: 全アプリ一覧と検索結果は、アイコンと名前の間隔がデバイスプロファイルの値になって狭くなり、左右の余白が 4dp から 8dp になった（長い名前は少し早く省略される）。ホームとフォルダの中は配置が変わらない
- Pixel 10 と Fold で確認: 名前の表示と非表示、明るい壁紙と暗い壁紙、フォルダの作成と開閉、長押しメニュー、矢印キーのフォーカス、「壁紙とスタイル」のプレビュー
