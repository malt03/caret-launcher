---
id: Tex-hs6f
status: closed
deps: [Tex-6l5b]
links: []
created: 2026-12-22T09:18:29Z
type: bug
priority: 1
assignee: Koji Murata
tags: [launcher3, upstream, widget]
---
# ウィジェットの大きさを読み込み時と画面の変化で伝え直す（Fold で時計の左右が切れる）

Fold の内側の画面で、時計ウィジェットの円の左右が2〜3px ずつ切れる（2026-12-22）。枠は 338px（2x2 セル）なのに、時計に伝えてある幅（OPTION_APPWIDGET_SIZES）が 370px（151.8dp）のまま古く、時計が 343px の円を描いてはみ出す。今のプロファイルから計算すれば 338px になる。370px をいつ伝えたかは特定していない。

大きさを伝えるのは、追加・リサイズ・ドロップのときだけ。上流はほかに2か所で伝え直すが、こちらにはない:
- 読み込み時: WorkspaceItemProcessor.processWidget の widgetSizeHandler.updateSizeRangesAsync（TYPE_REAL）。こちらのコメントは「View を作るときに更新する」と書いているが、その処理はない
- 表示中のウィジェット: Workspace.setInsets から呼ぶ updateWorkspaceWidgetsSizes

読み込み時だけ戻しても足りない。Fold の開閉では Activity が作り直されるが、列数と行数が同じならモデルは読み直されない（LauncherModel.startLoader の bindDirectly）。

やること:
- 上の2か所を上流から戻す。WidgetSizeHandler は、伝えてある値と同じなら何も送らないので、毎回呼んでよい
- WorkspaceItemProcessor のコメントを直し、HomeController の使っていない import（updateSizeRanges）を消す

やらないこと: WidgetInflater の取り込み。中身の大半は復元と設定待ちのウィジェットの処理（どちらも対象外）で、この不具合に関係しない。

## Acceptance Criteria

- [x] Fold の内側で、時計ウィジェットが切れない
- [x] Fold を開閉しても、どちらの画面でも切れない
- [x] 表示サイズを変えた後と、タブレットを回転した後も切れない
- [x] 伝えた大きさ（OPTION_APPWIDGET_SIZES）に、すべての画面の分が入っている
- [x] 大きさが変わらないときは、ウィジェットを更新しない


## Notes

**2026-12-23T06:12:47Z**

読み込み時（WorkspaceItemProcessor）と、アイテムを並べた後（Workspace.updateWorkspaceWidgetsSizes を HomeController.bindCompleteModel から）に伝え直すようにした。上流の WidgetSizeHandler は appWidgetCategory も比べるが、システムがどのウィジェットにも 1 を入れるので、大きさが同じでも毎回更新されていた。比較を大きさだけにした。確認: Fold（開く・閉じるを2往復）とタブレットの回転で時計は切れず、APPWIDGET_UPDATE_OPTIONS も増えない。伝えた大きさは Fold で5つ、タブレットで4つ。Fold の表示サイズの変更（390→370dpi）で新しい大きさが伝わり、左右は切れない。
