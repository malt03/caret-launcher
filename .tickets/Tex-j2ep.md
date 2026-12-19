---
id: Tex-j2ep
status: closed
deps: [Tex-34xx]
links: [Tex-9ev7, Tex-ygt7]
created: 2026-12-18T02:04:04Z
type: feature
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home]
---
# フォルダに名前を付けられるようにする

今はフォルダに名前を付けられない仕様（docs/spec.md）。上流（Launcher3）に合わせて、名前を付けられるようにする。仕様の変更なので、docs/spec.md を先に直す。

上流の動き（android-17.0.0_r1 の folder/Folder.java）:
- 開いたフォルダの下の欄（フッター）に、名前の入力欄（FolderNameEditText）とページのインジケーターが並ぶ。名前が空のときは「Edit Name」（folder_hint_text）を薄く出し、タップでその場で入力できる（Folder.java:500-502, 617-622）
- フォルダを作ったときの名前の候補（suggestedFolderNames、FolderNameProvider）があれば、名前が空のとき1番目の候補を入れる（Folder.java:634-639）
- ホームのフォルダアイコンの下の名前の View（mFolderName）に名前を出す。ホームのラベルを隠す設定では出さない
- TalkBack は、名前がないフォルダを「Unnamed folder」（unnamed_folder）と読む

こちらで要ること:
- FolderPagedView・Folder の互換クラスから削ったフッターの名前の欄を戻す（UPSTREAM.md の「フッターの名前の欄を削った」）
- FolderInfo.title を DB（home_items）に保存する。列がなければ足す
- 名前の入力中はランチャーの検索欄ではなく、名前の欄にキーボードが向くこと。入力を終えたら検索欄に戻ること（常にキーボードが出ているランチャーなので、ここが一番の注意点）
- 候補（FolderNameProvider）を取り込むかどうかを決める

## Acceptance Criteria

- [x] docs/spec.md のフォルダの項が名前付けに合わせて直っている
- [x] 開いたフォルダの下の欄で名前を付け・変え・消せる。空のときは上流と同じヒントが出る
- [x] 名前を出す設定のとき、ホームのフォルダアイコンの下に名前が出る
- [x] 名前が再起動後も残る
- [x] 名前の入力を終えると、キーボードが検索欄に戻る
- [x] TalkBack の読み上げが上流と同じ


## Notes

**2026-12-19T15:14:44Z**

上流の FolderNameProvider（候補）ごと取り込んだ（CollectionInfo・FolderNameInfos・FolderNameSuggestionLoader・FolderNameEditText・ExtendedEditText は path=、FolderInfo は上流に寄せた）。名前は favorites の TITLE 列（既存）に ModelWriter で保存。フッターは常に出す（上流と同じ）。キーボードは HomeFolder.onBackKey で検索欄に戻す。タッチで開いたときは HomeFolder.requestFocus で名前の欄にもフォーカスを渡さない。戻るジェスチャーの左右の端を BaseDragLayer の system gesture region に入れ、ジェスチャーの押し下げで編集が終わってフォルダが閉じるのを防いだ。戻るは上流と同じくトップの floating view の onBackInvoked へ。Pixel 10 で、付ける・変える・消す、ヒント、完了・戻るキー・戻るジェスチャー・外側のタッチで確定、再起動後に残る、名前を隠す設定での非表示、TalkBack の「Folder: Tools, 2 items」を確かめた。
