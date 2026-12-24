---
id: Tex-9rjr
status: closed
deps: []
links: []
created: 2026-12-24T11:08:06Z
type: chore
priority: 3
assignee: Koji Murata
tags: [docs, home]
---
# キーボードで配置領域が狭くなる件の「あとで決める」を決める

docs/spec.md の 5.1 と 8 に「The keyboard makes the layout area smaller …This will be decided after it is actually built」「To be decided after building it」と残っている。今は、キーボードに隠れる分をホームの縦スクロールで見せている（5.1）。これで確定とするか、ほかの対応をするかを決めて、記述を直す。

## Acceptance Criteria

- [x] 方針が決まっている
- [x] docs/spec.md に「あとで決める」が残っていない


## Notes

**2026-12-24T11:16:58Z**

2026-12-24: 今のまま（隠れる行は縦スクロールで見せる）で確定（ユーザーの判断）。docs/spec.md の 5.1 の古い文を消し、8 に理由を書いた
