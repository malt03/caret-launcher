---
id: Tex-ycc0
status: closed
deps: [Tex-zlnr, Tex-6l5b]
links: []
created: 2026-12-18T02:04:37Z
type: task
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home]
---
# 設定やグリッドが変わったとき、Activity を作り直さずにデバイスプロファイルを差し替える

上流は、ラベルの設定やグリッドが変わると InvariantDeviceProfile.onConfigChanged → Launcher.onIdpChanged → onHandleConfigurationChanged で、initDeviceProfile（新しいデバイスプロファイル）・dispatchDeviceProfileChanged（各 View の onDeviceProfileChanged）・reapplyUi・mDragLayer.recreateControllers・mModel.rebindCallbacks（アイテムを作り直す）を行う。Activity は作り直さない。

こちらはデバイスプロファイルをホーム画面を作るときに1回だけ作り（HomeActivityContext）、取り込んだコードからもプロファイルの変化の処理を削ってある（AllAppsTransitionController の「no device profile changes」、RotationHelper の「not a DeviceProfile.OnDeviceProfileChangeListener」など）。そのため、グリッドやラベルの設定が変わると LauncherActivity.recreateIfGridChanged で Activity を作り直していて、検索欄の文字や開いているフォルダなどの状態が消える。

- Launcher の互換クラスに onHandleConfigurationChanged の流れを上流から移す。rebindCallbacks は LauncherModel の互換クラスにもうある
- CellLayout・Folder・全アプリ一覧・ドラッグなど、取り込んだ View の onDeviceProfileChanged を戻す。GridSpec から作るアプリ側の View（HomeScrollView など）も新しいプロファイルに追従させる

## Acceptance Criteria

- [x] ラベルの設定を切り替えても Activity が作り直されず、ホームの見た目が切り替わる
- [x] 回転・折りたたみなどでグリッドが変わっても Activity が作り直されない
- [x] 切り替えの前後で、検索欄の文字やホームのスクロール位置が保たれる
- [x] docs/launcher3-porting.md のグリッドの行（Activity を作り直す）が直っている


## Notes

**2026-12-22T09:18:29Z**

Tex-6l5b に依存させた。画面ごとのプロファイルを InvariantDeviceProfile が持つようになるので、差し替えは上流の Launcher.initDeviceProfile と同じく idp.getDeviceProfile で選び直すだけになる。本文の「ホーム画面を作るときに1回だけ作り」は、その前の状態

**2026-12-23T06:54:46Z**

前提の Tex-zlnr と Tex-6l5b は済み、始められる。Tex-hs6f で入れた Workspace.updateWorkspaceWidgetsSizes は、Activity を作り直した後のバインド（HomeController.bindCompleteModel）で呼んでいる。差し替えに変えるときは、上流と同じく Workspace.setInsets から呼ぶ形に寄せられるか見る。行数が減ると配置が詰め直されるのは仕様（research/grid-rows-migration）で、このタスクでは変えない。

**2026-12-23T08:48:04Z**

済み。上流の onIdpChanged → onHandleConfigurationChanged を互換の Launcher に移した。updateWorkspaceWidgetsSizes は上流と同じく Workspace.setInsets から呼ぶ。Activity を作り直さなくしても、画面の大きさが変わるときにシステムがキーボードを一瞬外すため、検索文字が消え、スクロール位置も切り詰められた。前者は LauncherRootLayout（ウィンドウの大きさが変わっていれば閉じたとみなさない）、後者は HomeScrollView（keptScrollY）で直した。RotationHelper と AllAppsTransitionController には onDeviceProfileChanged は要らなかった（構成の変化と Host で足りる）。Fold と Tablet のエミュレータで確認。分割画面は未確認

**2026-12-24T06:43:23Z**

分割画面と、メニュー・リサイズ枠を出したままの切り替えも Fold のエミュレータで確認した（問題なし。コードの変更なし）。既定のホームのときは分割に入らないので、別のホームを既定にし、アイコンから開いて確認した。3分の1の幅では時計ウィジェットの左右が切れるが、Activity を作り直しても同じ
