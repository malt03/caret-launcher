---
id: Tex-9ev7
status: open
deps: [Tex-zlnr]
links: [Tex-j2ep]
created: 2026-12-18T02:04:37Z
type: task
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home]
---
# 開いたフォルダの寸法を上流の FolderProfile で決め、中の名前を常に出す

今は HomeActivityContext.newDeviceProfile で FolderProfile の値を手で組み立てている（2d12cd3 で、名前を出すときの高さだけ上流 r1 の createFolderProfileNonScalable の式を書き写した）。幅はアイコン＋24dp で、上流の値とも違う（理由は記録になし）。フォルダの中の名前はホームのラベル設定に合わせて出し分けているが、上流ではこの設定はホームのセルにしか効かず、フォルダの中にはいつも名前を出す。出し分けているのは、もともと名前をいつも隠す仕様だった名残で、上流と違う扱いにする理由はない。

- r2 の deviceprofile/FolderProfile.kt（約110行。spec_fallback_folder.xml とワークスペースの cellSpec から、セルの幅・高さ、中のアイコン・文字・間隔、フッターの高さを決める）を取り込み、DeviceProfileBuilder から上流と同じく呼ぶ
- フォルダの中のアプリ（HomeFolder.inflateIcon の AppIconView、DISPLAY_FOLDER）は、ホームのラベル設定に関係なく名前を出す
- docs/spec.md のフォルダの項（名前なし）を直す
- キーボードが出ていて画面が低いときに、縦に大きくなったフォルダが収まるか確かめる

## Acceptance Criteria

- [ ] FolderProfile が上流から取り込まれ、newDeviceProfile での手の計算がなくなっている
- [ ] ホームのラベルを隠していても、開いたフォルダの中には名前が出る
- [ ] キーボードが出ている状態でも、開いたフォルダが画面に収まる
- [ ] docs/spec.md が直っている

