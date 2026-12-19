---
id: Tex-zlnr
status: closed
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

上流の作り（r2）: DeviceProfileBuilder が仕様ファイル（ResponsiveSpecsProvider など）から WorkspaceProfile を作る。createWorkspaceProfileResponsiveGrid は inv.numRows を行数として、使える高さから余白と隙間を引いた残りを行数で割ってセルの高さを出し、cellSpec（アイコン 57dp（`iconSize52dp`。見た目 52dp）、文字 12sp、縦向きの間隔 0dp）の中身を CellContentDimensions.resizeToFitCellHeight でセルに収める（間隔 → アイコン → 文字の順に、グリッド全体で一律に縮める）。ラベルを隠す設定（isItemLabelHidden）もここで効く。

## 決めたこと（2026-12-18）

調べた経緯は research/launcher3-phone-grid（上流の行数では縦長のスマートフォンも5行になる）と research/responsive-grid-rows（行数の数え方ごとの、実機での行数の比較）。

- 上流から変えるのは行数（`InvariantDeviceProfile.numRows`）だけ。グリッドの選び方（列数・フォルダの行数と列数）、仕様ファイルの選び方、ウィンドウごとの寸法の計算（`DeviceProfileBuilder` 以降）は r2 のまま使う
  - r2 の `InvariantDeviceProfile.initGridForDisplayOption` の `numRows = closestProfile.numRows;` だけを `CaretLauncher:` の印付きで、アプリから渡す行数の計算に置き換える（列数の `DeviceGridState` と同じく、アプリから渡す）
- 仕様ファイルは上流の `spec_fallback_*.xml` をそのまま使い、Caret Launcher 用には書かない。ホームのアイコンは `spec_fallback_workspace_cell.xml` の 57dp（`iconSize52dp`。画像の 92% が見えるので、見た目 52dp。今の 56dp は Large Phone の `iconImageSize`）
- 行数の数え方は「resp:pitch」: 一番小さいウィンドウに対して、上流の `ResponsiveSpecsProvider.getCalculatedSpec`（`spec_fallback_workspace.xml` の高さの仕様）で N 行のセルの高さと行の間の隙間を出し、「セルの高さ ＋ 隙間 ≥ 57dp ＋ 12dp × 2（81dp）」を満たす一番大きい N を行数にする。計算式は書き写さず、上流のクラスを呼ぶ
  - 一番小さいウィンドウ: ホームを出す向きのうち一番小さい幅と高さ（キーボードは閉じた状態。折りたたみの内側は2パネルなので幅は半分）。大画面は全部の向き、スマートフォン（折りたたみの外側を含む）はホームが回らないので縦向き（回転 0）だけ（2026-12-19 に決定。逆さまの縦向きはカットアウトが下に来て小さく、出さない画面のために1行減るため）。行数は回転・折りたたみ・分割画面・キーボードで変わらない
  - 使える高さは、上流の `availableResponsiveHeight` と同じく、ウィンドウの高さから上のインセットとホットシート（Caret Launcher では検索欄）の高さを引いたもの
  - 行数は名前の表示・非表示で変えない（今と同じ）
- 分割画面など、ウィンドウがディスプレイより小さいとき（2026-12-19）: セルの高さは、そのときのウィンドウではなく「今のディスプレイ・今の向きで分割しないときのウィンドウ」（`WindowManager.getMaximumWindowMetrics()`）の高さで上流の計算をして決める。全画面のときは上流とまったく同じ結果になる。分割画面ではセルが同じディスプレイの全画面のときと同じ高さになり、収まらない分は縦にスクロールする（今の挙動とほぼ同じ。上流のように、行を低いウィンドウに押し込んでアイコンを縮めることはしない）
  - 上流から外れるのは、DeviceProfileBuilder に渡すウィンドウの高さを、分割しないときのウィンドウの値に替える1か所だけ
  - 幅はそのときのウィンドウに合わせる（上流のまま）。左右に分割するとセルが狭くなり、アイコンは上流の `getIconSmallerThan` で段階的に縮む。セルの幅が一番小さい段階（57dp）を下回るほど狭いウィンドウ（5列で約 340dp、6列で約 400dp 未満）では、アイコンがセルからはみ出すが、特殊な状況なので許容する。動作確認はしない
  - 横にはスクロールしない
- 見込みの行数（research/responsive-grid-rows。ステータスバー 54dp と仮定した計算）: 多くの端末で今と同じ。1行減るのは Pixel 6 Pro・7 Pro（9 → 8）、8 Pro・9 Pro XL・10 Pro XL（10 → 9）、Pixel Fold（7 → 6）。セルは 66〜73dp、隙間は 14〜17dp になり、見た目は今（隙間なし、セル 80〜89dp）と変わる
- 見た目（2026-12-19）
  - 左右の余白と列の間の隙間も上流のまま（`spec_fallback_workspace.xml` の幅の仕様: 左右の余白は画面の幅の約6.6%ずつ、列の間の隙間は約1.25%）。今の左右 8dp・隙間なしから変わり、置いてあるウィジェットも隙間のぶん少し小さくなる
  - 全アプリ一覧と検索結果も上流の寸法にする（AllAppsProfile を上流から取り込み、`spec_fallback_all_apps*.xml` の値を使う）。このチケットに含める
  - 名前を出したときのアイコンの縮み方は、実装してエミュレータで見てから判断する。セルが 66〜73dp なので、多くの端末で間隔が詰まり、アイコンが一段（55dp や 52dp）小さくなる見込み（概算）。見た目が悪ければ、そこで考える

