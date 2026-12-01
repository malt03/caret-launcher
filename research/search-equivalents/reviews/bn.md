# Review: Bengali (bn)

Reviewed: `vowelSignsThatSplitIntoVowelSignsStayWhole` (the two bn rows), `asRa`. No other rows in the file use the Bengali block or carry a `bn` comment.

## Verdict

ok

The existing rows are right. Below are additions that cover Bengali behaviour the file does not test yet. One of them needs a small new table entry (khanda ta).

## Changes

None.

- `("ফে" to "ফোন") gives null`: correct, and this is exactly the case I asked for. ে (e-kar) must not find ো (o-kar). Code points are right: U+09AB U+09C7 in the query, U+09AB U+09CB U+09A8 in the name. `ফোন` is the Bengali label of the Phone app.
- `("ফো" to "ফোন") gives PREFIX`: correct.
- `asRa`: correct, and harmless for Bengali users. ৰ U+09F0 never occurs in Bengali text, and Bengali keyboards cannot type it, so folding it to র U+09B0 changes nothing for Bengali names. It helps people who type Assamese on a Bengali layout, which is common. `ঘৰ` (Assamese "house") and `ঘর` (Bengali "house/room") are real words.

## Additions

Vowel signs that stay whole (add to `vowelSignsThatSplitIntoVowelSignsStayWhole`):

- `("মে" to "মৌচাক") gives null`: e-kar must not find ou-kar either. ৌ U+09CC splits into ে U+09C7 + ৗ U+09D7, the same shape as ো.
- `("ফো" to "ফোন") gives PREFIX`: some keyboards (Bijoy-style layouts) emit ো as ে + া. NFKC composes them, so this must still find the name. This guards against a "stay whole" implementation that runs before composition.

Nukta (a mark split off a letter, so it matches one way):

- `("ঘড" to "ঘড়ি") gives PREFIX`: ড finds ড় U+09DC (Bengali label of Clock, `ঘড়ি`). People often type ড for ড়.
- `("ঘড়ি" to "ঘড়ি") gives EXACT`: precomposed U+09DC and ড + nukta (U+09A1 U+09BC) are the same. Both encodings occur in real text, because U+09DC is a composition exclusion.
- `("ঘড়" to "ঘডি") gives null`: a query with the nukta finds only the nukta letter.
- `("সময" to "সময় টিভি") gives PREFIX`: য finds য় (the name has U+09AF U+09BC or U+09DF). `সময় টিভি` is the Bengali name of a Bangladeshi news channel.

Digits (add to `digitsOfEveryScriptAreAscii`):

- `("২৪" to "Channel 24") gives PARTIAL`: Bengali keyboards type Bengali digits (`২৪` is U+09E8 U+09EA). Many Bangladeshi news apps have Latin names with ASCII digits.

Zero-width characters (add to `zeroWidthCharactersAreIgnored`):

- `("র্যাব" to "র‍্যাব") gives EXACT`: ra + ya-phala is written with a ZWJ (Avro inserts it). On Gboard people type it without one, which gives the reph form `র্যাব`. This pattern is common in English loanwords (`র‍্যাব`, `র‍্যাম`, `র‍্যাংকিং`).

Khanda ta (needs a new bn table entry: `ৎ` U+09CE → `ত্` U+09A4 U+09CD on both sides, applied after the zero-width removal):

- `("উৎসব" to "উত্‍সব") gives EXACT`: ত্ + ZWJ is the pre-Unicode-4.1 encoding of ৎ and is still found in older text. Without the table, ZWJ removal leaves `উত্সব`, which differs from `উৎসব`, so the result is null today.
- `("বিদ্যুত্" to "বিদ্যুৎ") gives EXACT`: typed with hasanta by people who cannot find the ৎ key.
- `("বিদ্যুত" to "বিদ্যুৎ") gives PREFIX`: `বিদ্যুত` is a very common variant spelling of `বিদ্যুৎ` ("electricity"; used in power-company and prepaid-meter apps).

If you do not want the table, these three rows give null. That is acceptable but worse. I would still add the first one as `null` to record the decision.

Chandrabindu (records the current rule; I am fine with it):

- `("চাদ" to "চাঁদ") gives null`: ঁ U+0981 is typed as its own character and no letter decomposes into it, so it stays a plain character. Leaving it out of a query is a spelling slip, and app names rarely contain it.

Assamese ra, the direction a Bengali-keyboard user hits:

- `("ঘর" to "ঘৰ") gives EXACT`: a Bengali keyboard has no ৰ, so this is how such a user finds an Assamese name.

## Notes

- The khanda-ta table has one small side effect. A query `উৎ` becomes `উত্`, which is then a prefix of conjuncts such as `উত্তর` (`উত্তরা ব্যাংক`). I think this is acceptable: real words almost never write those conjuncts with ৎ, so the extra hits are rare and harmless. If it bothers you, apply the rewrite only when ৎ is not followed by a Bengali consonant, but I would not complicate it.
- ৱ U+09F1 (Assamese wa) is not folded to anything. That is Assamese's concern; it does not affect Bengali.
- With ো kept whole, a Bijoy-style typist briefly sees no result for `কো` names while the query is `কে` (before া is typed). I said in my answer that this is acceptable.
- The app names (`সময় টিভি`, `Channel 24`, the Clock label `ঘড়ি`) come from general familiarity. I did not check them on a device or in the Play Store.
