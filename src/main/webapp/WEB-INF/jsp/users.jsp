<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>لیست کاربران</title>
</head>
<body>
<h2>لیست کاربران</h2>
<a href="/users/v1/new">➕ کاربر جدید</a>
<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>نام</th>
        <th>نام خانوادگی</th>
        <th>تاریخ تولد</th>
        <th>عملیات</th>
    </tr>
    <c:forEach var="u" items="${users}">
        <tr>
            <td>${u.id}</td>
            <td>${u.name}</td>
            <td>${u.lastName}</td>
            <td>${u.birthDate}</td>
            <td>
                <a href="/users/v1/edit/${u.id}">✏️ ویرایش</a> |
                <a href="/users/v1/delete/${u.id}">🗑️ حذف</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>

