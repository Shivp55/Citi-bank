<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="com.citibank.dao.AmountDao" %>
<%@ page import="com.citibank.dao.TransactionDao" %>
<%@ page import="com.citibank.model.Transaction" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
  Integer userId = (Integer) session.getAttribute("userId");
  if (userId == null) { response.sendRedirect("WEB-INF/jsp/login.jsp"); return; }
  AmountDao amountDao = new AmountDao();
  TransactionDao txDao = new TransactionDao();
  java.math.BigDecimal bal;
  try {
      bal = amountDao.getBalance(userId);
  } catch (Exception e) {
      bal = new BigDecimal("0.00");
  }
  java.util.List<com.citibank.model.Transaction> txs;
  try {
      txs = txDao.listFor(userId, 10);
  } catch (Exception e) {
      txs = java.util.Collections.emptyList();
  }
%>
<!DOCTYPE html>
<html>
<head>
  <title>Dashboard</title>
  <style>
    body { font-family: system-ui, -apple-system, Segoe UI, Roboto, Helvetica, Arial, sans-serif; margin: 2rem; }
    .grid { display: grid; grid-template-columns: 1fr 1fr; gap: 1.5rem; }
    .card { border: 1px solid #ddd; padding: 1rem; border-radius: 12px; }
    table { border-collapse: collapse; width: 100%; }
    th, td { border-bottom: 1px solid #eee; padding: .5rem; text-align: left; }
  </style>
</head>
<body>
  <h1>Welcome</h1>
  <p><strong>Balance:</strong> <%= bal %></p>
  <c:if test="${not empty param.err}"><p style="color:red">${param.err}</p></c:if>
  <c:if test="${not empty param.ok}"><p style="color:green">Success.</p></c:if>
  <div class="grid">
    <div class="card">
      <h3>Deposit</h3>
      <form method="post" action="amount">
        <input type="hidden" name="action" value="deposit"/>
        <input type="number" name="amount" min="0" step="0.01" required/>
        <button type="submit">Deposit</button>
      </form>
    </div>
    <div class="card">
      <h3>Withdraw</h3>
      <form method="post" action="amount">
        <input type="hidden" name="action" value="withdraw"/>
        <input type="number" name="amount" min="0" step="0.01" required/>
        <button type="submit">Withdraw</button>
      </form>
    </div>
    <div class="card">
      <h3>Transfer</h3>
      <form method="post" action="transfer">
        <label>To email <input type="email" name="toEmail" required/></label><br/>
        <label>Amount <input type="number" name="amount" min="0" step="0.01" required/></label><br/>
        <button type="submit">Send</button>
      </form>
    </div>
    <div class="card">
      <h3>Recent transactions</h3>
      <table>
        <thead><tr><th>ID</th><th>Amount</th><th>Note</th><th>Time</th></tr></thead>
        <tbody>
        <% for (Transaction t : txs) { %>
          <tr>
            <td><%= t.getId() %></td>
            <td><%= t.getAmount() %></td>
            <td><%= t.getMessage() %></td>
            <td><%= t.getCreatedAt() %></td>
          </tr>
        <% } %>
        </tbody>
      </table>
    </div>
  </div>
  <form method="post" action="auth">
    <input type="hidden" name="action" value="logout"/>
    <button type="submit">Log out</button>
  </form>
</body>
</html>
