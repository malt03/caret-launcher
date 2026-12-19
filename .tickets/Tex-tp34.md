---
id: Tex-tp34
status: closed
deps: []
links: []
created: 2026-12-19T13:48:27Z
type: bug
priority: 0
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, widget]
---
# ウィジェットの追加で落ちないよう、アプリ全体の IDP にグリッドの初期化を行き渡らせる

レビューの指摘1（research/porting-review-r2-responsive/report.md）。アプリ全体の IDP（Dagger の LauncherAppState.getIDP()）は initGrid を通らず displayInfo が null のまま。r2 のマージで WidgetSizeHandler.getWidgetSizeOptions が idp.displayInfo.context を読むようになったので、ピッカーからの追加（PendingAddWidgetInfo.getDefaultSizeOptions）やサイズの更新（Workspace の updateSizeRanges）で NPE になる見込み。1ff2d17 から setDeviceProfile は列と行だけを写していて、プロファイルの inv（初期化済み）とアプリ全体の IDP の2つが並んでいる。上流は IDP が1つ。

- まずエミュレータで、ピッカーからの追加・ドロップ・サイズ変更で落ちるかを確かめる
- 本筋は IDP を1つにする（アプリ全体の IDP に initGrid する、または setDeviceProfile でプロファイルの inv の状態を取り込む）。ホームのプレビュー（HomePreviewRenderer）はアプリの IDP を書き換えないので別のインスタンスのまま

## 対応（2026-12-19）

- Pixel 10 のエミュレータで再現した: ピッカーで「Add」を押すと WidgetSizeHandler.getWidgetSizeOptions で NPE（LauncherDisplayInfo.context が null）
- GridSpec.from が IDP を受け取るようにして、ホーム（HomeController・HomeGridInitializer）はアプリ全体の IDP（LauncherAppState.getIDP）に initGrid して、その IDP でプロファイルを作る。プレビューとグリッドが変わったかの確かめは、別の IDP のまま。setDeviceProfile は、ほかの IDP のプロファイルを受けたら例外にする
- 直したあと、ピッカーからの追加、サイズ変更、削除でクラッシュしないことを Pixel 10 で確かめた

## Acceptance Criteria

- [x] ピッカーからの追加、ホームへのドロップ、サイズ変更でクラッシュしない（Pixel 10 で確認。原因は端末によらない）
- [x] アプリ全体の IDP が、ホームのプロファイルを作った IDP と同じ状態（displayInfo を含む）を持つ

