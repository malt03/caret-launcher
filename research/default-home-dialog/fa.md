# Persian

- Title: ‏Caret Launcher به‌عنوان برنامه صفحه اصلی پیش‌فرض تنظیم شود؟
- Set as default: تنظیم
- Just try it: فقط امتحان کردن

## Back-translation into English

- Title: Shall Caret Launcher be set as the default home screen app?
- Set as default: Set
- Just try it: Just trying (it out)

## Notes

- Android words matched: Persian Android calls the setting "برنامه‌های پیش‌فرض" > "برنامه صفحه اصلی", and the system's role dialog reads "‏%1$s به‌عنوان برنامه صفحه اصلی پیش‌فرض تنظیم شود؟". The title follows that dialog's wording exactly, with "Caret Launcher" in place of the app name, so it uses the familiar terms "برنامه صفحه اصلی" (home app) and "پیش‌فرض" (default).
- The title starts with an invisible RIGHT-TO-LEFT MARK (U+200F), just as Android's own Persian string does. Without it the line starts with the Latin "Caret Launcher", Android's first-strong text direction makes the paragraph left-to-right, and the question mark and word order show up wrong. Keep it when copying the line into strings.xml (or write it as `&#x200F;`).
- Register: the impersonal passive question "… تنظیم شود؟" is what Android uses here, and it avoids direct address. The app's existing strings use the polite plural (e.g. "انتخاب کنید"); none of these three strings addresses the user directly, so they fit that register.
- "Set as default": "تنظیم" ("Set") is the usual Persian Android button word, and it answers the title's "تنظیم شود؟" directly, like the Japanese 「設定する」. The longer "تنظیم به‌عنوان پیش‌فرض" (22 characters) also works if the button has room, but it repeats the title.
- "Just try it": "فقط امتحان کردن" (15 characters) uses the infinitive, which is how Persian buttons are usually worded ("بستن", "افزودن" in the app's own strings). It means keeping the app only to try it out.
- Persian has no letter case, so the capitalization rule does not apply.
