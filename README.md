## Стек
- Java 17
- JUnit 5
- RestAssured
- Jackson
- AssertJ

## Как запустить локально
Нужны **Java 17** и **Maven 3.9+**.

```bash
mvn test
```

### Конфигурация
По умолчанию тесты ходят в `https://petstore.swagger.io/v2`.

Можно переопределить URL:

```bash
mvn -Dpetstore.baseUrl=https://petstore.swagger.io/v2 test
```

Включить подробный HTTP-лог:

```bash
mvn -Dpetstore.httpDebug=true test
```

## Структура
- `src/main/java` — клиент, API-обёртки и модели (переиспользуемые для сотен тестов)
- `src/test/java` — тесты (сценарии)

## Что покрыто
- GET / POST / PUT / DELETE
- Pet CRUD + поиск с несколькими query-параметрами
- Store order CRUD + inventory
- User flow: create → login (query params) → update → logout → delete