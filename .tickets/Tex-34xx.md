---
id: Tex-34xx
status: open
deps: []
links: [Tex-3354]
created: 2026-12-18T02:04:04Z
type: task
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home]
---
# FolderIcon に空の名前の View を戻し、中央寄せを上流と同じ測り方にする

上流の FolderIcon は FrameLayout で、プレビューの下に名前の View（mFolderName、BubbleTextView）を持つ。名前がなくても空の文字のまま置き、onMeasure でその View のフォントの高さと間隔から、アイコンと名前をまとめて中央に置くための高さを出す。こちらはフォルダに名前を付けられない仕様なので、FolderIcon の互換クラスから名前の View を削ってあり、2d12cd3 では Utilities.calculateTextHeight にデバイスプロファイルの文字サイズを渡して高さを計算している（既定のフォントで測るので、上流のスタイルの当たった View と少しずれうる）。

- 上流と同じく空の名前の View（folder_icon.xml の folder_icon_name）を FolderIcon に戻し、onMeasure を上流の書き方に戻す
- 名前を出す設定のときは、空の名前の View がホームのアイコンの名前と同じ高さを取るので、フォルダとアプリのアイコンがそろうことを確かめる
- 名前付け（別のタスク）は、この View に名前を入れるだけで済む形にしておく

## Acceptance Criteria

- [ ] FolderIcon が名前の View を持ち、onMeasure が上流と同じ
- [ ] 名前を出す設定でも隠す設定でも、ホームのフォルダのアイコンがアプリのアイコンと同じ高さにそろう
- [ ] UPSTREAM.md の FolderIcon の削った部分の記述が直っている

