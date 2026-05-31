<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><c:choose><c:when test="${empty child}">Добавить ребёнка</c:when><c:otherwise>Редактировать ребёнка</c:otherwise></c:choose></title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        label { display: block; margin-top: 12px; font-weight: bold; }
        input[type=text], input[type=number], select { margin-top: 4px; padding: 6px 10px; width: 280px; border: 1px solid #ccc; border-radius: 3px; }
        .btn { padding: 7px 16px; border: none; border-radius: 3px; cursor: pointer; font-size: 14px; text-decoration: none; }
        .btn-primary { background: #007bff; color: white; }
        .btn-secondary { background: #6c757d; color: white; margin-left: 8px; }
        .actions { margin-top: 20px; }
    </style>
</head>
<body>

<h1><c:choose><c:when test="${empty child}">Добавить ребёнка</c:when><c:otherwise>Редактировать ребёнка</c:otherwise></c:choose></h1>

<form method="post" action="${pageContext.request.contextPath}/children">
    <c:choose>
        <c:when test="${empty child}">
            <input type="hidden" name="action" value="add"/>
        </c:when>
        <c:otherwise>
            <input type="hidden" name="action" value="edit"/>
            <input type="hidden" name="childId" value="${child.id}"/>
        </c:otherwise>
    </c:choose>
    <input type="hidden" name="groupNumber" value="${groupNumber}"/>

    <label>ФИО
        <input type="text" name="fullName" value="${child.fullName}" required/>
    </label>
    <label>Пол
        <select name="gender">
            <option value="М" <c:if test="${child.gender == 'М'}">selected</c:if>>М</option>
            <option value="Ж" <c:if test="${child.gender == 'Ж'}">selected</c:if>>Ж</option>
        </select>
    </label>
    <label>Возраст (1–8)
        <input type="number" name="age" min="1" max="8" value="${child.age}" required/>
    </label>

    <div class="actions">
        <button type="submit" class="btn btn-primary">Сохранить</button>
        <a href="${pageContext.request.contextPath}/groups" class="btn btn-secondary">Отмена</a>
    </div>
</form>

</body>
</html>
