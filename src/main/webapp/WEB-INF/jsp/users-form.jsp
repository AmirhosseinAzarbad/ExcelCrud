<html>
<head>
    <title>فرم کاربر</title>
</head>
<body>
<h2>فرم کاربر</h2>
<form action="${action}" method="post">
    <input type="hidden" name="id" value="${user.id}" />

    نام: <input type="text" name="name" value="${user.name}" required /><br/><br/>
    نام خانوادگی: <input type="text" name="lastName" value="${user.lastName}" required /><br/><br/>
    تاریخ تولد (مثلاً 1401/01/01): <input type="text" name="birthDate" value="${user.birthDate}" required /><br/><br/>

    <input type="submit" value="ذخیره"/>
</form>
</body>
</html>

