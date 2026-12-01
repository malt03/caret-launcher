# European Portuguese (pt-PT)

## Patterns

European Portuguese is written in a single script (Latin) with Western digits, no positional letter forms, and every diacritic it uses (á à â ã é ê í ó ô õ ú ç, plus the archaic ü) decomposes under NFD. The planned one-way decomposition already covers the most common habit, which is leaving the accents off when typing: "camara" finds "Câmara", "definicoes" finds "Definições", "seguranca" finds "Segurança Social", "financas" finds "Portal das Finanças". Ordinal indicators º U+00BA and ª U+00AA already become o and a under NFKC. Nothing else is a character-level equivalent in the same way hiragana and katakana are.

The only patterns worth recording are about punctuation and spacing, not letters:

1. **Hyphen, dot or space vs nothing inside app names**
   - Characters: U+002D HYPHEN-MINUS, U+002E FULL STOP, U+0020 SPACE vs no character
   - Direction: the query without the separator should find the name with it ("efatura" finds "e-Fatura", "autenticacaogov" finds "Autenticação.Gov", "sns24" finds "SNS 24", "mbway" finds "MB WAY"). The reverse (a separator in the query finds a name without one) is less important.
   - Frequency: occasional. Portuguese uses hyphens a lot (compound words, enclitic pronouns), and some public-service apps put dots or hyphens in their names, but most people type only the first word or two, so prefix matching already finds most of these.
   - Real examples: "e-Fatura", "Autenticação.Gov", "SNS 24", "MB WAY", "Via Verde", "id.gov.pt"
   - Need: nice to have. This is not specific to Portuguese.

2. **Typographic apostrophe vs straight apostrophe**
   - Characters: U+2019 RIGHT SINGLE QUOTATION MARK vs U+0027 APOSTROPHE
   - Direction: both ways
   - Frequency: rare. Portuguese seldom uses apostrophes ("d'Ouro", "copo d'água"), and they show up mostly in foreign brand names ("McDonald's").
   - Need: nice to have. Not specific to Portuguese.

Apart from those two, nothing in the suggested list applies:
- Two scripts for the same language: none
- Positional letter forms: none
- Characters that don't decompose, and what people type instead: none (every Portuguese letter with a diacritic decomposes)
- Variation between similar letters: none at the character level
- Digit types: none (Western digits only)
- Simplified/traditional Chinese: not applicable
- Intermediate keyboard states: none. Gboard's Portuguese (Portugal) layout gives precomposed letters through long-press. A physical Portuguese keyboard's dead keys (´ ` ^ ~) are composed by Android before the text is committed, so a bare accent is not normally committed on its own.

## Effects of the planned decomposition

none

Portuguese speakers treat á, ã, ç, etc. as accented forms of a, c, etc., not as separate letters of the alphabet (ç is "c cedilhado"). Leaving accents out is a very old habit (SMS, URLs, older keyboards), so "c" finding "ç" and "a" finding "ã" is exactly what people expect.

One minor gap, not a problem with the decomposition itself: because it only works in one direction, a query typed with the accent will not find an app name written without it. Some brand and app names drop accents (often names styled in capitals), so a user who types "radio" finds both forms, while one who types "rádio" finds only the accented one. I think this is rare: when searching, people tend to leave accents out, not add them. So I would not change the one-way rule for Portuguese.

## Notes

- **Spelling reform (Acordo Ortográfico de 1990):** in Portugal some people still write the pre-reform spellings with silent consonants ("acção"/"ação", "direcção"/"direção", "óptimo"/"ótimo", "actual"/"atual"). These are spelling variants, not character equivalents. They rarely matter for app names, and the user's own search strings can cover them, so I did not list them as patterns.
- **pt-PT vs pt-BR vocabulary:** many apps show Brazilian Portuguese names or have different names in the two variants ("Definições" vs "Configurações", "Contactos" vs "Contatos", "Ficheiros" vs "Arquivos", "Ecrã" vs "Tela"). This is vocabulary, not normalization, but a Portuguese user may type the European word and not find an app that has a Brazilian label. Partly, prefix matching helps ("conta" finds both "Contactos" and "Contatos"). The rest is better left to user-registered search strings.
- I am not sure exactly how some of the example apps are labelled on the device today (for example whether the label is "MB WAY" or "MBWAY", or whether a given retailer's app name has its accent). The patterns above don't depend on those details.
- I assumed the launcher's search field does not apply Gboard autocorrect. If it did, Gboard could insert accents automatically, which would make the one-way gap above more common.
