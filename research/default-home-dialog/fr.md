# French as used in France

- Title: Définir Caret Launcher comme application d'accueil par défaut ?
- Set as default: Définir par défaut
- Just try it: Juste essayer

## Back-translation into English

- Title: Set Caret Launcher as the default home app?
- Set as default: Set as default
- Just try it: Just try (it)

## Notes

- Android words matched: in French Android, Settings > Apps > "Applications par défaut" > "Application d'accueil", and the system role dialog reads "Définir <app> comme application d'accueil par défaut ?", with the button "Définir par défaut". The title follows that dialog's wording, and button 1 reuses the system's own button label, so the person sees the same words again on the next screen.
- Register: the existing strings use "vous" (imperatives such as "Choisissez", "Appuyez"). The title and buttons use infinitives, as Android does in French, so no form of address appears; they are consistent with the "vous" register.
- Capitalization: sentence case, as French Android uses for dialog titles and buttons.
- Punctuation: French typography puts a space before "?". The space in the title is a non-breaking space (U+00A0) so the "?" never wraps onto its own line; in strings.xml it can be written as `\u00A0` if preferred.
- "Juste essayer" (13 characters) is the natural, short way to say "just try it" on a button; "Définir par défaut" is 18 characters, slightly over 15, but it is the exact system label and still fits as a button.
