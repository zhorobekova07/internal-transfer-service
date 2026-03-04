Internal Transfer Service

REST - сервис для внутреннего перевода денежных средств между счетами внутри банка.

Технологии:
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- PostgreSQL
- Docker, docker-compose
- Maven

Функциональность:
1. Перевод средств
POST/api/transfers
Проверкм:
- счет отправителя существует
- счет получателя существует
- счета разные
- статус счета ACTIVE
- достаточно средств

Транзакция сохраняется со статусом:
- SUCCESS
- FAILED

Используется:
- @Transactional
- DTO
- GlobalExceptionHandler

2. Выписка по счету
GET /api/accounts/{accountNumber}/statement
Параметры:
- from(LocalDate)
- to(LocalDate)
- page
- size

Функционал:
- фильтрация по дате
- сортировка по дате desc
- пагинация
- отображается(дата, тип операции, сумма, баланс после операции)

3. SQL - задания
файл: src/main/resources/sql/queries.sql
Реализованы запросы:
- ТОП - 5 счетов по количеству транзакций за последний месяц
- Общая сумма переводов за период
- Счета с отрицательным балансом
- Добавлен индекс для оптимизации

Инструкция запуска через Docker 
1. Собрать проект  -> mnv clean package
2. Запустить контейнеры -> docker-compose up --build
3. Приложение будет доступно -> http://localhost:8080


База данных
Данные для подключения:
- Database: bank
- Username: postgres
- Password: (установите свой пароль)
- Port: 5432

Архитектура
- controller - REST endpoints
- service - бизнес-логика
- repository - работа с БД
- entity - сущности
- dto - объекты передачи данных
- exception - обработка ошибок
- enums - статусы операций

Транзакционность
Переводы выполняются в рамках одной транзакции с использованием @Transactional

Логирование 
SpringBoot стандартное логирование