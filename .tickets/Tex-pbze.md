---
id: Tex-pbze
status: open
deps: []
links: []
created: 2026-12-19T13:48:27Z
type: task
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, widget]
---
# ウィジェットの余白を上流の WorkspaceProfile から取り、ShortcutAndWidgetContainer の写しをなくす

レビューの指摘2（research/porting-review-r2-responsive/report.md）。ShortcutAndWidgetContainer.getWidgetPadding と MIN_WIDGET_PADDING_DP は、WorkspaceProfile.widgetPadding の計算の写し。写した理由（プロファイルがない）は、レスポンシブへの移行で成り立たなくなった。WidgetSizes と LauncherAppWidgetProviderInfo.initSpans はプロファイルの値を読むので、出どころが2つある。上流 r2 の measureChild / setupLp は dp.getWorkspaceProfile().getWidgetPadding() を使う

## Acceptance Criteria

- [ ] ShortcutAndWidgetContainer が上流どおりプロファイルの getWidgetPadding() を使い、getWidgetPadding と MIN_WIDGET_PADDING_DP がなくなっている
- [ ] ウィジェットの余白が変わらない

