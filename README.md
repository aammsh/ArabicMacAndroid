# Arabic Mac — تخطيط ماك العربي لأندرويد

تطبيق أندرويد يضيف تخطيط **Arabic Mac** للوحات المفاتيح الخارجية (بلوتوث أو USB)، فتعمل كما يعمل التخطيط العربي في macOS.

An Android app that adds the macOS Arabic layout for physical keyboards.

**[تنزيل ArabicMac.apk](https://github.com/aammsh/ArabicMacAndroid/releases/download/latest/ArabicMac.apk)**

## التثبيت

1. نزّل [ArabicMac.apk](https://github.com/aammsh/ArabicMacAndroid/releases/download/latest/ArabicMac.apk) مباشرة، واسمح بالتثبيت من مصادر غير معروفة. إن كانت لديك نسخة 1.x فاحذفها أولًا.
2. صِل لوحة المفاتيح.
3. الإعدادات ← النظام ← اللغات والإدخال ← لوحة المفاتيح الفعلية ← اختر لوحتك ← **Arabic Mac**.

## الطبقات

- بلا تعديل وShift: كما في ماك تمامًا، والأرقام لاتينية دائمًا (123).
- طبقة Option في ماك تعمل هنا بمفتاح Alt الأيمن (AltGr، أو Option الأيمن في لوحات أبل)، ومعه Shift: الألف الخنجرية والمدة والألف الوصلية، وپ چ ڤ گ ک ی، و÷ و… و“ ” وغيرها.

الملف `keyboard_layout_arabic_mac.kcm` مولَّد آليًّا بـ `python3 tools/gen_kcm.py` من `tools/mac-arabic-map.json`، وهو الجدول نفسه المستخرج من نظام ماك لنسخة ويندوز، فلا يُعدَّل يدويًّا.

**الترقية من الإصدار 1.x:** تغيّر اسم الحزمة، فاحذف التطبيق القديم أولًا.

نسخة ويندوز: [ArabicMacWindows](https://github.com/aammsh/ArabicMacWindows).

## البناء

يُبنى ملف APK تلقائيًا عبر GitHub Actions عند كل رفع إلى `main`. محليًا (Android SDK وJDK 17): `gradle :app:assembleRelease`.

التوقيع الثابت يأتي من أسرار المستودع: `SIGNING_KEYSTORE_BASE64` و`SIGNING_STORE_PASSWORD` و`SIGNING_KEY_ALIAS` و`SIGNING_KEY_PASSWORD`. بدونها يوقَّع بمفتاح مؤقت.

## الشكر

مبني على مخرجات [ExKeyMo](https://github.com/ris58h/ExKeyMo) لـ ris58h.
