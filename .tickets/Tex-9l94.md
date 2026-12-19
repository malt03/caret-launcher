---
id: Tex-9l94
status: closed
deps: []
links: []
created: 2026-12-19T13:48:27Z
type: chore
priority: 3
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream]
---
# derived= のファイルの、印のない変更と上流と違う並びを直す

レビューの指摘6（research/porting-review-r2-responsive/report.md）。
- DeviceProfileBuilder.kt: isQsbInline を false に置き換えた箇所に CaretLauncher: の印がない（引数コメントの位置もずれている）
- Utilities.java: 足した pxFromSp ×2 と getIconSizeWithOverlap の位置・ICON_OVERLAP_FACTOR の書き方（上流は static import）・import の位置が上流と違い、3方向マージで衝突しやすい
- ItemDeleteHandler.kt: 著作権表示の年が上流 r2（2026）と違う（2025）。KDoc からアプリペアの文を削った箇所に印がない

## Acceptance Criteria

- [x] 挙げた3ファイルの上流との差が、すべて印付きで、上流の並びと書き方に沿っている
- [x] check-upstream.py が r2 と一致すると言う

