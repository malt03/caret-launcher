---
id: Tex-kzv0
status: closed
deps: []
links: []
created: 2026-12-19T13:48:27Z
type: chore
priority: 3
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, docs]
---
# docs とコメントの上流の名前を r2 のものに直す

レビューの指摘7（research/porting-review-r2-responsive/report.md）。invDistWeightedInterpolate・filterByColumnCount・getPredefinedDeviceProfiles は r2 の src/ にない（r1 にはある）。r2 では InvariantDeviceProfile.parseWeightedPredefinedDisplayOption と DisplayOption.kt（determineGridSizeInDPs など）に移った。残っている場所: docs/launcher3-porting.md の Grid dimensions と Grid size の行、docs/spec.md 5.1、GridSpec.kt（minAvailableSize の KDoc）、GridSizeMigration.kt

## Acceptance Criteria

- [x] docs とコメントに r2 にない上流の名前が残っていない

