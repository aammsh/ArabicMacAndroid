# Arabic Mac — تخطيط ماك العربي لأندرويد

تطبيق أندرويد يضيف تخطيط **Arabic Mac** للوحات المفاتيح الخارجية (بلوتوث أو USB)، فتعمل كما يعمل التخطيط العربي في macOS.

An Android app that adds the macOS Arabic layout for physical keyboards.

## التثبيت

1. نزّل `ArabicMac.apk` من [آخر إصدار](../../releases/latest)، واسمح بالتثبيت من مصادر غير معروفة.
2. صِل لوحة المفاتيح.
3. الإعدادات ← النظام ← اللغات والإدخال ← لوحة المفاتيح الفعلية ← اختر لوحتك ← **Arabic Mac**.

نسخة ويندوز: [ArabicMacWindows](https://github.com/aammsh/ArabicMacWindows).

## البناء

يُبنى ملف APK تلقائيًا عبر GitHub Actions عند كل رفع إلى `main`. محليًا (Android SDK وJDK 17): `gradle :app:assembleDebug`.

## الشكر

مبني على مخرجات [ExKeyMo](https://github.com/ris58h/ExKeyMo) لـ ris58h.
