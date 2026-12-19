---
id: Tex-grvg
status: closed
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

- [x] countRows の入力が DeviceProfileBuilder と同じ式になっているか、違える理由がコメントに書いてある
- [x] Pixel 10・10 Pro Fold・Tablet の行数が変わらない（9・8・8）


## Notes

**2026-12-19T14:19:47Z**

countRows は、使える高さがいちばん小さい窓（大画面は各回転、スマートフォンは縦だけ）を選び、縦横比は窓全体の幅/高さ（responsiveAspectRatio）、セル spec の高さは窓全体の高さ（deviceProperties.heightPx）、行の高さの spec は availableResponsiveHeight と同じ式にした。2パネルの幅の半分は行数に効かないので使わない。行数は Pixel 10・Fold・Tablet で 9・8・8 のまま
