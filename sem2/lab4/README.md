# Лабораторная работа 4. Взаимодействие Spring и PostgreSQL

## Цель работы
Получить практические навыки работы с Spring Framework при взаимодействии с реляционной базой данных PostgreSQL: настройка подключения, создание сущностей JPA, работа с репозиториями Spring Data JPA, управление транзакциями, автоматическое создание схемы БД, а также выполнение дополнительного задания по расширению модели данных.

## Ход работы

## Настройка подключения к БД
Файл `src/main/resources/application.yaml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/fitness_db
    username: postgres
    password: 1111
    driver-class-name: org.postgresql.Driver
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

## Вывод
Получила практические навыки работы с Spring Framework при взаимодействии с реляционной базой данных PostgreSQL: настройка подключения, создание сущностей JPA, работа с репозиториями Spring Data JPA, управление транзакциями, автоматическое создание схемы БД, а также выполнение дополнительного задания по расширению модели данных.
