<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta name="viewport" content="width=device-width, initial-scale=1.0,maximum-scale=1.0" charset="UTF-8">
<title>管理者ログイン</title>
<link rel="stylesheet" href="css/adminLogin.css">
</head>
<body>

<div class="music-bg"><span>♪</span><span>♫</span><span>♪</span><span>♬</span></div>

<div class="complete-wrapper">
  <div class="card">
    <h1>管理者ログイン</h1>

    <form action="adminLogin" method="post">
      <p style="color:red">${error}</p>
      <input type="text" name="username" placeholder="ユーザー名" required><br><br>
      <input type="password" name="password" placeholder="パスワード" required><br><br>

      <button class="login-btn" type="submit">ログイン</button>
    </form>
    <br>
    <button class="floating-home-btn" onclick="location.href='home'">ホームに戻る</button>
  </div>
</div>

</body>
</html>
