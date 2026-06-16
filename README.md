## Архитектура

Приложение использует классическую многослойную архитектуру:

* **Controller** - принимает REST-запросы и валидирует данные.
* **Service** - реализует бизнес-логику, управляет транзакциями, рассчитывает общую сумму заказа и отправляет события в брокер сообщений.
* **Repository** - обеспечивает доступ к базе данных через Spring Data JPA.
* **Flyway** - автоматически применяет миграции схемы базы данных при запуске приложения.

## Инструкция по запуску

### Запуск PostgreSQL

```bash
docker run -d \
  --name parnas_postgres \
  -p 5432:5432 \
  -e POSTGRES_DB=parnas_id_db \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=mysecretpassword \
  postgres:17.10
```

### Запуск RabbitMQ

```bash
docker run -d \
  --name parnas_rabbitmq \
  -p 5672:5672 \
  -p 15672:15672 \
  -e RABBITMQ_DEFAULT_USER=guest \
  -e RABBITMQ_DEFAULT_PASS=guest \
  rabbitmq:3-management
```

---

## Примеры cURL-запросов

### Создание нового заказа

```bash
curl -X POST http://localhost:8080/api/v1/orders \
     -H "Content-Type: application/json" \
     -d '{
       "customerName": "Arthur",
       "items": [
         {
           "productName": "Sintezator",
           "quantity": 1,
           "price": 75000.00
         }
       ]
     }'
```

### Получение списка заказов (с пагинацией и фильтрацией по статусу)

```bash
curl -X GET "http://localhost:8080/api/v1/orders?status=PENDING&page=0&size=10"
```

### Получение заказа по UUID

```bash
curl -X GET http://localhost:8080/api/v1/orders/{uuid}
```

### Обновление статуса заказа

```bash
curl -X PUT "http://localhost:8080/api/v1/orders/{uuid}/status?status=COMPLETED"
```

### Получение общего оборота по клиенту

```bash
curl -X GET "http://localhost:8080/api/v1/orders/total-amount?customerName=Artur"
```
