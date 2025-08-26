<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head><title>Register</title></head>
<body>
  <h2>Create account</h2>
  <form method="post" action="${pageContext.request.contextPath}/auth">
    <input type="hidden" name="action" value="register"/>
    <label>Name <input type="text" name="name" required/></label><br/>
    <label>Email <input type="email" name="email" required/></label><br/>
    <label>Password <input type="password" name="password" required/></label><br/>
    <button type="submit">Create</button>
  </form>
  <p><a href="../../index.jsp">Home</a></p>
</body>
</html>
