<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Список квізів</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; margin: 0; }
        .header { background: #333; color: #fff; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .header a { color: #fff; text-decoration: none; background: #d9534f; padding: 8px 15px; border-radius: 4px; }
        .header a:hover { background: #c9302c; }
        .container { max-width: 800px; margin: 20px auto; padding: 20px; background: #fff; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .filters { margin-bottom: 20px; padding-bottom: 10px; border-bottom: 1px solid #ddd; display: flex; flex-wrap: wrap; gap: 8px; }
        .filters a { text-decoration: none; color: #fff; background: #007bff; padding: 6px 14px; border-radius: 20px; font-size: 14px; }
        .filters a:hover { background: #0056b3; }
        .quiz-item { padding: 15px; border-bottom: 1px solid #eee; display: flex; justify-content: space-between; align-items: center; }
        .quiz-item:last-child { border-bottom: none; }
        .btn { padding: 8px 20px; background: #28a745; color: #fff; text-decoration: none; border-radius: 4px; font-weight: bold; }
        .btn:hover { background: #218838; }
        .category-badge { display: inline-block; padding: 3px 8px; background: #e9ecef; color: #495057; border-radius: 12px; font-size: 12px; margin-left: 10px; }
        .empty { text-align: center; color: #888; padding: 40px; }
    </style>
</head>
<body>
<div class="header">
    <div>🎯 Quiz Platform | Користувач: <strong>${user_name}</strong></div>
    <a href="logout">Вийти</a>
</div>
<div class="container">
    <h2>Доступні квізи</h2>
    <div class="filters">
        <a href="quizzes">Всі</a>
        <a href="quizzes?category=math">🔢 Математика</a>
        <a href="quizzes?category=science">🔬 Наука</a>
        <a href="quizzes?category=history">📜 Історія</a>
        <a href="quizzes?category=geography">🌍 Географія</a>
        <a href="quizzes?category=it">💻 Програмування</a>
        <a href="quizzes?category=language">🗣️ Мова</a>
    </div>
    <div>
        <#list quizzes as quiz>
        <div class="quiz-item">
            <div>
                <strong>${quiz.title}</strong>
                <span class="category-badge">${quiz.category}</span>
            </div>
            <a href="quiz?id=${quiz.id}&restart=true" class="btn">Почати →</a>
        </div>
        </#list>
        <#if quizzes?size == 0>
        <div class="empty">
            <p>Квізів не знайдено у цій категорії.</p>
            <a href="quizzes">Показати всі</a>
        </div>
        </#if>
    </div>
</div>
</body>
</html>

