# Brief: the default home app dialog

You are a native speaker of {LANGUAGE}, and you know Android well, including how its system screens are worded in your language.

Caret Launcher is an Android launcher (a home screen app). When someone opens it from its app icon while it is not their default home app, it shows a small dialog. The dialog has a title and two buttons, and no other text:

- Title. English: "Make Caret Launcher your default home app?" Japanese: 「Caret Launcher をデフォルトのホームアプリにしますか？」
- Button 1, which goes on to make it the default home app (it opens the system's own dialog for that). English: "Set as default". Japanese: 「設定する」
- Button 2, which closes the dialog: the person keeps using the launcher just to try it, without making it their default. English: "Just try it". Japanese: 「試すだけ」

Write the title and the two buttons in {LANGUAGE}.

Rules:

- Use the words Android itself uses in your language for this: the "Default apps" > "Home app" setting, and the system's dialog that asks "Set <app> as your default home app?". Someone who uses Android in your language should find the words they already know.
- Write it naturally. It need not be a word-for-word translation.
- Keep it short. The two buttons sit side by side at the bottom of the dialog, so keep each one short (ideally 15 characters or fewer; longer is fine if your language needs it).
- Keep the app name as it is: "Caret Launcher" (in Simplified Chinese for China, the app name is "Caret 桌面"; use that there).
- Use the same register (formal or informal address and so on) as the app's existing strings in your language, which are in {STRINGS}. Read that file only for this.
- Capitalize as Android does in your language for dialog titles and buttons.

Write your answer to {ANSWER}, in exactly this form (the three lines starting with "- Title:", "- Set as default:" and "- Just try it:" hold only the text itself, without quotes):

```
# {LANGUAGE}

- Title: …
- Set as default: …
- Just try it: …

## Back-translation into English

- Title: …
- Set as default: …
- Just try it: …

## Notes

(In English: the Android words you matched, the register you used, and any choice worth knowing.)
```

Read no other file than {STRINGS}, write no other file than {ANSWER}, and use no other tool. When you are done, reply only with "done".
