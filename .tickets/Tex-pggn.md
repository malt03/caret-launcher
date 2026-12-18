---
id: Tex-pggn
status: open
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

- [ ] DoubleShadowBubbleTextView が上流から取り込まれ、check-upstream.py が通る
- [ ] ホームのアイコン名（名前を出す設定のとき）と、壁紙の上の検索結果の名前が2重の影で描かれる
- [ ] 明るい壁紙（暗い文字）では、どちらも影なしの黒い文字のまま
- [ ] 全アプリ一覧のシートの上とフォルダの中の名前は今のまま

