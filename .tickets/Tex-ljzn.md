---
id: Tex-ljzn
status: closed
deps: []
links: []
created: 2026-12-24T11:08:06Z
type: bug
priority: 2
assignee: Koji Murata
tags: [search]
---
# 検索文字の先頭に空白があると結果が出ない

2026-12-24 に Fold のエミュレータで見つけた。先頭に空白を入れて「␣c」とすると、c で始まるアプリがあるのに0件になる（「c」なら出る）。

- 検索文字は Normalizer.normalize だけを通り、前後の空白を落としていない（LauncherActivity の Normalizer.normalize(currentQuery())）
- 共有ボタンは前後の空白を除いた文字を渡し、空白だけなら入力なしとして扱う（docs/spec.md 2.7）
- 末尾の空白と、空白だけの入力のときの動きは未確認。途中の空白を無視するかどうかは対象外（docs/spec.md 2.2 の Not handled）

## Acceptance Criteria

- [ ] 先頭と末尾の空白が、検索結果・Enter での起動・学習の記録に影響しない
- [ ] 空白だけのときの動きを決め、docs/spec.md 2.2 に書いてある
- [ ] 単体テストがある


## Notes

**2026-12-24T11:11:31Z**

2026-12-24: 対応不要と判断して閉じる（ユーザーの判断）。直していない
