# базовый образ для сборки проекта: alpine linux с maven (сборка проекта) и eclipse-temurin (JDK) + alias на образ
FROM maven:3.10.3-eclipse-temurin-25-alpine AS builder

# Устанавливаем рабочую директорию
WORKDIR /app

# копируем pom.xml
COPY pom.xml .

# загрузка зависимостей
# это занимает много времени, поэтому если остался кэш с предыдущих сборок - указываем его
# ВАЖНО: обязателен docker BuildKit
RUN --mount=type=cache,target=/root/.m2 mvn dependency:go-offline

# копируем исходный код
COPY src ./src

# запуск сборки с пропуском запуска тестов (подразумевается, что запуск тестов производится перед деплоем)
# результат - /app/app.jar
RUN --mount=type=cache,target=/root/.m2 mvn package -DskipTests

# базовый образ alpine linux + JDK (без инструментов сборки)
FROM eclipse-temurin:25-jre-alpine

# смена рабочей директории
WORKDIR /app

# копируем .jar в новый образ
COPY --from=builder /app/target/*.jar app.jar

# копирование скрипта, который создаст переменные среды для сервиса
COPY entrypoint.sh /app/entrypoint.sh
# настройка прав скрипта
RUN chmod +x /app/entrypoint.sh

# запуск контейнера такой командой
ENTRYPOINT ["/app/entrypoint.sh"]