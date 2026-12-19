---
id: Tex-qr3j
status: closed
deps: []
links: []
created: 2026-12-19T13:48:27Z
type: chore
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, docs]
---
# UPSTREAM.md の GridSpec の ref= を、実際の写し元（DisplayOption.kt）に直す

レビューの指摘4（research/porting-review-r2-responsive/report.md）。UPSTREAM.md は GridSpec の写し元を InvariantDeviceProfile.java としているが、GridSpec がいま写しているのは r2 の deviceprofile/parser/DisplayOption.kt の determineGridSizeInDPs（最小サイズのループ）と、DeviceProfileBuilder の availableResponsiveHeight の式。そのため上流が変わっても check-upstream.py --to に出てこない

## Acceptance Criteria

- [x] UPSTREAM.md に ref=src/com/android/launcher3/deviceprofile/parser/DisplayOption.kt の GridSpec の行があり、InvariantDeviceProfile の行を外すか残す理由が書いてある

