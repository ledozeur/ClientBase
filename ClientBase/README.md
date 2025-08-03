# ClientBase - RESTful Приложение для Управления Клиентами

Spring Boot RESTful API для управления информацией о клиентах и контактными данными с безопасной аутентификацией и комплексными CRUD операциями.

##  Возможности

- **Управление Клиентами**: Полные CRUD операции для данных клиентов
- **Управление Контактами**: Отдельная обработка контактной информации
- **RESTful API**: RESTful эндпоинты с правильными HTTP методами
- **Безопасность**: Spring Security с HTTP Basic Authentication
- **База Данных**: PostgreSQL с JPA/Hibernate
- **Документация**: Swagger/OpenAPI интеграция
- **Валидация**: Валидация входных данных с Bean Validation
- **Docker Support**: Контейнеризированное развертывание с Docker Compose
- **Тестирование**: Интеграционные тесты для всех CRUD операций
- **DTO Support**: Отдельные DTO классы для API запросов






 **Получите доступ к приложению**
   - Приложение: http://localhost:8080
   - **Swagger UI**: http://localhost:8080/swagger-ui.html
   - API Docs: http://localhost:8080/v3/api-docs

### Вариант 2: Локальная Разработка

 **Настройте PostgreSQL**
   ```sql
   -- Подключитесь к PostgreSQL и создайте базу данных (если необходимо)
   CREATE DATABASE postgres;
   ```

 **Обновите конфигурацию базы данных** в `src/main/resources/application.yml`
   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://localhost:5432/postgres
       username: postgres
       password: "ваш_пароль"
   ```

**Соберите и запустите приложение**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

##  API Документация

### Swagger UI
После запуска приложения, откройте Swagger UI для интерактивной документации:
```
http://localhost:8080/swagger-ui.html
```

**Особенности Swagger UI:**
- Интерактивное тестирование API
- Автоматическая документация всех эндпоинтов
- Группировка по тегам (Clients, Contacts)
- Примеры запросов и ответов
- Валидация входных данных

### Базовый URL
```
http://localhost:8080/api
```

### Эндпоинты Клиентов

| Метод | Эндпоинт | Описание |
|--------|----------|-------------|
| GET | `/clients` | Получить всех клиентов |
| GET | `/clients/{clientId}` | Получить клиента по ID |
| POST | `/clients` | Создать нового клиента |
| PUT | `/clients/{clientId}` | Обновить клиента |
| DELETE | `/clients/{clientId}` | Удалить клиента |

### Эндпоинты Контактов

| Метод | Эндпоинт | Описание |
|--------|----------|-------------|
| GET | `/contacts` | Получить все контакты |
| GET | `/contacts/{id}` | Получить контакт по ID |
| POST | `/contacts` | Создать новый контакт |
| PUT | `/contacts/{id}` | Обновить контакт |
| DELETE | `/contacts/{id}` | Удалить контакт |

##  Аутентификация

Приложение использует HTTP Basic Authentication:

- **Имя пользователя**: `admin`
- **Пароль**: `123!`

### Пример с curl:
```bash
curl -u admin:123! http://localhost:8080/api/clients
```

### Безопасность
-  CSRF защита отключена (REST API)
-  HTTP Basic Authentication
-  Все `/api/**` эндпоинты защищены
-  Swagger UI доступен без аутентификации

## Примеры API

### Создать Клиента
```bash
curl -X POST http://localhost:8080/api/clients \
  -H "Content-Type: application/json" \
  -u admin:123! \
  -d '{
    "name": "Иван",
    "lastName": "Иванов",
    "contact": {
      "phone": "+7123456789",
      "email": "ivan.ivanov@example.com"
    }
  }'
```

### Получить Всех Клиентов
```bash
curl -X GET http://localhost:8080/api/clients \
  -u admin:123!
```

### Обновить Клиента
```bash
curl -X PUT http://localhost:8080/api/clients/1 \
  -H "Content-Type: application/json" \
  -u admin:123! \
  -d '{
    "name": "Мария",
    "lastName": "Петрова",
    "contact": {
      "phone": "+7987654321",
      "email": "maria.petrova@example.com"
    }
  }'
```

### Удалить Клиента
```bash
curl -X DELETE http://localhost:8080/api/clients/1 \
  -u admin:123!
```

##  Схема Базы Данных

### Таблица Клиентов
```sql
CREATE TABLE clients (
    client_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    contact_id BIGINT REFERENCES contacts(id)
);
```

### Таблица Контактов
```sql
CREATE TABLE contacts (
    id BIGSERIAL PRIMARY KEY,
    phone VARCHAR(20) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);
```

##  Конфигурация

### Environment Profiles

#### Профиль Разработки (по умолчанию)
```yaml
spring:
  profiles:
    active: dev
  datasource:
    url: jdbc:postgresql://localhost:5432/postgres
    username: postgres
    password: "!1LedozeuR1!msc"
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

#### Профиль Продакшена
```yaml
spring:
  profiles:
    active: prod
  datasource:
    url: jdbc:postgresql://localhost:5432/postgres
    username: postgres
    password: "!1LedozeuR1!msc"
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
```

### Swagger Configuration
```yaml
springdoc:
  api-docs:
    path: /v3/api-docs
  swagger-ui:
    path: /swagger-ui.html
    operationsSorter: method
    tagsSorter: alpha
    docExpansion: none
```

### Конфигурация Безопасности
- CSRF защита отключена (REST API)
- HTTP Basic Authentication
- Все эндпоинты `/api/**` требуют аутентификации
- Swagger UI доступен без аутентификации

##  Тестирование

Запустите интеграционные тесты:
```bash
mvn test
```

Приложение включает комплексные интеграционные тесты для:
- CRUD операций с клиентами
- CRUD операций с контактами
- Обработки ошибок
- Валидации

##  Docker

### Сборка приложения
```bash
docker build -t clientbase .
```

### Запуск с Docker Compose
```bash
docker-compose up -d
```

### Остановка приложения
```bash
docker-compose down
```

### Docker Configuration
```yaml
version: '3.8'
services:
  postgres:
    image: postgres:15
    environment:
      POSTGRES_DB: postgres
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: "!1LedozeuR1!msc"
    ports:
      - "5432:5432"
  
  app:
    build: .
    depends_on:
      - postgres
    environment:
      SPRING_PROFILES_ACTIVE: dev
    ports:
      - "8080:8080"
```

## Структура Проекта

```
src/
├── main/
│   ├── java/org/example/
│   │   ├── config/
│   │   │   ├── SecurityConfig.java          # Конфигурация безопасности
│   │   │   └── SwaggerConfig.java           # Конфигурация Swagger
│   │   ├── controller/
│   │   │   ├── ClientController.java        # REST контроллер клиентов
│   │   │   └── ContactController.java       # REST контроллер контактов
│   │   ├── dto/
│   │   │   └── ClientRequest.java           # DTO для запросов клиентов
│   │   ├── entity/
│   │   │   ├── Client.java                  # Сущность клиента
│   │   │   └── Contact.java                 # Сущность контакта
│   │   ├── exception/
│   │   │   ├── ExceptionHandler.java        # Глобальный обработчик ошибок
│   │   │   └── ResourceNotFoundException.java # Исключение для не найденных ресурсов
│   │   ├── repository/
│   │   │   ├── ClientRepository.java        # Репозиторий клиентов
│   │   │   └── ContactRepository.java       # Репозиторий контактов
│   │   ├── service/
│   │   │   ├── ClientService.java           # Сервис клиентов
│   │   │   └── ContactService.java          # Сервис контактов
│   │   └── ClientBaseApplication.java       # Главный класс приложения
│   └── resources/
│       └── application.yml                  # Конфигурация приложения
└── test/
    └── java/org/example/
        ├── ClientCrudIntegrationTest.java   # Интеграционные тесты клиентов
        └── ContactCrudIntegrationTest.java  # Интеграционные тесты контактов
```


