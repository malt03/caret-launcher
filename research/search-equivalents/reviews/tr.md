# Review: Turkish (tr)

Reviewed: `trAzDotlessIAndSchwa` in `SearchTextTest.kt`. No other row is marked `tr`.

## Verdict

ok

The Turkish rows give what a Turkish user wants under the rules:

- `hatirlatici` finding `Hatırlatıcı` as PREFIX is right.
- `ı` not finding `i` is right under the one-way rule.
- `iş` finding `İşCep` and `bim` finding `BİM` as PREFIX are right. Each İ lowercases to `i` plus a dot, and the dot is left out of the query.
- `artı` not finding `ARTI` is the accepted gap.

The code points are correct and precomposed (checked with `unicodedata`): `İ` U+0130 (NFD I + U+0307), `ı` U+0131 (does not decompose), `ş` U+015F (NFD s + U+0327). The file has no stray U+0307. The names are real Turkish labels:

- `Hatırlatıcı`: Samsung Reminder.
- `İşCep`: Türkiye İş Bankası's app.
- `BİM`: the BİM market app.

## Changes

none

## Additions

Rows for the trAzDotlessIAndSchwa method (or a Turkish method of their own):

- `("hatırlatıcı" to "Hatırlatıcı") gives EXACT`: someone who types the correct `ı` gets an exact match. This checks that the new i-for-ı rule does not make a correct `ı` count as something left out.
- `("dosyalarim" to "Dosyalarım") gives PREFIX`: Samsung My Files in Turkish. This is an `ı` at the end of the name. Exact-length names are where "PREFIX, not EXACT" matters.
- `("kisiler" to "Kişiler") gives PREFIX`: the Contacts app. Dropping the cedilla is the commonest way Turks type without Turkish letters. This checks `ş` beside the `i`/`ı` rule.
- `("ogrenci" to "Öğrenci") gives PREFIX`: `ö` and `ğ` (breve) in one word. The ğ mark U+0306 is not yet tested on a Turkish word.
- `("isc" to "İşCep") gives PREFIX`: both kinds of leniency in one query (the dot of İ, and the cedilla of ş).
- `("istanbul" to "İstanbulkart") gives PREFIX`: the most common İ-initial word. Contacts and shortcuts often start with `İstanbul`.
- `("İş" to "İşCep") gives PREFIX`: a capital `İ` typed in the query (shift on the Turkish layout) lowercases to `i` plus a dot on both sides, so it must still find the name.
- `("yapi" to "Yapı Kredi") gives PREFIX`: a real bank app with `ı` inside a word followed by a space.
- `("kagit" to "Kâğıt") gives PREFIX`: the circumflex (U+0302) together with `ğ` and `ı` in one loanword.

## Notes

- `artı` / `ARTI` returning null is acceptable for now. All-caps names with `I` for `ı` happen with banks and state services, but people usually type such names without Turkish letters (`arti`), which works. If the reverse `ı` → `i` is ever added, it should be one rule for tr and az together.
- With the one-way rule, a capital `İ` in the query does not find names spelled with a plain `i` (`("İ" to "Instagram") gives null`). Search fields rarely start with shift, so this is acceptable. I did not add it as a row, because I would not want to assert it as desired behavior.
- Lowercasing with `Locale.ROOT` is still the right choice. A Turkish locale would turn `INSTAGRAM` into `ınstagram`.
- I did not check the Play Store labels of `İstanbulkart` and `Yapı Kredi` against the current listings. They are the usual spellings.
