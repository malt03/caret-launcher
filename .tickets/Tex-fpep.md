---
id: Tex-fpep
status: closed
deps: []
links: []
created: 2026-12-19T13:48:27Z
type: chore
priority: 4
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream]
---
# 使っていない HotseatSpecsProvider.kt の取り込みを外す

レビューの指摘9（research/porting-review-r2-responsive/report.md）。responsive/HotseatSpecsProvider.kt（path=）を参照しているのは自分自身だけ（DeviceProfileBuilder はホットシートの spec を使わない）。取り込んだのはコンパイルのため（HotseatSpec の参照）だったが、いまはどこからも参照されていないなら外す

## Acceptance Criteria

- [x] HotseatSpecsProvider.kt が取り込まれていないか、残す理由が UPSTREAM.md に書いてある
- [x] ビルドと check-upstream.py が通る


## Notes

**2026-12-19T14:09:47Z**

取り込んだ ResponsiveSpecGroup.kt（path=）が HotseatSpec（HotseatSpecsProvider.kt にある）を参照していて外せないので、残す理由を UPSTREAM.md に書いた（レビューの「自分自身だけが参照」は誤り）
