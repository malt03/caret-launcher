# The default home app dialog

Translations made on 2026-11-30. When Caret Launcher is opened from its app icon while it is not the default home app, it shows a dialog with a title and two buttons, and no other text. The first button goes on to the system's dialog for the default home app; the second closes the dialog, and the person keeps trying the launcher.

The developer decided the English and Japanese texts:

| | English | Japanese |
|---|---|---|
| Title | Make Caret Launcher your default home app? | Caret Launcher をデフォルトのホームアプリにしますか？ |
| Button 1 | Set as default | 設定する |
| Button 2 | Just try it | 試すだけ |

The app name is the string `app_name` put into the title (`%1$s`), so zh-CN shows "Caret 桌面" ([app-name](../app-name/README.md)).

## Method

- One subagent (Claude) per language with a strings.xml in the app (79 languages; the English variants en-AU, en-CA, en-GB and en-IN take the English text as it is).
- Each one was asked to answer as a native speaker of its language, by [brief.md](brief.md) with the language, its strings.xml and its answer file filled in. The brief is in English for every language.
- It read only its own language's strings.xml, to match the register of the app's existing strings, and matched the words Android uses in that language for the default home app ("Default apps" > "Home app", and the system's dialog "Set <app> as your default home app?").
- It wrote its answer, with a back-translation into English and notes, to its own file ([de.md](de.md) and so on). The files are named after the app's resource qualifiers (`values-<qualifier>`).

## Results

| Language | Title | Button 1 | Button 2 | Buttons in English |
|---|---|---|---|---|
| [af](af.md) | Stel Caret Launcher as jou verstektuisprogram? | Stel as verstek | Probeer net | Set as default / Just try |
| [am](am.md) | Caret Launcher የእርስዎ ነባሪ የመነሻ መተግበሪያ ይሁን? | እንደ ነባሪ አቀናብር | ለመሞከር ብቻ | Set as default / Just to try (it) |
| [ar](ar.md) | هل تريد ضبط Caret Launcher كتطبيق الشاشة الرئيسية التلقائي؟ | ضبط كتطبيق تلقائي | تجربة فقط | Set as default app / Just a try (try only) |
| [as](as.md) | Caret Launcherক আপোনাৰ ডিফ’ল্ট গৃহ এপ্ হিচাপে ছেট কৰিবনে? | ডিফ’ল্ট হিচাপে ছেট কৰক | চেষ্টা কৰি চাওক | Set as default / Try it and see |
| [az](az.md) | Caret Launcher defolt əsas səhifə tətbiqi kimi ayarlansın? | Ayarlayın | Sadəcə sınayın | Set (it) / Just try (it) |
| [b+sr+Latn](b+sr+Latn.md) | Želite li da podesite Caret Launcher kao podrazumevanu aplikaciju za početni ekran? | Podesi | Samo isprobaj | Set / Just try it |
| [be](be.md) | Зрабіць Caret Launcher праграмай галоўнага экрана па змаўчанні? | Прызначыць | Толькі паспрабаваць | Assign (set) / Only try it |
| [bg](bg.md) | Да се зададе ли Caret Launcher като приложение за начален екран по подразбиране? | Задаване | Само за проба | Set / Just for a try |
| [bn](bn.md) | Caret Launcher-কে আপনার ডিফল্ট হোম অ্যাপ হিসেবে সেট করবেন? | সেট করুন | শুধু ট্রাই করুন | Set / Just try (it) |
| [bs](bs.md) | Postaviti Caret Launcher kao zadanu aplikaciju početnog ekrana? | Postavi kao zadano | Samo isprobaj | Set as default / Just try (it) |
| [ca](ca.md) | Vols definir Caret Launcher com a aplicació d'inici predeterminada? | Defineix | Només provar-la | Set / Just try it out (literally "only to try it") |
| [cs](cs.md) | Nastavit Caret Launcher jako výchozí domovskou aplikaci? | Nastavit | Jen vyzkoušet | Set / Just try (it) out |
| [da](da.md) | Vil du angive Caret Launcher som din standardapp til startskærm? | Angiv som standard | Bare prøv den | Set as default / Just try it |
| [de](de.md) | Caret Launcher als Standard-App für den Startbildschirm festlegen? | Festlegen | Nur ausprobieren | Set / Just try it out |
| [el](el.md) | Να οριστεί το Caret Launcher ως προεπιλεγμένη εφαρμογή αρχικής οθόνης; | Ορισμός ως προεπιλογή | Μόνο δοκιμή | Set as default / Just a try |
| [es-rUS](es-rUS.md) | ¿Quieres establecer Caret Launcher como tu app de pantalla principal predeterminada? | Establecer | Solo probar | Set / Just try (it) |
| [es](es.md) | ¿Establecer Caret Launcher como aplicación de inicio predeterminada? | Establecer | Solo probar | Set / Just try |
| [et](et.md) | Kas määrata Caret Launcher vaikimisi avakuva rakenduseks? | Määra vaikeseadeks | Ainult proovin | Set as default / I'm only trying (it) |
| [eu](eu.md) | Caret Launcher ezarri nahi duzu hasierako pantailako aplikazio lehenetsi gisa? | Ezarri lehenetsi gisa | Probatu soilik | Set as default / Just try it (literally "Try only") |
| [fa](fa.md) | ‏Caret Launcher به‌عنوان برنامه صفحه اصلی پیش‌فرض تنظیم شود؟ | تنظیم | فقط امتحان کردن | Set / Just trying (it out) |
| [fi](fi.md) | Asetetaanko Caret Launcher oletusaloitusnäyttösovellukseksi? | Aseta oletukseksi | Kokeile vain | Set as default / Just try it |
| [fr-rCA](fr-rCA.md) | Définir Caret Launcher comme application d'accueil par défaut? | Définir par défaut | Juste essayer | Set as default / Just try |
| [fr](fr.md) | Définir Caret Launcher comme application d'accueil par défaut ? | Définir par défaut | Juste essayer | Set as default / Just try (it) |
| [gl](gl.md) | Queres establecer Caret Launcher como aplicación de inicio predeterminada? | Establecer | Só probar | Set / Just try |
| [gu](gu.md) | Caret Launcherને તમારી ડિફૉલ્ટ હોમ ઍપ તરીકે સેટ કરીએ? | ડિફૉલ્ટ તરીકે સેટ કરો | ફક્ત અજમાવો | Set as default / Just try (it) |
| [hi](hi.md) | Caret Launcher को अपने डिफ़ॉल्ट होम ऐप्लिकेशन के तौर पर सेट करें? | सेट करें | सिर्फ़ आज़माएं | Set / Just try it |
| [hr](hr.md) | Želite li postaviti Caret Launcher kao zadanu početnu aplikaciju? | Postavi kao zadano | Samo isprobaj | Set as default / Just try (it) out |
| [hu](hu.md) | Beállítja a Caret Launcher alkalmazást alapértelmezett kezdőalkalmazásként? | Beállítás | Csak kipróbálom | Set / I'm just trying it |
| [hy](hy.md) | Սահմանե՞լ Caret Launcher-ը որպես գլխավոր էկրանի կանխադրված հավելված | Սահմանել | Պարզապես փորձել | Set / Just try (it) |
| [in](in.md) | Setel Caret Launcher sebagai aplikasi layar utama default? | Setel sebagai default | Coba saja | Set as default / Just try it |
| [is](is.md) | Viltu stilla Caret Launcher sem sjálfgefið heimaforrit? | Stilla sem sjálfgefið | Bara prófa | Set as default / Just try |
| [it](it.md) | Impostare Caret Launcher come app Home predefinita? | Imposta | Solo per provare | Set / Just to try it |
| [iw](iw.md) | להגדיר את Caret Launcher כאפליקציית ברירת המחדל לדף הבית? | הגדרה כברירת מחדל | רק לנסות | Setting as default / Just to try |
| [ka](ka.md) | გსურთ, Caret Launcher დააყენოთ ნაგულისხმევ მთავარ აპად? | დაყენება | მხოლოდ მოსინჯვა | Set / Just try it out |
| [kk](kk.md) | Caret Launcher әдепкі негізгі экран қолданбасы болсын ба? | Әдепкі ету | Тек сынап көру | Make default / Just try it out |
| [km](km.md) | កំណត់ Caret Launcher ជាកម្មវិធីទំព័រដើមលំនាំដើមរបស់អ្នកឬ? | កំណត់ជាលំនាំដើម | សាកល្បងសិន | Set as default / Try it first |
| [kn](kn.md) | Caret Launcher ಅನ್ನು ನಿಮ್ಮ ಡೀಫಾಲ್ಟ್ ಹೋಮ್ ಆ್ಯಪ್ ಆಗಿ ಸೆಟ್ ಮಾಡಬೇಕೇ? | ಡೀಫಾಲ್ಟ್ ಆಗಿ ಸೆಟ್ ಮಾಡಿ | ಪ್ರಯತ್ನಿಸಿ ನೋಡಿ | Set as default / Try it and see |
| [ko](ko.md) | Caret Launcher를 기본 홈 앱으로 설정하시겠습니까? | 기본으로 설정 | 사용해 보기 | Set as default / Try it out |
| [ky](ky.md) | Caret Launcher демейки башкы бет колдонмоңуз болсунбу? | Демейки кылуу | Сынап гана көрүү | Make default / Only try it out |
| [lo](lo.md) | ຕັ້ງ Caret Launcher ເປັນແອັບໜ້າຫຼັກເລີ່ມຕົ້ນຂອງທ່ານບໍ? | ຕັ້ງເປັນຄ່າເລີ່ມຕົ້ນ | ພຽງແຕ່ລອງໃຊ້ | Set as default / Just try it |
| [lt](lt.md) | Nustatyti „Caret Launcher“ kaip numatytąją pagrindinio ekrano programą? | Nustatyti | Tik išbandyti | Set / Just try it |
| [lv](lv.md) | Vai iestatīt Caret Launcher kā noklusējuma sākuma lietotni? | Iestatīt | Tikai izmēģināt | Set / Just try (it) |
| [mk](mk.md) | Да се постави Caret Launcher како стандардна апликација за почетен екран? | Постави | Само пробај | Set / Just try (it) |
| [ml](ml.md) | Caret Launcher എന്നതിനെ നിങ്ങളുടെ ഡിഫോൾട്ട് ഹോം ആപ്പായി സജ്ജീകരിക്കണോ? | ഡിഫോൾട്ടാക്കുക | പരീക്ഷിച്ചുനോക്കുക | Make default / Try it out |
| [mn](mn.md) | Caret Launcher-г өгөгдмөл нүүр апп болгох уу? | Тохируулах | Зөвхөн турших | Set / Only try |
| [mr](mr.md) | Caret Launcher हे तुमचे डीफॉल्ट होम ॲप म्हणून सेट करायचे आहे का? | डीफॉल्ट म्हणून सेट करा | फक्त वापरून पहा | Set as default / Just try it out |
| [ms](ms.md) | Jadikan Caret Launcher apl skrin utama lalai anda? | Tetapkan lalai | Cuba sahaja | Set as default / Just try it |
| [my](my.md) | Caret Launcher ကို မူရင်း ပင်မအက်ပ်အဖြစ် သတ်မှတ်မလား။ | မူရင်းအဖြစ် သတ်မှတ်ရန် | စမ်းသုံးရုံသာ | Set as default / Only try it out |
| [nb](nb.md) | Vil du angi Caret Launcher som standard startsideapp? | Angi som standard | Bare prøv | Set as default / Just try |
| [ne](ne.md) | Caret Launcher लाई आफ्नो डिफल्ट होम एप बनाउने हो? | डिफल्ट बनाउनुहोस् | चलाएर हेर्नुहोस् | Make default / Try it out |
| [nl](nl.md) | Caret Launcher instellen als je standaard startscherm-app? | Instellen | Alleen proberen | Set (it up) / Just try (it) |
| [or](or.md) | Caret Launcherକୁ ଆପଣଙ୍କ ଡିଫଲ୍ଟ ହୋମ ଆପ ଭାବେ ସେଟ କରିବେ? | ସେଟ କରନ୍ତୁ | ଚେଷ୍ଟା କରି ଦେଖନ୍ତୁ | Set / Try it and see |
| [pa](pa.md) | ਕੀ Caret Launcher ਨੂੰ ਆਪਣੀ ਪੂਰਵ-ਨਿਰਧਾਰਤ ਹੋਮ ਐਪ ਵਜੋਂ ਸੈੱਟ ਕਰਨਾ ਹੈ? | ਸੈੱਟ ਕਰੋ | ਬੱਸ ਅਜ਼ਮਾ ਕੇ ਦੇਖੋ | Set / Just try it and see |
| [pl](pl.md) | Ustawić Caret Launcher jako domyślną aplikację ekranu głównego? | Ustaw | Tylko wypróbuj | Set / Just try it |
| [pt-rPT](pt-rPT.md) | Definir o Caret Launcher como a sua app inicial predefinida? | Definir | Só experimentar | Set / Just try it |
| [pt](pt.md) | Definir o Caret Launcher como seu app de início padrão? | Definir como padrão | Só testar | Set as default / Just try it |
| [rm](rm.md) | Definir Caret Launcher sco app da partenza standard? | Definir sco standard | Mo empruvar | Set as default / Just try (it) |
| [ro](ro.md) | Setezi Caret Launcher ca aplicație prestabilită de ecran de pornire? | Setează | Doar încerc | Set / Just trying |
| [ru](ru.md) | Сделать Caret Launcher главным экраном по умолчанию? | Сделать | Просто попробовать | Make it so (literally "Make") / Just try it |
| [si](si.md) | Caret Launcher ඔබේ පෙරනිමි මුල් පිටු යෙදුම ලෙස සකසන්නද? | පෙරනිමි ලෙස සකසන්න | අත්හදා බලන්න | Set as default / Try it out |
| [sk](sk.md) | Nastaviť Caret Launcher ako predvolenú aplikáciu domovskej obrazovky? | Nastaviť | Len vyskúšať | Set / Just try |
| [sl](sl.md) | Želite Caret Launcher nastaviti kot privzeto aplikacijo za začetni zaslon? | Nastavi kot privzeto | Samo preizkusi | Set as default / Just try (it) |
| [sq](sq.md) | Të caktohet Caret Launcher si aplikacioni yt bazë i parazgjedhur? | Cakto si të parazgjedhur | Thjesht provoje | Set as default / Just try it |
| [sr](sr.md) | Желите ли да подесите Caret Launcher као подразумевану апликацију почетног екрана? | Подеси | Само пробај | Set / Just try (it) |
| [sv](sv.md) | Vill du ange Caret Launcher som standardstartapp? | Ange som standard | Bara testa | Set as default / Just try (it) |
| [sw](sw.md) | Ungependa kuweka Caret Launcher iwe programu yako chaguomsingi ya skrini ya kwanza? | Weka iwe chaguomsingi | Jaribu tu | Set it as default / Just try it |
| [ta](ta.md) | Caret Launcher ஐ இயல்பு முகப்பு ஆப்ஸாக அமைக்கவா? | இயல்பாக அமை | முயன்று பார் | Set as default / Try it out |
| [te](te.md) | Caret Launcher‌ను మీ ఆటోమేటిక్ హోమ్ యాప్‌గా సెట్ చేయాలా? | సెట్ చేయండి | ట్రై చేసి చూస్తాను | Set / I'll try it and see |
| [th](th.md) | ตั้งให้ Caret Launcher เป็นแอปหน้าแรกเริ่มต้นไหม | ตั้งเป็นค่าเริ่มต้น | แค่ลองใช้ | Set as default / Just try it |
| [tl](tl.md) | Itakda ang Caret Launcher bilang iyong default na home app? | Itakda bilang default | Subukan lang | Set as default / Just try (it) |
| [tr](tr.md) | Caret Launcher, varsayılan ana ekran uygulamanız olsun mu? | Varsayılan yap | Sadece dene | Make default / Just try |
| [uk](uk.md) | Зробити Caret Launcher головним додатком за умовчанням? | Налаштувати | Лише спробувати | Set up / Only try it |
| [ur](ur.md) | Caret Launcher کو اپنی ڈیفالٹ ہوم ایپ بنائیں؟ | بطور ڈیفالٹ سیٹ کریں | صرف آزمائیں | Set as default / Just try (it) |
| [uz](uz.md) | Caret Launcher birlamchi bosh ekran ilovasi sifatida tayinlansinmi? | Tayinlash | Sinab koʻrish | Assign / Try it out |
| [vi](vi.md) | Đặt Caret Launcher làm ứng dụng màn hình chính mặc định? | Đặt làm mặc định | Chỉ dùng thử | Set as default / Just try it out |
| [zh-rCN](zh-rCN.md) | 要将 Caret 桌面设为默认主屏幕应用吗？ | 设为默认 | 仅试用 | Set as default / Only try it out |
| [zh-rHK](zh-rHK.md) | 要將 Caret Launcher 設定為預設主畫面應用程式嗎？ | 設為預設 | 試用一下 | Set as default / Just try it out |
| [zh-rTW](zh-rTW.md) | 要將「Caret Launcher」設為預設主畫面應用程式嗎？ | 設為預設 | 先試用看看 | Set as default / Just try it out first |
| [zu](zu.md) | Setha i-Caret Launcher njengohlelo lwakho lokusebenza lwasekhaya oluzenzakalelayo? | Setha | Zama nje | Set / Just try (it) |
