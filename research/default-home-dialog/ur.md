# Urdu

- Title: Caret Launcher کو اپنی ڈیفالٹ ہوم ایپ بنائیں؟
- Set as default: بطور ڈیفالٹ سیٹ کریں
- Just try it: صرف آزمائیں

## Back-translation into English

- Title: Make Caret Launcher your default home app?
- Set as default: Set as default
- Just try it: Just try (it)

## Notes

- Android words matched: Settings uses "ڈیفالٹ ایپس" (Default apps) and "ہوم ایپ" (Home app), so the title says "ڈیفالٹ ہوم ایپ", the same as the system's role dialog ("… کو اپنی ڈیفالٹ ہوم ایپ کے بطور سیٹ کریں؟"). Android's Urdu for the "Set as default" button is "بطور ڈیفالٹ سیٹ کریں", used here as is so the person sees the same words again in the system dialog that follows.
- Title verb: "بنائیں" (make) is shorter and reads more naturally than repeating "کے بطور سیٹ کریں", and it keeps the title from echoing the system dialog word for word.
- Register: polite imperative with "آپ" forms ("کریں", "بنائیں", "آزمائیں"), the same as the app's existing strings ("تلاش کریں", "شامل کریں", "بند کریں").
- "Just try it": "صرف آزمائیں" (only try) is short and natural; "بس آزمائیں" would also work but is more colloquial.
- Length: "بطور ڈیفالٹ سیٹ کریں" is 20 characters, over the ideal 15, but it is Android's own wording and Urdu script is compact on screen. A shorter fallback, if needed, is "ڈیفالٹ بنائیں" (13).
- Urdu has no capitalization. The title starts with the Latin app name, so in strings.xml it may need a leading right-to-left mark (U+200F), as Android's own Urdu strings do, so the line lays out right to left.
