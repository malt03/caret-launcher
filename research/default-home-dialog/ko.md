# Korean

- Title: Caret Launcher를 기본 홈 앱으로 설정하시겠습니까?
- Set as default: 기본으로 설정
- Just try it: 사용해 보기

## Back-translation into English

- Title: Would you like to set Caret Launcher as the default home app?
- Set as default: Set as default
- Just try it: Try it out

## Notes

- Android words: Korean Android calls the setting 기본 앱 > 홈 앱 ("Default apps" > "Home app"), and the system role dialog asks "<앱>을(를) 기본 홈 앱으로 설정하시겠습니까?". The title follows that sentence exactly, so people see the same wording twice in a row (ours, then the system's). "기본으로 설정" is the usual Android/Samsung wording for "Set as default".
- Particle: the system string uses the generic 을(를) because it can't know the app name. Here the name is fixed, and "Launcher" is read 런처, which ends in a vowel, so I used 를 alone. It reads more naturally.
- Register: the existing strings use polite 합니다/하세요 forms ("선택하세요", "공유됩니다"), so the title uses the polite question form 하시겠습니까, as Android does. Buttons use plain noun or verb-stem labels (like "추가", "닫기" in the existing strings), as Android buttons do.
- "Just try it": "사용해 보기" (try using it) is short (6 characters) and makes it clear that the person keeps using the launcher without making it the default. A more literal "체험만 하기" or "써 보기만 하기" sounds stiff or awkward on a button.
- Capitalization doesn't apply to Korean.
