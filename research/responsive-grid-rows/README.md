# レスポンシブ グリッドに移したとき、ホームの行数はどう変わるか

## 経緯

ホームの寸法を Launcher3 のレスポンシブ グリッド（android-17.0.0_r2）で決める方針で、行数だけは Caret Launcher が決めることにした（[launcher3-phone-grid](../launcher3-phone-grid/README.md) の結論。上流の行数のままでは、縦長のスマートフォンも5行になる）。行数の決め方は「一番小さいウィンドウで、上流の計算で出したセルの高さが、セルの中身の最小の高さ以上になる一番大きい N」とする案。この案で、実際の端末の行数が今からどう変わるかを計算した（2026-12-18）。

## 方法

[rows.py](rows.py) で、今のロジックと新しいロジックの行数を、Pixel の実機の画面サイズで計算した。結果の全体は [result.txt](result.txt)（`python3 -I rows.py` の出力）。

- 画面のサイズと密度: Android SDK の端末定義（`cmdline-tools/latest/lib/sdklib/sdklib.core.jar` の `nexus.xml`）。Pixel 10 と 10 Pro Fold は手元の AVD の設定。Pixel 10 Pro と 10 Pro XL は定義がないので、9 Pro・9 Pro XL と同じ画面とみなした
- グリッドを選ぶ大きさ: 今の GridSpec と同じく、全部の画面と向きのうち一番小さい幅と高さ（`GridSpec.minAvailableSize`、`WindowManagerProxy.estimateWindowBounds`）
  - スマートフォン: 縦向きで、上にステータスバー、下にジェスチャー ナビゲーションのバー（24dp）。横向きは縦横を入れ替えるので、縦向きより小さくならない
  - 大画面（短い辺が 600dp 以上）: 上にカットアウトかステータスバーの高さ、下は 0（互換のリソースの `taskbar_size` が 0dp）。折りたたみの内側は2パネルなので幅は半分
  - ステータスバーの高さは、わかるもの（エミュレータで測った Pixel 10・10 Pro Fold・Tablet）以外は 54dp（Pixel 10 のエミュレータの値）とした
- 列数とアイコンの大きさ: r1 の `device_profiles.xml` の候補から、`invDistWeightedInterpolate` と同じ計算（近い3つ、距離の5乗で重みづけ、一番近い候補のアイコンを超えない）
- 今のロジック（`GridSpec.from`）: ページ = 高さ − 検索欄（56dp ＋ 8dp × 2）− 余白 8dp × 2、行数 = ページ ÷（アイコン ＋ 12dp × 2）
- 新しいロジック: 使える高さ = 高さ − 検索欄（ホットシートの代わり）。上流の `spec_fallback_workspace.xml`（上の余白 1%、下の余白 5.5%、行の間の隙間 2%。残りをセルで割る。`CalculatedResponsiveSpec` と同じ丸め）で、セルの中身は `spec_fallback_workspace_cell.xml` のアイコン（57dp。`iconSize52dp` という名前だが値は 57dp）。中身の最小の高さは、今と同じく アイコン ＋ 12dp × 2 とした。そのうえで次の2つを出した
  - resp:cell: セルの高さが 81dp 以上になる一番大きい N
  - resp:pitch: セルの高さと隙間の和（行の間隔）が 81dp 以上になる一番大きい N
- 参考として、隙間 0・余白 8dp の Caret Launcher 用の仕様ファイルを書いた場合（own spec）も出した。今の式のアイコンを 57dp にしたものと同じになる
- 上流の計算の写しが合っていることは、r2 のテストのダンプ（`DeviceProfileDumpTest/phonePortrait.txt`）の値で確かめた。使える高さ 1918px から、上の余白 19px、隙間 38px、セル 328px が出る
- 今のロジックの写しが合っていることは、エミュレータに保存されたグリッド（`com.android.launcher3.prefs.xml` の `migration_src_workspace_size`）で確かめた。Pixel 10 は 5,9、Pixel 10 Pro Fold は 5,8、Pixel Tablet は 6,8 で、計算と一致した

## 結果

ステータスバー 54dp（わかるものは実測）での行数。「セル」は今のロジックのセルの高さ。

| 端末 | 大きさ (dp) | 列 | 今 | セル | resp:cell | セル | resp:pitch | セル＋隙間 | own spec |
|---|---|---|---|---|---|---|---|---|---|
| Pixel 4a / 5 | 393×773 | 5 | 8 | 85 | 7 | 81 | 8 | 69＋14 | 8 |
| Pixel 6 / 6a / 7 / 7a / 8 / 8a | 411×836 | 5 | 9 | 83 | 7 | 89 | 9 | 66＋15 | 9 |
| Pixel 6 Pro / 7 Pro | 411×813 | 5 | 9 | 81 | 7 | 86 | 8 | 73＋15 | 8 |
| Pixel 8 Pro / 9 Pro XL / 10 Pro XL | 448×919 | 5 | 10 | 83 | 8 | 84 | 9 | 73＋17 | 10 |
| Pixel 9 / 9a / 10（実測） | 411×845 | 5 | 9 | 84 | 7 | 90 | 9 | 66＋16 | 9 |
| Pixel 9 Pro / 10 Pro | 427×874 | 5 | 9 | 87 | 7 | 93 | 9 | 69＋16 | 9 |
| Pixel Fold | 350×647 | 5 | 7 | 80 | 5 | 98 | 6 | 80＋11 | 6 |
| Pixel 9 Pro Fold | 426×798 | 5 | 8 | 89 | 7 | 85 | 8 | 72＋14 | 8 |
| Pixel 10 Pro Fold（実測） | 426×796 | 5 | 8 | 88 | 7 | 84 | 8 | 72＋14 | 8 |
| Pixel Tablet（実測） | 800×776 | 6 | 8 | 86 | 7 | 82 | 8 | 70＋14 | 8 |

ステータスバーを 40dp にすると、今のロジックで Pixel 9 Pro・10 Pro・9 Pro Fold が1行増える。resp:cell は 9 Pro・10 Pro・Pixel Fold が1行増え、resp:pitch は 8 Pro・9 Pro XL・10 Pro XL が1行増える。どの列も増え方は似ていて、今との差の傾向は変わらない。

## 結論

- 上流の `spec_fallback` のまま「セルの高さ ≥ アイコン ＋ 24dp」で数えると（resp:cell）、どの端末も今より1〜2行減る。余白（合わせて 6.5%）と行の間の隙間（2% ずつ）に高さを取られるため
- 行の間隔（セル＋隙間）で数えると（resp:pitch）、多くの端末で今と同じ。減るのは、6 Pro・7 Pro・8 Pro・9 Pro XL・10 Pro XL・Pixel Fold の1行。今ぎりぎり入っている端末で、余白の 6.5% とアイコンの 1dp 増（56 → 57dp）が効く。ただしセルは 66〜73dp と、アイコン（57dp）に近い高さになり、上下の空きの多くは隙間が受け持つ
- 隙間 0 の Caret Launcher 用の仕様ファイル（own spec）なら、今との違いはアイコンが 57dp になる分だけで、減るのは 6 Pro・7 Pro・Pixel Fold の1行
- アイコンの大きさは、レスポンシブでは `cellSpec` で決まり、`spec_fallback` ではどの端末も 57dp になる（今は候補の補間で、スマートフォン 56dp、タブレット 60dp）
- 行数が減ると、グリッドの移し替えで収まらないアイテムが消える（docs/spec.md 5.1）。どの数え方を選ぶにしても、移行で行数が減る端末の扱いを決める必要がある
