# آلة حاسبة Android بتصميم حديث

تطبيق آلة حاسبة بسيط واحترافي للأندرويد بتصميم داكن جميل وأزرار دائرية وتدرج لوني.

## المميزات

- واجهة عربية أنيقة.
- عمليات الجمع والطرح والضرب والقسمة.
- دعم النسبة المئوية `%`.
- زر مسح كامل `AC` وزر حذف آخر رقم `⌫`.
- نتيجة مباشرة أثناء الكتابة.
- أيقونة خاصة للتطبيق.
- يعمل على Android 6.0 وما فوق.

## طريقة استخراج ملف APK من GitHub

1. افتح GitHub وأنشئ مستودع جديد.
2. ارفع كل ملفات هذا المشروع كما هي.
3. من تبويب **Actions** اختر **Build Android APK**.
4. اضغط **Run workflow**.
5. بعد انتهاء البناء، ستجد ملف APK داخل **Artifacts** باسم:
   `Calculator-APK`
6. نزّل الملف وستجد داخله:
   `Calculator.apk`

## طريقة التشغيل من Android Studio

1. افتح Android Studio.
2. اختر **Open** وافتح مجلد المشروع.
3. انتظر تنزيل Gradle والمكتبات.
4. اضغط **Build > Build APK(s)**.
5. ستجد الملف في:
   `app/build/outputs/apk/debug/app-debug.apk`

## تغيير اسم التطبيق

افتح الملف:
`app/src/main/res/values/strings.xml`

وعدّل:
```xml
<string name="app_name">آلة حاسبة</string>
```

## تغيير ألوان التصميم

الألوان الأساسية موجودة داخل:
`app/src/main/java/com/nisha/calculator/MainActivity.java`

ابحث عن المتغيرات:
```java
bgStart, bgEnd, card, numberButton, functionButton, operatorButton, equalButton
```
