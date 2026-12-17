# サブエージェント（web-fetch）とのやり取り

## 依頼

Read these official pages and answer, quoting the exact relevant sentences (short quotes) with the URL each came from:
1. https://support.google.com/googleplay/android-developer/answer/10787469 (Google Play Data safety section help): How does Google define "collection" of user data? Is data that is accessed or processed only on the device (never sent off the device) considered "collected"? Look for the on-device / ephemeral processing exemptions.
2. https://support.google.com/googleplay/android-developer/answer/10144311 (Google Play User Data policy): What must the privacy policy disclose? Does it require disclosing how the app "accesses" data even if not collected? Any wording about apps that collect no data still needing a privacy policy? Also any rules specific to accessing the list of installed apps (package visibility / QUERY_ALL_PACKAGES) - may be on https://support.google.com/googleplay/android-developer/answer/10158779.
3. https://developer.apple.com/app-store/app-privacy-details/ : How does Apple define "collect"? Is on-device processing excluded?
Report each definition verbatim-ish (short quotes) with its source URL.

## 報告

1. Google Play Data safety (10787469)
- "'Collect' means transmitting data from your app off a user's device."
- Not in scope: "On-device access/processing: User data accessed by your app that is only processed locally on the user's device and not sent off device"
- Ephemeral processing: data only stored in memory, retained "no longer than necessary to service the specific request in real-time"; still included in the form but not shown.
- End-to-end encrypted data is also out of scope.
- "Installed apps": "Information about the apps installed on a user's device."
- Caveat: the page was truncated at about 40k of 79k characters; the quotes above are from the verbatim part.

2. Google Play User Data policy (10144311)
- The policy "must, together with any in-app disclosures, comprehensively disclose how your app accesses, collects, uses, and shares user data."
- "Apps that do not access any personal and sensitive user data must still submit a privacy policy."
- "Even developers with apps that do not collect any user data must complete this form and provide a link to their privacy policy."
- "inventory of other apps on the device" is personal and sensitive user data. Example violation: "An app that accesses a user's inventory of installed apps and doesn't treat this data as personal or sensitive data".
- Prominent disclosure applies when access "may not be within the reasonable expectation of the user"; it "Cannot only be placed in a privacy policy or terms of service."

2b. QUERY_ALL_PACKAGES (10158779)
- "Play regards the inventory of installed apps queried from a user's device as personal and sensitive information."
- Allowed only where "your app's core user-facing functionality or purpose requires broad visibility into installed apps" (examples: device search, antivirus, file managers, browsers); needs the Permissions Declaration Form.

3. Apple App Privacy Details
- "'Collect' refers to transmitting data off the device in a way that allows you and/or your third-party partners to access it for a period longer than what is necessary to service the transmitted request in real time."
- "Data that is processed only on device is not 'collected' and does not need to be disclosed in your answers."
