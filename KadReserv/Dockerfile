# Этап 1: Сборка приложения
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /app

# Копируем файлы сборки Gradle
COPY gradlew .
COPY gradle gradle
COPY build.gradle.kts .
COPY settings.gradle.kts .

# Даем права на выполнение и скачиваем зависимости (кеширование)
RUN chmod +x ./gradlew
RUN ./gradlew dependencies --no-daemon

# Копируем исходный код и собираем проект
COPY src src
RUN ./gradlew bootJar -x test --no-daemon

# Этап 2: Запуск приложения
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Копируем только собранный jar-файл из первого этапа
COPY --from=build /app/build/libs/*.jar app.jar

# Открываем порт (по умолчанию для Spring Boot — 8080)
EXPOSE 8080

# Запуск
ENTRYPOINT ["java", "-jar", "app.jar"]