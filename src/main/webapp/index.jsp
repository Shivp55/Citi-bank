<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>CitiBank Demo</title>
  <meta name="viewport" content="width=device-width, initial-scale=1"/>
  <style>
    body { font-family: system-ui, -apple-system, Segoe UI, Roboto, Helvetica, Arial, sans-serif; margin: 2rem; }
    .card { max-width: 520px; margin: auto; border: 1px solid #ddd; padding: 1.5rem; border-radius: 12px; }
    a.button, button { display: inline-block; padding: .6rem 1rem; border-radius: 8px; border: 1px solid #999; background: #f7f7f7; text-decoration: none; }
    form { display: grid; gap: .75rem; }
    input { padding: .5rem; border: 1px solid #ccc; border-radius: 8px; }
  </style>
</head>
<body>
  <div class="card">
    <h1>CitiBank Demo</h1>
    <p><a class="button" href="WEB-INF/jsp/login.jsp">Log in</a></p>
    <p><a class="button" href="WEB-INF/jsp/register.jsp">Create account</a></p>
  </div>
</body>
</html>
