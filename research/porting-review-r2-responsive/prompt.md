# レビュー依頼（サブエージェントへの原文）

あなたは Android ランチャー Caret Launcher（リポジトリ: /Users/malt03/Documents/projects/TextLauncher）のレビュアーです。コードは変更せず、読むだけにしてください（ビルドやエミュレータの操作も不要）。

## 背景

このアプリは AOSP の Launcher3 のコードを取り込んで使っています。取り込みの方針は docs/launcher3-porting.md、仕様は docs/spec.md（とくに 5.1 グリッド、5.5 2パネル）にあります。構成は次のとおりです。

- `third_party/launcher3/`: 上流のファイルをそのまま置く場所。`UPSTREAM.md` に、どのファイルをどの種類で取り込んだかが書いてある（`path=` は上流とバイト単位で同じ、`derived=` は上流を削ったり `CaretLauncher:` の印を付けて変えたもの、`ref=` は参照だけ、など）。`scripts/check-upstream.py third_party/launcher3` で上流と照合する
- `compat/launcher3-internal/`: 上流のクラスを削ったり差し替えたりした互換クラス（多くは `derived=`）
- `app/src/main/java/com/malt03/caretlauncher/`: アプリ側のコード

## レビューの範囲

直近のコミット 3d26758 から f6ceea6 まで（`git log 3d26758~1..f6ceea6`、`git diff 3d26758~1 f6ceea6`）。取り込み元を android-17.0.0_r2 に上げ、ホームの寸法を Launcher3 のレスポンシブ グリッド（DeviceProfile.kt、DeviceProfileBuilder、WorkspaceProfile、responsive/、spec_fallback_*.xml など）で決めるように移した変更です。決定の経緯は .tickets/Tex-zlnr.md、research/responsive-grid-rows/、research/launcher3-phone-grid/ にあります。上流のソースは `third_party/launcher3/UPSTREAM.md` と `scripts/check-upstream.py` から取得方法がわかります（必要ならスクリプトの読み方に従って上流のファイルと比べてください。ネットワークが使えなければ、そのことを書いてください）。

## 見てほしいこと

1. **上流からの取り込みが方針どおりか**: 種類（path= / derived= / ref= など）の選び方は適切か。`derived=` の変更は最小限で、すべての変更に `CaretLauncher:` の印と理由があるか。上流のロジックを書き写したり、上流で済むのにアプリ側で同じ計算をしている箇所はないか。逆に、上流のファイルに印のない変更が紛れていないか。UPSTREAM.md と docs/launcher3-porting.md の記述が実際のコードと合っているか
2. **責務の分担が適切か**: third_party（上流そのまま）、compat（上流の差し替え）、app（アプリ固有）の境界が妥当か。アプリ側の GridSpec・HomeScrollView・HomeController・HomeActivityContext・HomePreviewRenderer などが、上流のプロファイルに任せるべきことを抱えていないか。compat に、アプリ固有の判断（Caret Launcher の仕様）が入り込みすぎていないか、またはその逆
3. 上の2点に関わる範囲での、正しさの問題（たとえば、上流の値を使っているつもりで別の値を使っている、取り込んだ値リソースが上流の値と違う、など）

スタイルの好みや、範囲外の古いコードの問題は対象外です（ただし、この変更で悪化したものは含めてください）。

## 報告の形

日本語で、指摘ごとに「重さ（直すべき / 検討 / 軽微）」「場所（ファイル:行）」「何が問題か」「根拠（上流や docs との対応）」「直し方の案」を書いてください。確信が持てないものは、そう書いてください。指摘がない観点は「問題なし」と、確かめた範囲とともに書いてください。最後に全体の所感を数行で。
