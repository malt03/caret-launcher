---
id: Tex-fpep
status: open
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

- [ ] HotseatSpecsProvider.kt が取り込まれていないか、残す理由が UPSTREAM.md に書いてある
- [ ] ビルドと check-upstream.py が通る

