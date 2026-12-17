# プライバシー ポリシーの「収集」は、端末の外に送らない場合も含むか

## 経緯

Google Play に出すため、malt03.com に Caret Launcher のプライバシー ポリシーを置く。手元のテンプレート（malt03.com の `privacy-policy.mjs`）は AdMob を使うアプリ向けで、IP アドレスなどを集めると書いてある。Caret Launcher はインターネットの権限を持たず、何も外へ送らない。ポリシーに「データを集めない」と書いてよいか、つまり端末の中だけで扱う情報が「収集」に当たるかを調べた。

## 方法

- Google Play と Apple の公式ヘルプを読んだ（Web を読むサブエージェントに任せた。報告の原文は [subagent-report.md](subagent-report.md)）
- GDPR と日本の個人情報保護法は Web 検索で探した

## 結果

### Google Play

- データ セーフティでの定義: "'Collect' means transmitting data from your app off a user's device."（[10787469](https://support.google.com/googleplay/android-developer/answer/10787469)）
  - 対象外: "On-device access/processing: User data accessed by your app that is only processed locally on the user's device and not sent off device"
- ただし、ユーザーデータのポリシーでは、プライバシー ポリシーは「収集」だけでなく「アクセス」も書く必要がある: "comprehensively disclose how your app accesses, collects, uses, and shares user data"（[10144311](https://support.google.com/googleplay/android-developer/answer/10144311)）
  - 個人情報に一切アクセスしないアプリでも、プライバシー ポリシーは必要
  - 「端末にあるほかのアプリの一覧」は個人情報・機密情報に入る。インストール済みアプリの一覧にアクセスしながら、個人情報・機密情報として扱わないことは違反例に挙がっている
  - ユーザーが予想しないアクセスにはアプリ内での明示（prominent disclosure）が必要。プライバシー ポリシーに書くだけでは足りない
- `QUERY_ALL_PACKAGES` は、主な機能に必要なときだけ使え、申告が要る（[10158779](https://support.google.com/googleplay/android-developer/answer/10158779)）

### Apple（参考）

- "'Collect' refers to transmitting data off the device ..." 。"Data that is processed only on device is not 'collected'"（[App Privacy Details](https://developer.apple.com/app-store/app-privacy-details/)）

### 法令

- GDPR: 端末の中だけでの処理について、管理者（controller）に当たるかを示す公的な資料は、検索では見つからなかった。端末の中に留めても GDPR の検討が要らなくなるわけではない、という論評はある（[chino.io](https://www.chino.io/post/do-we-avoid-gdpr)）
- 日本の個人情報保護法: 「取得」の考え方は個人情報保護委員会の[ガイドライン（通則編）](https://www.ppc.go.jp/personalinfo/legal/guidelines_tsusoku/)や [Q&A](https://www.ppc.go.jp/personalinfo/faq/APPI_QA/) にある。端末の中だけで扱う場合に直接答える記述は、今回は確かめられなかった

### Caret Launcher の現状

- インターネットの権限はない。`allowBackup="false"` で、Google のバックアップにも出ない
- `QUERY_ALL_PACKAGES` は使わない。`<queries>` でランチャーに出るアプリ、ウィジェット、テキストの共有先を見る。これもインストール済みアプリの一覧（の一部）へのアクセスに当たる
- 端末の中で扱うのは、入力した検索文字列、検索から開いたアプリの記録（検索文字列とアプリとスコア。docs/spec.md 3）、アプリに足した検索キーワード、ホームの配置、通知（通知ドット用。通知へのアクセスを許可した場合だけ）。端末間の移行（device-to-device transfer）ではデータが新しい端末に移る

## 結論

- Google Play と Apple の定義では、端末の外に送らない情報は「収集」に当たらない。データ セーフティでは「データを収集しない・共有しない」と答えられる
- ただし Play のプライバシー ポリシーは「アクセス」も書く必要がある。「何も集めない」だけでなく、インストール済みアプリの一覧などに端末の中でアクセスすること、それを外に送らないことを書く
- ランチャーとしてアプリの一覧を見るのは主な機能そのものなので、ユーザーの予想を超えたアクセスには当たりにくい。アプリ内での明示が要るかは、審査で指摘されたら考える
- 法令上の判断（GDPR の管理者に当たるかなど）は、公的な資料で確かめられなかった。ポリシーの文面は Play の求めに合わせれば足りると考える
