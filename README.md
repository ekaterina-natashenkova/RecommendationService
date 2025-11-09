# Рекомендательная система для улучшения маркетинга и помощи сотрудникам в предложении персонализированных услуг клиентам - сервис, который будет рекомендовать клиентам банка новые банковские продукты.

## Описание проекта
Учебный проект для формирования рекомендаций по банковским продуктам на основе данных пользователей с учетом заданных правил.  
В проекте используется Spring Boot, база данных H2 содержащия данные о пользователях, продуктах и операциях пользователей ро продуктам.
***
## Описание окружения
- JDK 17  
- Maven  
- Spring Boot 3.4.11  
- База данных системы H2 (с режимом ReadOnly), хранящая данные о пользователях и их транзакциях, необходимых для выдачи рекомендаций (файл transaction.mv.db)  
- База данных системы PostgreSQL (с режимом Read/Write)  
- Swagger
- Postman
- JUnit 5

## Документация API
После запуска приложения документация доступна по адресам:  
Swagger UI: http://localhost:8080/swagger-ui.html
***
## Шаги развертывания

## Установка зависимостей
- spring-boot-starter-web (Spring Web (Web) - Build web, including RESTful, applications using Spring MVC. Uses Apache Tomcat as the default embedded container)  
- spring-boot-starter-jdbc (JDBC API (SQL) - Database Connectivity API that defines how a client may connect and query a database)  
- spring-boot-starter-test  
- h2 (H2 Database (SQL) - Provides a fast in-memory database that supports JDBC API and R2DBC access, with a small (2mb) footprint. Supports embedded and server modes as well as a browser based console application)  
- postgresql
- springdoc-openapi-starter-webmvc-ui
- lombok

## Настройка конфигураций (application.properties)
```
server.port=8080
spring.application.name=recommendation-service
```
### Подключение БД системы H2 для работы с клиентской базой
```
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.url=jdbc:h2:file:./transaction;DB_CLOSE_ON_EXIT=FALSE;AUTO_RECONNECT=TRUE
```
### Подключение БД системы PostgreSQL для хранения динамических правил рекомендаций
```
spring.datasource.url=jdbc:postgresql://localhost:5432/...
spring.datasource.username=...
spring.datasource.password=...
spring.datasource.driver-class-name=org.postgresql.Driver
```
### Подключение liquibase
```
spring.liquibase.change-log=classpath:/liquibase/changelog-master.yaml
spring.liquibase.enabled=true
```
### Настройка Hibernate
```
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.open-in-view=false
spring.jpa.show-sql=true
```
## Настройка конфигураций (application-test.properties)
#### Подключение БД системы PostgreSQL для тестирования и замеров производительности репозитория и кеша на реальных данных
```
spring.datasource.url=jdbc:postgresql://localhost:5432/Test
spring.datasource.username=test
spring.datasource.password=test
spring.datasource.driver-class-name=org.postgresql.Driver
```
---
## Запуск приложения
#### Сборка
```
...............
```
#### Запуск
```
...............
```
---
## Автор
Наташенкова Екатерина (ekaterina-natashenkova)
***
Последнее обновление: ноябрь 2025