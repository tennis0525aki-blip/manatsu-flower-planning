<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1.0,maximum-scale=1.0" charset="UTF-8">
<title>村上まなつさん宛フラスタ企画</title>
<link rel="stylesheet" href="css/home.css">
</head>
<body>

<div class="music-bg"><span>♪</span><span>♫</span><span>♪</span><span>♬</span></div>

<div class="complete-wrapper">
  <div class="card">
    <form action="flower" method="get">
      <h1>🌸 村上まなつさん宛フラスタ企画 🌸</h1>
      <select name="event_id" required>
        <option value="">---イベント名を選択してください---</option>
        <c:forEach var="e" items="${events}">
          <option value="${e.eventId}">${e.title}</option>
        </c:forEach>
      </select><br><br>
      <button class="form-btn">回答フォームへ</button>
    </form>
  <button class="admin-btn" onclick="location.href='adminLogin.jsp'">管理画面</button>
  </div>
</div>

</body>
</html>