進め方:
1. 行数の計算をアプリ側に書き（今の GridSpec の行数の部分を置き換える）、互換の InvariantDeviceProfile から呼ぶ
2. WorkspaceProfile の作り方は上流のまま呼ぶ。検索欄をホットシートの高さとして渡す方法を決める（上流は余白の計算にホットシートの高さを足す）
3. DeviceProfileBuilder・DeviceProfile.kt はホットシート・タスクバー・オーバービュー・ボトムシートを削った derived= にする。DeviceProfile の ref= の互換クラスを置き換える
4. GridSpec の独自の計算（labels() など）を消す。全アプリ一覧と検索結果の寸法も上流の AllAppsProfile で決める

注意:
- スクロールの可否の判定（HomeScrollView。行数とセルの高さだけに依存）を壊さないこと。キーボードが出ていてグリッドが収まらないときだけスクロールする
  - スクロールできる高さは今のまま「アイテムがある一番下の行まで」。ただし見えている高さより短くはしない（HomeScrollView の `max(usedHeight, visibleHeight)`）。変えない（2026-12-19 に決定）
  - 分割画面でキーボードが下がっているとき（ドラッグ中など）も同じ制限がかかり、一番下のアイテムより下の空いた行に落とせない場合がある。本来は「ドラッグ中はグリッド全体までスクロールできる」べきだが、エッジケースで、スクロールできる高さを動的に変えるとデグレの元になるので、特別な対応はしない（自然に実装した形のままでよい）
- 隙間はウィジェットの大きさの計算にも入る
- 行数が減る端末では、グリッドの移し替え（GridSizeMigration）で収まらないアイテムが消える（docs/spec.md 5.1）。これはそのままでよい（2026-12-18 に決定。手当てはしない）
- 名前を出すとき、収まらなければアイコンが一律に小さくなる（上流と同じ）。普通の文字サイズでの縮み方をスクリーンショットで見せて判断をあおぐ。大きな文字サイズでも確かめる
- docs/spec.md 5.1・5.2 と docs/launcher3-porting.md のグリッドの行を直す

## 実装の状況（2026-12-19）

- 実装した: r2 の DeviceProfile・DeviceProfileBuilder・WorkspaceProfile を derived=、レスポンシブ グリッドのクラスと spec_fallback_*.xml を path= で取り込み、GridSpec が DeviceProfileBuilder でプロファイルを作る。行数は IDP の RowCounter（resp:pitch）、分割画面の高さは realBounds（分割しないときのウィンドウ）。2パネルの全アプリ一覧は1パネル分の列（上流は2パネル分で、左のパネルに10列が詰まった）
- エミュレータの行数: 全部の向きで数えた最初の実装では Pixel 10 が 8（見込みは 9）、10 Pro Fold は 8、Tablet は 8。スマートフォンを縦向きだけで数えるようにして、Pixel 10 は 9、Tablet は 8、10 Pro Fold は 8（内側の画面で決まるので変わらない）
- 見込みとずれた理由: 一番小さいウィンドウが逆さまの縦向き（カットアウトが下）で、高さが 845dp ではなく 817dp だった。research/responsive-grid-rows の「訂正」に書いた。全部の向きで数えると resp:pitch は多くのスマートフォンで今より1行減るので、スマートフォンは縦向きだけで数えることにした（2026-12-19、ユーザーが決定）
- 分割画面は、ホームのタスクを分割画面に入れられない（`am start --windowingMode 6` でも前に出るだけ）ので、エミュレータで確かめられていない。高さはウィンドウによらず realBounds から取る作り
- 名前を出したときの見た目は、スクリーンショットとユーザー自身が名前を出して確かめ、了承を得た（2026-12-19）
- ドラッグは Pixel 10・10 Pro Fold・Tablet で確かめた

## Acceptance Criteria

- [x] ホームの WorkspaceProfile が上流の createWorkspaceProfileResponsiveGrid で作られ、GridSpec の独自の文字サイズ・間隔・収める処理がなくなっている
- [x] 行数が上の「resp:pitch」で決まり、Pixel 10・10 Pro Fold・Tablet のエミュレータで research/responsive-grid-rows の見込み（9・8・8）と一致する
- [x] ホームのアイコンが 57dp（spec_fallback の cellSpec）
- [x] キーボードが出ていてグリッドが収まらないときだけスクロールできる
- [x] 分割画面では、セルの高さが同じディスプレイの全画面のときと同じで、収まらない分は縦にスクロールできる（幅は上流のまま。動作確認は高さだけ）※エミュレータではホームのタスクを分割画面に入れられず動かして確かめられないので、高さをウィンドウによらず realBounds（分割しないときのウィンドウ）から取る作りで確認に代えた
- [x] 名前を出す設定で、端末の文字サイズを最大にしても名前がセルからはみ出さない（アイコンが一律に縮む）
- [x] 全アプリ一覧と検索結果の寸法が上流の AllAppsProfile（spec_fallback_all_apps*.xml）で決まっている
- [x] 名前を出したときのアイコンの縮み方を、スマートフォン・折りたたみ・タブレットのスクリーンショットで見てもらい、了承を得ている
- [x] スマートフォン・折りたたみ・タブレットでホーム・ドラッグ・ウィジェットが動く
- [x] docs が直っている

