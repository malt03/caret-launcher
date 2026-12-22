---
id: Tex-ycc0
status: open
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
- レスポンシブへの移行でデバイスプロファイルの作りが変わるので、その後にやる

## Acceptance Criteria

- [ ] ラベルの設定を切り替えても Activity が作り直されず、ホームの見た目が切り替わる
- [ ] 回転・折りたたみなどでグリッドが変わっても Activity が作り直されない
- [ ] 切り替えの前後で、検索欄の文字やホームのスクロール位置が保たれる
- [ ] docs/launcher3-porting.md のグリッドの行（Activity を作り直す）が直っている


## Notes

**2026-12-22T09:18:29Z**

Tex-6l5b に依存させた。画面ごとのプロファイルを InvariantDeviceProfile が持つようになるので、差し替えは上流の Launcher.initDeviceProfile と同じく idp.getDeviceProfile で選び直すだけになる。本文の「ホーム画面を作るときに1回だけ作り」は、その前の状態
