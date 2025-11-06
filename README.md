# **Рекомендательная система для улучшения маркетинга и помощи сотрудникам в предложении персонализированных услуг клиентам - сервис, который будет рекомендовать клиентам банка новые банковские продукты.**
---
## **Описание проекта**
Учебный проект для формирования рекомендаций по банковским продуктам на основе данных пользователей с учетом заданных правил. <br>
В проекте используется Spring Boot, база данных H2 содержащия данные о пользователях, продуктах и операциях пользователей ро продуктам.
***
## **Описание окружения**
JDK 17 <br>
Maven <br>
Spring Boot 3.4.11 <br>
База данных системы H2 (с режимом ReadOnly), хранящая данные о пользователях и их транзакциях, необходимых для выдачи рекомендаций (файл transaction.mv.db) <br>
База данных системы PostgreSQL (с режимом Read/Write) <br>
***
## **Шаги развертывания**

## **Установка зависимостей**
Spring Web (Web) - Build web, including RESTful, applications using Spring MVC. Uses Apache Tomcat as the default embedded container. <br>
JDBC API (SQL) - Database Connectivity API that defines how a client may connect and query a database. <br>
H2 Database (SQL) - Provides a fast in-memory database that supports JDBC API and R2DBC access, with a small (2mb) footprint. Supports embedded and server modes as well as a browser based console application. <br>

Swagger и springdoc-openapi <br>
Spring Data JPA (API Jakarta Persistence, Hibernate, Spring Data) <br>
библиотека Liquibase для управления миграциями баз данных <br>
JDBC-драйвер для PostgreSQL <br>
библиотеки для тестирования в Spring Boot (JUnit, Mockito, Spring Test и другие) <br>
стартер Spring Boot для поддержки кеширования <br>
библиотека Caffeine для высокопроизводительного in-memory кеша <br>

## **Настройка конфигураций** (application.properties)
```
spring.application.name=StarProductAdvisor
server.port=8080
```
### **Подключение БД системы H2** для хранения статических правил рекомендаций
```
application.recommendations-db.url=jdbc:h2:file:./transaction
```
### **Подключение БД системы PostgreSQL** для хранения динамических правил рекомендаций
```
spring.datasource.url=jdbc:postgresql://localhost:5432/${MY_DB}
spring.datasource.username=${MY_NAME}
spring.datasource.password=${MY_PASS}
spring.datasource.driver-class-name=org.postgresql.Driver
```
### **Подключение liquibase**
```
spring.liquibase.change-log=classpath:/liquibase/changelog-master.yaml
spring.liquibase.enabled=true
```
### **Настройка Hibernate**
```
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.open-in-view=false
spring.jpa.show-sql=true
```
## **Настройка конфигураций** (application-test.properties)
#### **Подключение БД системы PostgreSQL для тестирования и замеров производительности репозитория и кеша на реальных данных**
```
spring.datasource.url=jdbc:postgresql://localhost:5432/Test
spring.datasource.username=test
spring.datasource.password=test
spring.datasource.driver-class-name=org.postgresql.Driver
```
---
## **Запуск приложения**
#### **Сборка**
```
mvn clean package
```
#### **Запуск**
```
java -jar target/StarProductAdvisor.jar
```
---
## **Автор**
Наташенкова Екатерина (ekaterina-natashenkova)
