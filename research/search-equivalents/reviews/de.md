# Review: German (de)

Methods reviewed: `deSharpS`, `accentsMatchOneWay`, `decomposableLettersOfOtherLanguages`. No other rows are marked `de`.

## Verdict

ok

## Changes

None. Every existing row is what a German user wants:

- `deSharpS`: treating „ß“ and „ss“ the same on both sides, with an EXACT result, is right. „Fussball“ / „Fußball“ / „FUSSBALL“ and „Strasse“ / „Straße“ are the same word to a German reader: the „ss“ spellings are the Swiss spelling and the all-caps spelling, not different words. All the strings use U+00DF.
- `accentsMatchOneWay`: the rows are French examples, but the behaviour is what a German user expects of umlauts too: no mark in the query finds a letter with a mark, and a mark in the query finds only that mark. All the characters are precomposed (U+00E8, U+00E9, U+00C9).
- `decomposableLettersOfOtherLanguages`: („o“ to „öl“) PREFIX is fine for German. „Öl“ is also a German word, and German speakers do not object when „o“ finds „ö“; dictionaries file „ö“ under „o“. „ö“ is U+00F6.

## Additions

For `deSharpS`:

- `("strasse" to "STRAẞE") gives EXACT`: the capital sharp s „ẞ“ (U+1E9E) is used in all-caps names now that it is official (since 2017). Lowercasing turns it into „ß“ (U+00DF), so the ß table entry must run after lowercasing. This row guards that order.
- `("fus" to "Fußball") gives PREFIX`: documents that a query may stop halfway through the „ss“ that „ß“ becomes. That is fine, because a Swiss user typing „fuss…“ passes through „fus“.
- `("grüsse" to "Grüße") gives EXACT`: the Swiss spelling of a common word, with the umlaut typed.
- `("grusse" to "Grüße") gives PREFIX`: the umlaut is left out, and ß and ss are equal. This is not exact because the mark was left out.
- `("meß" to "Messenger") gives PREFIX`: a side effect of the two-way rule. „ß“ in the query also finds a real „ss“. That is acceptable and nobody would mind, but the row records that it is intended.

For umlauts, in `accentsMatchOneWay` or a new `de` method:

- `("obb" to "ÖBB") gives PREFIX`: the Austrian railways app (ÖBB, „Ö“ U+00D6). The umlaut is left out of the query.
- `("öbb" to "ÖBB") gives EXACT`
- `("munchen" to "MVG Fahrinfo München") gives PARTIAL`: an umlaut inside a real app name (Munich transport), found from the middle.
- `("über" to "Uber") gives null`: a marked query does not find an unmarked name. German users accept this, since typing „ü“ is deliberate.

For `apostrophesAndHyphensMayBeLeftOut` (German spells many compounds with a hyphen):

- `("email" to "E-Mail") gives PREFIX`: Samsung's mail app is called „E-Mail“ in German, and „email“ is how many people type it.
- `("e-mail" to "E-Mail") gives EXACT`
- `("sbahn" to "S-Bahn München") gives PREFIX`

## Notes

- The digraph spelling („ae“, „oe“, „ue“ typed for „ä“, „ö“, „ü“) from my answer is not covered by the rules. With the rules as they are, `("muenchen" to "München") gives null`. That is acceptable for now: German phone keyboards have umlaut keys, and leaving the umlaut out („munchen“) already works. The one visible downside is during typing. „mu“ finds „München“, then „mue“ loses it, which will surprise people who learned „ue“ as the ASCII spelling. If this stays out of scope, adding that null row would record the decision.
- Hyphens and spaces: „e mail“ will not find „E-Mail“, because spaces are not hyphens. That is fine. Ignoring spaces is listed as not handled.
- There are no German-specific problems with Kotlin's `lowercase()`: „ẞ“ becomes „ß“, and „ß“ stays as it is. „ß“ must not be uppercased anywhere, since that would turn it into „SS“. I am fairly, but not fully, sure the implementation only lowercases.
- I checked the code points with Python's `unicodedata`. All the German strings in the test and in my additions are precomposed.
