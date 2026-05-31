# Детский сад

Учёт детей и групп в детском саду.  
Текущий этап: **2 — JDBC (PostgreSQL)**.

## Запуск

### 1. Установка PostgreSQL

```bash
sudo apt install postgresql -y
```

### 2. Создание базы данных

```bash
sudo -u postgres psql
```

```sql
CREATE USER kindergarten_user WITH PASSWORD '1234';
CREATE DATABASE kindergarten OWNER kindergarten_user;
\q
```

### 3. Применение схемы

Из корня проекта:

```bash
psql -U kindergarten_user -d kindergarten -h localhost -f schema.sql
```

### 4. Открытие проекта в IntelliJ IDEA

`File → Open` → выбрать файл `KindergartenApp.iml` в корне проекта (не папку).  
IntelliJ откроет модуль с уже настроенным JDBC-драйвером из папки `lib/`.

### 5. Запуск приложения

Запустить `src/Main.java`. База данных изначально пуста — добавьте группы и детей через меню.

---

## Настройка подключения

Параметры подключения к БД находятся в `src/db/DbConfig.java`:

```java
public static final String URL      = "jdbc:postgresql://localhost:5432/kindergarten";
public static final String USER     = "kindergarten_user";
public static final String PASSWORD = "1234";
```

---

## Переключение на in-memory хранилище (этап 1)

В файле `src/factory/RepositoryFactory.java` заменить:

```java
return new JdbcKindergartenRepository(DbConnectionFactory.getConnection());
```

на:

```java
return new InMemoryKindergartenRepository();
```
