<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Детский сад</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        h1 { color: #333; }
        .message { padding: 10px; background: #d4edda; border: 1px solid #c3e6cb; border-radius: 4px; margin-bottom: 16px; }
        .btn { padding: 5px 12px; border: none; border-radius: 3px; cursor: pointer; text-decoration: none; font-size: 13px; }
        .btn-primary { background: #007bff; color: white; }
        .btn-warning { background: #ffc107; color: #212529; }
        .btn-danger  { background: #dc3545; color: white; }
        table { border-collapse: collapse; width: 100%; margin-bottom: 24px; }
        th, td { border: 1px solid #dee2e6; padding: 8px 12px; text-align: left; }
        .group-title td { background: #e8f4fd; font-weight: bold; font-size: 15px; }
        th { background: #f8f9fa; }
    </style>
</head>
<body>

<h1>Детский сад</h1>

<c:if test="${not empty sessionScope.message}">
    <div class="message">${sessionScope.message}</div>
    <c:remove var="message" scope="session"/>
</c:if>

<a href="${pageContext.request.contextPath}/groups?action=new" class="btn btn-primary">+ Добавить группу</a>
<br><br>

<c:if test="${empty groups}">
    <p>Групп нет. Добавьте первую группу.</p>
</c:if>

<c:forEach var="group" items="${groups}">
    <table>
        <tr class="group-title">
            <td colspan="4">Группа «${group.name}» — №${group.number}</td>
            <td>
                <a href="${pageContext.request.contextPath}/groups?action=edit&number=${group.number}"
                   class="btn btn-warning">Редактировать</a>
                <form method="post" action="${pageContext.request.contextPath}/groups" style="display:inline">
                    <input type="hidden" name="action" value="delete"/>
                    <input type="hidden" name="number" value="${group.number}"/>
                    <button type="submit" class="btn btn-danger"
                            onclick="return confirm('Удалить группу «${group.name}» и всех детей?')">Удалить</button>
                </form>
            </td>
        </tr>
        <tr>
            <th>ID</th><th>ФИО</th><th>Пол</th><th>Возраст</th><th>Действия</th>
        </tr>
        <c:forEach var="child" items="${group.children}">
            <tr>
                <td>${child.id}</td>
                <td>${child.fullName}</td>
                <td>${child.gender}</td>
                <td>${child.age}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/children?action=edit&groupNumber=${group.number}&childId=${child.id}"
                       class="btn btn-warning">Редактировать</a>
                    <form method="post" action="${pageContext.request.contextPath}/children" style="display:inline">
                        <input type="hidden" name="action" value="delete"/>
                        <input type="hidden" name="groupNumber" value="${group.number}"/>
                        <input type="hidden" name="childId" value="${child.id}"/>
                        <button type="submit" class="btn btn-danger"
                                onclick="return confirm('Удалить ребёнка ${child.fullName}?')">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty group.children}">
            <tr><td colspan="5" style="color:#888">Детей нет</td></tr>
        </c:if>
        <tr>
            <td colspan="5">
                <a href="${pageContext.request.contextPath}/children?action=new&groupNumber=${group.number}"
                   class="btn btn-primary">+ Добавить ребёнка</a>
            </td>
        </tr>
    </table>
</c:forEach>

</body>
</html>
