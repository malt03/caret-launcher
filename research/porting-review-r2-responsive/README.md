# r2 移行とレスポンシブ グリッド移行の、取り込みと責務分担のレビュー

## 経緯

Launcher3 の取り込み元を android-17.0.0_r2 に上げ（3d26758）、ホームの寸法をレスポンシブ グリッドで決めるように移した（1ff2d17〜f6ceea6、Tex-zlnr）。区切りがついたところで、上流からの取り込みと、third_party・compat・app の責務の分担が適切かを、別のエージェントにレビューしてもらった（2026-12-19）。

## 方法

- 実装した側の見立ては渡さず、コードと文書だけを読んでもらった。依頼文の原文は [prompt.md](prompt.md)、報告の原文は [report.md](report.md)
- レビュアーは上流のキャッシュ（r1・r2）と照合し、derived= の主なファイルは上流 r2 と全体を diff した。ビルドとエミュレータでの確認はしていない

## 結果

指摘は9件（直すべき1、検討3、軽微5）。実装した側で次を確かめた。

- 指摘1（ウィジェットの追加で NPE）: コード上は正しい。`WidgetSizeHandler` は Dagger のアプリ全体の IDP を使い、この IDP は `initGrid` を通らないので `displayInfo` が null のまま。r2 のマージで `getWidgetSizeOptions` が `idp.displayInfo.context` を読むようになった（r1 からの差分で `context.resources` から変わった）。ピッカーから追加するとき（`PendingAddWidgetInfo.getDefaultSizeOptions`）に落ちる見込み。エミュレータでの再現は未確認。Tex-zlnr の確認ではピッカーを開いただけで、追加はしていなかった
- 指摘2（ウィジェットの余白の二重計算）: `ShortcutAndWidgetContainer.getWidgetPadding` が残っていることを確認
- 指摘7（docs の上流名が古い）: `invDistWeightedInterpolate`・`filterByColumnCount`・`getPredefinedDeviceProfiles` は r2 の `src/` にないことを確認
- ほかの指摘は、報告の根拠を読んだ範囲で妥当と判断した（コードでは確かめていない）

## 結論

取り込みの方針（上流のプロファイルに寸法を任せ、差は印付きで局所化する）は守れている。ただし、上流のプロファイルが本物になったことが周りにまだ反映されていない。アプリ全体の IDP が初期化されないまま（指摘1）、プロファイルがない前提で書き写した処理（指摘2、3）、写し元の `ref=` と docs の上流名（指摘4、7）が残っている。指摘1はウィジェットの追加を壊している可能性が高く、最初に直す。
