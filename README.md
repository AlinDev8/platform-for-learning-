# Learning Platform - Учебная платформа

## Описание проекта

Учебная платформа для онлайн-курсов по ORM и Hibernate, разработанная на базе Spring Boot 3.2.0 с использованием Hibernate/JPA и PostgreSQL. Система предоставляет полный функционал для управления учебными курсами, пользователями, заданиями и тестированием.



## Технологический стек

- **JDK 17+**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **Hibernate ORM 6.3+**
- **PostgreSQL** (продакшен) + **H2** (тестирование)
- **Maven**


## Функциональность

### Основные модули:

- **Управление пользователями** (Студенты, Преподаватели, Администраторы)
- **Управление курсами** с категориями и тегами
- **Модульная структура** курсов (Курс → Модули → Уроки → Задания)
- **Система заданий** и проверки решений
- **Тестирование** с системой викторин (Quiz)
- **Запись на курсы** и отслеживание прогресса
- **Отзывы и рейтинги** курсов
- **Профили пользователей**


## Быстрый старт

### Предварительные требования

- **Java 21** или выше
- **Maven 3.6+**
- **PostgreSQL 15+**


### Способ 1: Локальный запуск

1. **Настройте переменные окружения или редактируйте src/main/resources/application.yml:**
SPRING_DATASOURCE_URL (по умолчанию jdbc:postgresql://localhost:5432/lms)
SPRING_DATASOURCE_USERNAME (по умолчанию postgres)
SPRING_DATASOURCE_PASSWORD (по умолчанию postgres)

**Запуск:**

mvn spring-boot:run
**После запуска Swagger UI доступен по адресу: http://localhost:8080/swagger-ui/index.html**

## REST

GET /api/users, POST /api/users, GET /api/users/{id}, PUT /api/users/{id}, DELETE /api/users/{id}
GET /api/courses, POST /api/courses, GET /api/courses/{id}, PUT /api/courses/{id}, DELETE /api/courses/{id}

## Тесты

Используется Testcontainers (PostgreSQL). Запуск:
mvn -Dtest=*Test test

## Стек

Spring Boot 3, Spring Data JPA, Hibernate
PostgreSQL, Testcontainers

### Аутентификация и роли

Включён Spring Security (HTTP Basic) с тестовыми пользователями (in-memory):
admin/admin (ROLE_ADMIN)
teacher/teacher (ROLE_TEACHER)
student/student (ROLE_STUDENT)

### Доступ:

/api/users/** — только ADMIN
/api/submissions/**, /api/quiz-submissions/** — TEACHER или ADMIN

остальное — доступно без аутентификации по умолчанию (можно усилить по необходимости)
