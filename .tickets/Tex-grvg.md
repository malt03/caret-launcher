---
id: Tex-grvg
status: open
deps: []
links: []
created: 2026-12-19T13:48:27Z
type: task
priority: 3
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, home]
---
# 行数を数える入力（縦横比、セル spec の高さ）を DeviceProfileBuilder にそろえる

レビューの指摘5（research/porting-review-r2-responsive/report.md）。GridSpec.countRows は、縦横比を使える領域（2パネルなら幅の半分）から、セル spec を availableHeightPx で引いている。DeviceProfileBuilder は窓全体の widthPx/heightPx と deviceProperties.heightPx を使う。いまの fallback の spec では結果は同じだが、spec が変わると数えた行数と実際のセルがずれる余地がある

## Acceptance Criteria

- [ ] countRows の入力が DeviceProfileBuilder と同じ式になっているか、違える理由がコメントに書いてある
- [ ] Pixel 10・10 Pro Fold・Tablet の行数が変わらない（9・8・8）

