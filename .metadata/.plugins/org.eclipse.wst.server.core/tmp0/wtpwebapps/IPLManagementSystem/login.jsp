<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>IPL Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <h2 style="text-align:center;">IPL Tournament Login</h2>
    <form action="LoginServlet" method="post" onsubmit="return validate()">
        <input name="username" placeholder="Username"><br><br>
        <input name="password" type="password" placeholder="Password"><br><br>
        <button type="submit">Login</button>
    </form>
    <script src="js/validation.js"></script>
</body>
</html>