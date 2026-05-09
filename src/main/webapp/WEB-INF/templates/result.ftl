<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Результат</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; margin: 0; }
        .header { background: #333; color: #fff; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .header a { color: #fff; text-decoration: none; background: #d9534f; padding: 8px 15px; border-radius: 4px; }
        .header a:hover { background: #c9302c; }
        .container { max-width: 600px; margin: 60px auto; padding: 40px; background: #fff; border-radius: 8px; text-align: center; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }
        .score { font-size: 54px; font-weight: bold; margin: 20px 0; color: #007bff; }
        .emoji { font-size: 80px; margin-bottom: 10px; }
        .btn { padding: 12px 25px; background: #28a745; color: #fff; text-decoration: none; border-radius: 4px; display: inline-block; margin-top: 30px; font-size: 16px; font-weight: bold; }
        .btn:hover { background: #218838; }
        .percent { font-size: 24px; color: #6c757d; }
    </style>
</head>
<body>
    <div class="header">
        <div>Користувач: <strong>${user_name}</strong></div>
        <a href="logout">Вийти</a>
    </div>
    <div class="container">
        <h2>Ваш результат</h2>
        <div class="emoji">${emoji}</div>
        <div class="score">${score} / ${total}</div>
        <div class="percent">Точність: ${percent}%</div>
        <a href="quizzes" class="btn">Повернутися до списку квізів</a>
    </div>
</body>
</html>