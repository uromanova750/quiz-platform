<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Зачекайте</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; margin: 0; }
        .header { background: #333; color: #fff; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .header a { color: #fff; text-decoration: none; background: #d9534f; padding: 8px 15px; border-radius: 4px; }
        .container { max-width: 500px; margin: 80px auto; background: #fff; border-radius: 12px; padding: 50px 40px; text-align: center; box-shadow: 0 4px 10px rgba(0,0,0,0.1); }
        .timer { font-size: 72px; font-weight: bold; color: #e74c3c; margin: 20px 0; font-family: monospace; }
        .timer.done { color: #27ae60; }
        h2 { color: #333; margin-bottom: 10px; }
        p { color: #888; font-size: 15px; margin-bottom: 5px; }
        .btn { display: inline-block; padding: 12px 30px; background: #28a745; color: #fff; text-decoration: none; border-radius: 6px; font-size: 16px; margin-top: 20px; display: none; }
        .btn-back { display: inline-block; padding: 10px 25px; background: #007bff; color: #fff; text-decoration: none; border-radius: 6px; font-size: 15px; margin-top: 15px; }
        .progress-ring { margin: 10px auto; }
    </style>
</head>
<body>
<div class="header">
    <div>Користувач: <strong>${user_name}</strong></div>
    <a href="logout">Вийти</a>
</div>
<div class="container">
    <h2>Тест тимчасово недоступний</h2>
    <p>Ви нещодавно пройшли цей тест.</p>
    <p>До наступної спроби залишилось:</p>
    <div class="timer" id="timer">00:30</div>
    <p id="msg"></p>
    <a class="btn" id="btn-retry" href="quiz?id=${quiz_id}&restart=true">Спробувати знову</a>
    <br>
    <a class="btn-back" href="quizzes">До списку квізів</a>
</div>

<script>
    var seconds = ${seconds_left};

    function updateTimer() {
        var el = document.getElementById('timer');
        var msg = document.getElementById('msg');
        var btn = document.getElementById('btn-retry');

        if (seconds <= 0) {
            el.textContent = '00:00';
            el.classList.add('done');
            msg.textContent = 'Можна проходити знову!';
            btn.style.display = 'inline-block';
            return;
        }

        var m = Math.floor(seconds / 60);
        var s = seconds % 60;
        el.textContent = (m < 10 ? '0' + m : m) + ':' + (s < 10 ? '0' + s : s);
        seconds--;
        setTimeout(updateTimer, 1000);
    }

    window.onload = updateTimer;
</script>
</body>
</html>
