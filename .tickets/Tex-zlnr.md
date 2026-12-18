---
id: Tex-zlnr
status: open
deps: [Tex-6585]
links: []
created: 2026-12-18T02:04:37Z
type: task
priority: 2
assignee: Koji Murata
parent: Tex-6ct0
tags: [launcher3, upstream, home]
---
# ホームのグリッドをレスポンシブ グリッドに移し、ホームのセルを上流の WorkspaceProfile で決める

r2 の上流と同じく、ホームの寸法をレスポンシブ グリッドの部品で決める。これで、ホームのアイコンの文字サイズ・間隔と、名前が収まらないときの処理が上流のコードのままになる。

今の作り: ホームの寸法は GridSpec（アプリ独自）が決め、DeviceProfile は取り込んだコードが読む値だけを持つ ref= の入れ物。行数は「アイコン＋24dp」が入るだけ詰める（docs/spec.md 5.1。キーボードで見える範囲が変わるため）。名前を出すときの文字サイズ・間隔・収める処理は 2d12cd3 で GridSpec.labels() に書いた独自の作り（上流の2つの処理を組み合わせ、収まらなければ名前を隠す）。

上流の作り（r2）: DeviceProfileBuilder が仕様ファイル（ResponsiveSpecsProvider など）から WorkspaceProfile を作る。createWorkspaceProfileResponsiveGrid は inv.numRows を行数として、使える高さから余白と隙間を引いた残りを行数で割ってセルの高さを出し、cellSpec（アイコン 52dp、文字 12sp、縦向きの間隔 0dp）の中身を CellContentDimensions.resizeToFitCellHeight でセルに収める（間隔 → アイコン → 文字の順に、グリッド全体で一律に縮める）。ラベルを隠す設定（isItemLabelHidden）もここで効く。

進め方（2026-12-18 の見込み）:
1. cellSpec は使える高さ（maxAvailableSize）で選ばれるので、まずそれでアイコン・文字・間隔を決める
2. その値で今と同じく入るだけの行数を出し、互換の InvariantDeviceProfile の numRows に入れる（行数を上書きする点だけ上流と違う。今も違う）
3. WorkspaceProfile の作り方は上流のまま呼ぶ。ホットシートは高さ0として渡す（余白の計算にホットシートの高さが足されるため。確かめる）
4. DeviceProfileBuilder・DeviceProfile.kt はホットシート・タスクバー・オーバービュー・ボトムシートを削った derived= にする。DeviceProfile の ref= の互換クラスを置き換える
5. GridSpec の独自の計算（labels() など）を消す。全アプリ一覧の AllAppsProfile も上流のものにできるか見る

決めること・注意:
- 使える高さとして何を渡すか（キーボードを閉じたときの高さなど）。スクロールの可否の判定（HomeScrollView。行数とセルの高さだけに依存）を壊さないこと
- 余白とセル同士の隙間が spec_fallback_workspace.xml の値（画面に対する割合）に変わり、見た目が変わる。隙間はウィジェットの大きさの計算にも入る
- 行数が変わるとグリッドの移し替え（GridSizeMigration）が走り、配置が詰め直されることがある
- 名前を出すとき、収まらなければアイコンが一律に小さくなる（上流と同じ）。大きな文字サイズで確かめる
- docs/spec.md 5.1・5.2 と docs/launcher3-porting.md のグリッドの行を直す

## Acceptance Criteria

- [ ] ホームの WorkspaceProfile が上流の createWorkspaceProfileResponsiveGrid で作られ、GridSpec の独自の文字サイズ・間隔・収める処理がなくなっている
- [ ] 行数の決め方（入るだけ詰める）とスクロールの可否は今と同じ
- [ ] 名前を出す設定で、端末の文字サイズを最大にしても名前がセルからはみ出さない（アイコンが一律に縮む）
- [ ] スマートフォン・折りたたみ・タブレットでホーム・ドラッグ・ウィジェットが動く
- [ ] docs が直っている

