<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ja">

<head>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta charset="UTF-8">
  <link rel="stylesheet" href="css/manatsu_flower.css">
  <!--
  ○○はお花を贈るイベントの日付と曜日を入力 (例：5/25(日)_村上まなつさん宛フラスタ企画)（修正点）
  -->
  <title>2026/03/08(日)_村上まなつさん宛フラスタ企画</title>
</head>

<body>
  <form id="form" method="post" action="flower">
    <div class="buttons">
      <button type="button" class="floating-home-btn" onclick="location.href='home'">ホームに戻る</button>
    </div>
    <div class="container">
      <h1>村上まなつさん宛フラスタ企画</h1>
      <div class="explanation">
        <!--フラスタ企画のたびに変更する（修正点）-->
        <p class="detail">
            2026/03/08(日)に開催される
            <span class="br-sp"></span>
            『P’s TRIVAL 01』にて、<br>
            村上まなつさん宛にフラワースタンドを
            <span class="br-sp"></span>
            お贈りする企画です
        </p>
      </div>
      <div class="confirmation">
        <b class="supplement">
          <span class="required">*</span>は必須項目です
        </b>
      </div>

      <!--
      hiddenによってフォームでは見えなくなっている
      フラスタ企画のたびに「value」を変更する（修正点）
      -->
      <input type="hidden" id="event_id" name="event_id" value="20260308">

      <div class="field">
        <p id="nameError" class="error"></p>
        <p id="nameLengthError" class="error"></p>
        <c:if test="${not empty nameError}">
          <p class="error">${nameError}</p>
        </c:if>
        <h2>フラワースタンドに掲載するお名前<span class="required">*</span></h2>
        <input type="text" id="name" class="name" name="name" value="${nameVal}" placeholder="10文字以内で入力してください">
      </div>
      <!--
    ほかにお支払方法が増えた場合はこちらに追加する
    -->
      <div class="field">
        <p class="error" id="paymentError"></p>
        <h2>お支払方法<span class="required">*</span></h2>
        <select name="payment" id="payment" class="payment">
          <option value="">---選択してください---</option>
          <option value="現場手渡し">現場手渡し</option>
          <option value="PayPay">PayPay</option>
          <option value="楽天Pay">楽天Pay</option>
        </select>
      </div>
      <!--
    受け渡し可能の現場をこちらに記入する (例：8/24(日) 村上まなつ生誕祭)
    お支払方法で現場受け渡しを選択していない場合は選択できない（修正点）
    -->
      <div class="field">
        <p class="error" id="placeError"></p>
        <h2>ご希望のお支払現場（現場手渡しの方のみ）<span class="required" id="placeRequired" style="display:none;">*</span></h2>
        <select name="place" id="place" class="place" disabled>
          <option value="">---選択してください---</option>
          <option>○○/○○(×) [イベント名]</option>
          <option>○○/○○(×) [イベント名]</option>
          <option>○○/○○(×) [イベント名]</option>
          <option>○○/○○(×) [イベント名]</option>
        </select>
      </div>
      <!--
    最大口数に変更があれば修正する
    -->

      <div class="field">
        <p class="error" id="amountError"></p>
        <h2>ご希望の口数（１口：1,000円）<span class="required">*</span></h2>
        <select name="amount" id="amount" class="amount">
          <option value="">---選択してください---</option>
          <option value="１">１口</option>
          <option value="２">２口</option>
          <option value="３">３口</option>
          <option value="４">４口</option>
          <option value="５">５口</option>
          <option value="６">６口</option>
          <option value="７">７口</option>
          <option value="８">８口</option>
          <option value="９">９口</option>
          <option value="１０">１０口</option>
        </select>
      </div>
      <!--
    回答内容を忘れてしまう事ってよくあるので、自身の回答を見直せるように...！！
    -->
      <div class="field">
        <h2>個人のDMに自身の回答内容を共有することを希望しますか？</h2>
        <select name="hopes" class="hopes" id="hopes">
          <option value="希望しません">希望しません</option>
          <option value="希望します">希望します</option>
        </select>
      </div>
      <div class="field">
        <p class="error" id="messageError"></p>
        <h2>その他確認事項あればこちらにご記入ください</h2>
        <textarea name="message" id="message" placeholder="お気軽にご質問ください">${messageVal}</textarea>
      </div>
    </div>
    <div class="buttons">
      <button type="reset" class="reset">入力をクリア</button>
      <button type="submit" class="submit">登録</button>
    </div>
    <script src="js/manatsu_flower.js"></script>
  </form>
</body>

</html>