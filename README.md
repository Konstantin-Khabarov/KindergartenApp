# Детский сад

Java-приложение для учёта детей и групп. Servlet + JSP/JSTL + PostgreSQL + Tomcat 9.

## Запуск

**1. Создать базу данных:**

```sql
CREATE USER kindergarten_user WITH PASSWORD '1234';
CREATE DATABASE kindergarten OWNER kindergarten_user;
```

**2. Применить схему:**

```bash
psql -U kindergarten_user -d kindergarten -h localhost -f schema.sql
```

**3. Открыть проект в IntelliJ:**

`File → Open` → выбрать `KindergartenApp.iml`

**4. Задеплоить на Tomcat 9** — через IntelliJ (Run Configuration) или вручную скопировав содержимое `web/` и скомпилированные классы в `webapps/kindergarten/`.

**5. Открыть в браузере:** `http://localhost:8080/kindergarten/`

---

Параметры подключения к БД: `src/db/DbConfig.java`
