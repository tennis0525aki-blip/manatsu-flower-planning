// ==============================
// 各入力要素を取得
// ==============================

// お名前
const name = document.getElementById('name');
const nameError = document.getElementById('nameError');
const nameLengthError = document.getElementById('nameLengthError');

// お支払方法
const payment = document.getElementById('payment');
const paymentError = document.getElementById('paymentError');

// 受け渡し現場（現場手渡し時のみ必須）
const place = document.getElementById('place');
const placeError = document.getElementById('placeError');

// ご希望の口数
const amount = document.getElementById('amount');
const amountError = document.getElementById('amountError');

// 個人のDMに自身の回答内容を共有することを希望しますか？
const hopes = document.getElementById('hopes');

// メッセージボックス
const messageID = document.getElementById('message');
const messageError = document.getElementById('messageError');

// 送信ボタン
const submitBtn = document.querySelector('.submit');

// 「受け渡し現場は必須です」の＊表示
const placeRequired = document.getElementById('placeRequired');

// form
const form = document.getElementById('form');


// ==============================
// 共通関数
// ==============================

function showError(element, message) {
  element.textContent = message;
  scrollToFirstError();
}

function clearError(element) {
  element.textContent = '';
}

function scrollToFirstError() {
  const errors = document.querySelectorAll('.error');

  for (const error of errors) {
    if (error.textContent.trim() !== '') {
      error.scrollIntoView({
        behavior: 'smooth',
        block: 'nearest'
      });
      break;
    }
  }
}


// ==============================
// 初期状態設定
// ==============================

// ページ読み込み時は「受け渡し現場」を選択不可にする
place.disabled = true;

// 必須マーク（＊）も非表示
placeRequired.style.display = 'none';


// ==============================
// 支払方法が変更されたときの処理
// ==============================

payment.addEventListener('change', () => {

  // 「現場手渡し」が選ばれた場合
  if (payment.value === '現場手渡し') {
    place.disabled = false;           // 現場選択を有効化
    placeRequired.style.display = ''; // 必須マーク表示
  } else {
    place.disabled = true;            // 現場選択を無効化
    place.value = '';                 // 選択状態をリセット
    placeError.textContent = '';      // エラーメッセージ消去
    placeRequired.style.display = 'none'; // 必須マーク非表示
  }

});


// ==============================
// 入力中にエラー解除
// ==============================

// 名前の入力修正中にエラーに引っかからないようになったらエラー文が消えるように
name.addEventListener('input', () => {
  if (name.value.trim() !== '') {
    clearError(nameError);
  }
  if (name.value.length <= 10) {
    clearError(nameLengthError);
  }
});

// お支払方法を選択するとエラー文が消えるように
payment.addEventListener('change', () => {
  if (payment.value !== '') {
    clearError(paymentError);
  }
});

// お支払場所を選択するとエラー文が消えるように
place.addEventListener('change', () => {
  if (place.value !== '') {
    clearError(placeError);
  }
});

// お支払口数を選択するとエラー文が消えるように
amount.addEventListener('change', () => {
  if (amount.value !== '') {
    clearError(amountError);
  }
});

// メッセージの入力修正中にエラーに引っかからないようになったらエラー文が消えるように
messageID.addEventListener('input', () => {
  if (messageID.value.length <= 300) {
    clearError(messageError);
  }
});


// ==============================
// 送信ボタンが押されたときの処理
// ==============================

form.addEventListener('submit', (e) => {
  e.preventDefault();

  let hasError = false;

  // ==============================
  // 各種エラーチェック
  // ==============================

  // お名前
  if (name.value.trim() === '') {
    showError(nameError, 'お名前は必須項目です');
    hasError = true;
  } else {
    clearError(nameError);
  }

  if (name.value.length > 10) {
    showError(nameLengthError, 'お名前は10文字以内でお願いします');
    hasError = true;
  } else {
    clearError(nameLengthError);
  }

  // 支払方法
  if (payment.value === '') {
    showError(paymentError, 'お支払方法を選択してください');
    hasError = true;
  } else {
    clearError(paymentError);
  }

  // 現場受け渡し
  if (payment.value === '現場手渡し') {
    if (place.value === '') {
      showError(placeError, '受け渡し現場を選択してください');
      hasError = true;
    } else {
      clearError(placeError);
    }
  } else {
    clearError(placeError);
  }

  // 口数
  if (amount.value === '') {
    showError(amountError, '口数を選択してください');
    hasError = true;
  } else {
    clearError(amountError);
  }

  // メッセージ文字数
  if (message.value.length > 300) {
    showError(messageError, '300文字以内で入力してください');
    hasError = true;
  } else {
    clearError(messageError);
  }

  // ==============================
  // エラーがあったらここで終了
  // ==============================
  if (hasError) {
    return;
  }

  // ==============================
  // 確認ダイアログ（エラーなし時のみ）
  // ==============================
  const result = confirm('この内容で登録してもよろしいですか？');

  if (!result) {
    return;
  }

  // ==============================
  // ここで送信
  // ==============================
  form.submit();
});


// ==============================
// クリアボタン処理
// ==============================

const resetBtn = document.querySelector('.reset');

resetBtn.addEventListener('click', (e) => {
  e.preventDefault(); // ← type="reset"対策

  const result = window.confirm(
    'すべての入力内容を削除します。\n元に戻すことはできません。'
  );

  // キャンセル時は何もしない
  if (!result) {
    return;
  }

  // ==============================
  // OK時のみここから実行
  // ==============================

  // エラーメッセージを消す
  const errors = document.querySelectorAll('.error');
  errors.forEach(error => {
    error.textContent = '';
  });

  // input をクリア
  name.value = '';

  // textarea をクリア
  messageID.value = '';

  // select を初期値に戻す
  payment.value = '';
  place.value = '';
  amount.value = '';
  hopes.value = '希望しません';

  // 現場受け渡しを初期状態へ
  place.disabled = true;
  placeRequired.style.display = 'none';
});
