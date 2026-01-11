<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>管理画面</title>
<link rel="stylesheet" href="css/admin.css">
</head>
<body>

<div class="admin-card">
  <h1>フラスタ企画管理画面</h1>

    <form method="get" action="admin">
        <div class="field">
            <p>内容を表示する公演名を選択してください</p>
            <select name="performance_name" class="performance_name" onchange="this.form.submit()">
                <option value="">---選択してください---</option>

                <c:forEach var="t" items="${title_list}">
                    <option value="${t}"
                        <c:if test="${t eq selected_title}">selected</c:if>
                    >${t}</option>
                </c:forEach>

            </select>
        </div>
    </form>

  <c:forEach var="e" items="${flower_events}">
    <div class="event-row">

      <div class="info">
        <div class="title">${e.title}</div>
        <div class="meta">参加 ${e.cnt}人 ／ ¥${e.total}</div>
      </div>

      <div class="actions">
        <form action="closeEvent" method="post" style="display:inline;">
          <input type="hidden" name="event_id" value="${e.id}">
          <input type="hidden" name="closed" value="${!e.closed}">
          <input type="hidden" name="performance_name" value="${selected_title}">
          <button class="close-btn ${e.closed ? 'closed' : ''}">
            ${e.closed ? '締切解除' : '締切'}
          </button>
        </form>

        <a class="excel-btn" href="exportExcel?event_id=${e.id}">
          Excelダウンロード
        </a>
      </div>

    </div>
  </c:forEach>
  <button class="floating-home-btn" onclick="location.href='home'">ホームに戻る</button>
</div>
</body>
</html>
