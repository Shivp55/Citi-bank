<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Login</title></head>
<body>
  <h2>Login</h2>
  <c:if test="${not empty error}"><p style="color:red">${error}</p></c:if>
  <form method="post" action="${pageContext.request.contextPath}/auth">
    <input type="hidden" name="action" value="login"/>
    <label>Email <input type="email" name="email" required/></label><br/>
    <label>Password <input type="password" name="password" required/></label><br/>
    <button type="submit">Login</button>
  </form>
  <p><a href="../../index.jsp">Home</a></p>
</body>
</html>
