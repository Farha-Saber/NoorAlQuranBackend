# NoorAlQuranBackend

## متطلبات التشغيل
- JDK 21
- IntelliJ IDEA
- MySQL Server شغال
- قاعدة البيانات `noor_quran` والجداول الخمسة الموجودة في `database/noor_quran_schema.sql`

## خطوات الإعداد
1. افتح المشروع في IntelliJ.
2. افتح `src/main/resources/application.properties`.
3. غيّر `spring.datasource.password` إلى كلمة مرور MySQL المحلية.
4. غيّر `app.jwt.secret` إلى نص عشوائي سري لا يقل عن 32 بايت. لا ترفع هذا الملف بكلمة مرورك إلى Git.
5. من Maven اضغط Reload All Maven Projects.
6. شغّل `NoorAlQuranBackendApplication`.

الإعداد `spring.jpa.hibernate.ddl-auto=validate` يتحقق من الجداول الموجودة ولا ينشئها أو يحذفها.

## اختبار الخدمة
افتح:
`http://localhost:8080/api/health`

المتوقع:
`{"status":"OK","application":"NoorAlQuranBackend"}`

## واجهات API
كل المسارات ما عدا التسجيل والدخول والصحة تتطلب:
`Authorization: Bearer YOUR_JWT_TOKEN`

### التسجيل
POST `/api/auth/register`
```json
{"username":"Test User","email":"test@example.com","password":"Password123"}
```

### الدخول
POST `/api/auth/login`
```json
{"email":"test@example.com","password":"Password123"}
```

### بيانات المستخدم
GET `/api/users/me`
PUT `/api/users/me/name`
```json
{"username":"New Name"}
```
PUT `/api/users/me/password`
```json
{"oldPassword":"Password123","newPassword":"NewPassword123"}
```

### تقدم القراءة
GET `/api/progress`
PUT `/api/progress`
```json
{"surahNumber":1,"ayahNumber":5}
```

### العلامات المرجعية
GET `/api/bookmarks`
POST `/api/bookmarks`
```json
{"surahNumber":2,"ayahNumber":255,"note":"آية الكرسي"}
```
DELETE `/api/bookmarks/1`

### التسبيح
GET `/api/tasbeeh`
POST `/api/tasbeeh`
```json
{"dhikr":"سبحان الله","count":33}
```
PATCH `/api/tasbeeh/1`
```json
{"count":34}
```
DELETE `/api/tasbeeh/1`

### التحديات
GET `/api/challenges`
PUT `/api/challenges`
```json
{"challengeId":"daily-reading","currentProgress":3,"completed":false}
```

## ملاحظات النطاق
هذا Backend مكتمل للهوية والحساب وتخزين تقدم القراءة والعلامات والتسبيح والتحديات وفق الجداول الخمسة. محتوى القرآن والتفسير والصوت والأذكار والأحاديث والدروس ومواقيت الصلاة والتعرف الصوتي تحتاج تكاملات ومصادر مستقلة ولم يتم الادعاء بأنها ضمن هذه النسخة.
