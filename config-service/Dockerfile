# نستخدم جافا 21 كبيئة تشغيل
FROM eclipse-temurin:21-jdk-alpine

# نحدد مجلد العمل داخل الحاوية
WORKDIR /app

# ننسخ ملف الـ jar الناتج إلى داخل الحاوية
COPY build/libs/*.jar app.jar

# أمر التشغيل
ENTRYPOINT ["java", "-jar", "app.jar"]