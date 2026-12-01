# Translating the brief

You are given a language name (LANG) and its Android resource qualifier (Q). The directory is
`/Users/malt03/Documents/projects/TextLauncher/research/search-equivalents` (DIR).

1. Translate the Japanese file `DIR/brief.ja.md` into LANG, for native speakers of LANG, and write
   it to `DIR/briefs/Q.md`.
2. Write to `DIR/briefs/Q.prompt.txt` one sentence in LANG that says: "Read the file
   DIR/briefs/Q.md and do what it asks." (with DIR and Q filled in; keep the path as it is).

Rules:

- Translate faithfully and naturally; keep the Markdown structure.
- Replace `{LANGUAGE}` with the name of the language written in LANG itself (for example
  "русский язык" for Russian; say which variety for regional ones, such as Brazilian Portuguese),
  and `{ANSWER}` with `DIR/Q.md`.
- Keep the quoted example characters and words (Japanese, Latin, Russian and so on) exactly as
  they are: they are examples of characters, not text to translate. Translate the explanations
  around them.
- Keep these in English as they are: the headings `## Patterns`,
  `## Effects of the planned decomposition` and `## Notes`, the words must / nice to have /
  not needed / none, and the terms NFKC and NFD.
- Do not answer the questions in the brief yourself, and write no other files.

Reply with "done" only.
