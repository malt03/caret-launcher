---
id: Tex-ygt7
status: closed
deps: []
links: [Tex-j2ep]
created: 2026-12-19T15:31:02Z
type: task
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home]
---
# ドラッグレイヤーのシステムのジェスチャー領域を上流に合わせる

Tex-j2ep（e6d324c）で、ドラッグレイヤーのシステムのジェスチャー領域に戻るジェスチャーの左右の端を足し、名前の編集中の戻るジェスチャーで編集を終えるだけでフォルダを開いたままにした。上流と違う作りなので、上流に合わせる。目的は上流に合わせることで、その結果、編集中の戻るジェスチャーでフォルダごと閉じるようになるのは、上流と同じ動きとして受け入れる。

今の作り:
- LauncherRootLayout.onApplyWindowInsets が、ドラッグレイヤーのシステムのジェスチャー領域（BaseDragLayer.setSystemGestureInsets、CaretLauncher が足したメンバー）を WindowInsets.Type.systemGestures() から設定している。戻るジェスチャーの左右の端も入るので、その指の押し下げは編集中のフォルダに渡らず（Folder.canInterceptEventsInSystemGestureRegion）、編集が終わらない。続く戻るをキーボードが受けて閉じ、onKeyboardHidden が名前の欄の dispatchBackKey で編集を終える

上流の動き（コードから。実機では未確認）:
- BaseDragLayer.dispatchApplyWindowInsets は getMandatorySystemGestureInsets を使う。ジェスチャーナビゲーションでは下端だけで、戻るジェスチャーの左右の端は入らない
- そのため端の押し下げが名前の欄の外のタッチとして Folder.onControllerInterceptTouchEvent に渡り、dispatchBackKey で名前を確定して編集を終える（キーボードも隠れる）
- 続く戻るは Folder.onBackInvoked に届き、編集中でないのでフォルダを閉じる

やること:
- ジェスチャー領域を上流と同じ mandatorySystemGestures に戻す（下端はこれまでどおり、ドラッグレイヤーが画面の下端まで届くときだけ）。LauncherRootLayout と BaseDragLayer のコメントから、戻るジェスチャーの端を入れる理由を消す
- 戻るジェスチャーで、名前が確定したうえでフォルダが閉じ、キーボードが検索欄に戻ることを確かめる（こちらでは、編集の終わりでキーボードが検索欄に戻り、それを閉じる戻るで 1.4 の決まりによりフォルダが閉じる、という経路になる見込み。経路が違っても結果が上流と同じならよい）
- docs/spec.md 5.2（戻るは編集を終えるだけ、の記述）、UPSTREAM.md と docs/launcher3-porting.md のジェスチャー領域の記述を直す

## Acceptance Criteria

- [x] ドラッグレイヤーのジェスチャー領域が上流と同じ getMandatorySystemGestureInsets 相当になっている
- [x] 名前の編集中に戻るジェスチャーをすると、上流と同じく名前が確定してフォルダが閉じる（Pixel 10 のエミュレータ、ジェスチャーナビゲーション）
- [x] 戻るキー（3ボタンのナビゲーション、ハードウェアキー）と完了キーでは、これまでどおり編集が終わるだけでフォルダは開いたまま（上流と同じ）
- [x] docs/spec.md、UPSTREAM.md、docs/launcher3-porting.md が直っている


## Notes

**2026-12-19T15:34:05Z**

ジェスチャー領域を上流と同じ mandatorySystemGestures に戻した（下端はドラッグレイヤーが画面の下端まで届くときだけ、は残す）。Pixel 10 のエミュレータで、編集中の戻るジェスチャーで名前が確定してフォルダが閉じ、キーボードが検索欄に戻ること、戻るキーと完了キーでは編集が終わるだけでフォルダが開いたままなことを確かめた。経路は、端の押し下げで編集が終わってキーボードが検索欄に戻り、続く戻るをキーボードが受けて閉じ、onKeyboardHidden（spec 1.4）がフォルダを閉じる、の見込み（上流は Folder.onBackInvoked で閉じる）。
