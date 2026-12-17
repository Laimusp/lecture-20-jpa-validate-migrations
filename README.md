# Тема 20 · Вариант 10 · Проверка схемы

### До: сломанная миграция

В `V1__init.sql` таблица `product` была создана без столбца `price`, хотя в сущности `Product` поле `price` объявлено с `@Column(nullable = false, precision = 12, scale = 2)`.

При запуске `mvn verify` на пустой базе PostgreSQL Flyway применил `V1__init.sql`, после чего Hibernate в режиме `validate` остановил запуск приложения с реальной ошибкой:

```text
INFO  o.f.core.internal.command.DbMigrate      : Migrating schema "public" to version "1 - init"
INFO  o.f.core.internal.command.DbMigrate      : Successfully applied 1 migration to schema "public", now at version v1 (execution time 00:00.008s)
ERROR j.LocalContainerEntityManagerFactoryBean : Failed to initialize JPA EntityManagerFactory: Unable to build Hibernate SessionFactory  [persistence unit: default] ; nested exception is org.hibernate.tool.schema.spi.SchemaManagementException: Schema validation: missing column [price] in table [product]
```

### После

V2 добавляет price с типом numeric(12, 2). Уже существующие строки получают 0,
затем миграция снимает значение по умолчанию. Новые товары должны иметь цену.
Схему меняет только Flyway. Hibernate сверяет поля с таблицей при старте.
В профиле prod даже при попытке передать ddl-auto=update извне метод validateOnly
оставляет проверку validate. Сервис открывает транзакцию для записи или чтения.
У товара только простые поля, дополнительных запросов за связанными объектами нет.

### Запуск

JDK 25, Maven 3.9 и отдельная пустая база PostgreSQL course на localhost:5432.
Учебные логин и пароль — course. Для другой базы задайте DB_URL, DB_USER и DB_PASSWORD.
Можно поднять базу командой `docker compose up -d` при свободном порте 5432.

- `mvn test` проверяет файлы настроек без базы.
- `mvn clean verify` также проверяет запрет update в prod, чтение из PostgreSQL после
  очистки памяти Hibernate, отрицательную цену и пустое название.
- `mvn spring-boot:run -Dspring-boot.run.profiles=prod` проверяет запуск с готовой схемой.

Чтобы повторить ошибку на отдельной пустой базе, ограничьте Flyway первой миграцией
через переменную SPRING_FLYWAY_TARGET=1 и выполните `mvn clean verify`.
Снимите ограничение и повторите проверку, чтобы применить V2.
