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
        .page { display: flex; max-width: 1100px; margin: 20px auto; gap: 20px; padding: 0 20px; }
        .main { flex: 1; background: #fff; border-radius: 8px; padding: 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .sidebar { width: 240px; flex-shrink: 0; }
        .sidebar-card { background: #fff; border-radius: 8px; padding: 20px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); margin-bottom: 15px; text-align: center; }
        .sidebar-card h3 { font-size: 14px; color: #888; margin-bottom: 10px; font-weight: normal; }
        .count { font-size: 52px; font-weight: bold; color: #007bff; line-height: 1; margin-bottom: 5px; }
        .count-label { font-size: 13px; color: #aaa; }
        .motivation { font-size: 14px; color: #555; line-height: 1.6; font-style: italic; margin-top: 10px; padding-top: 10px; border-top: 1px solid #eee; }
        .progress-bar { background: #eee; border-radius: 10px; height: 8px; margin: 10px 0; overflow: hidden; }
        .progress-fill { height: 100%; border-radius: 10px; background: #28a745; transition: width 0.5s; }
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
    <div>Quiz Platform | Користувач: <strong>${user_name}</strong></div>
    <a href="logout">Вийти</a>
</div>

<div class="page">
    <div class="main">
        <h2>Доступні квізи</h2>
        <div class="filters">
            <a href="quizzes">Всі</a>
            <a href="quizzes?category=math">Математика</a>
            <a href="quizzes?category=science">Наука</a>
            <a href="quizzes?category=history">Історія</a>
            <a href="quizzes?category=geography">Географія</a>
            <a href="quizzes?category=it">Програмування</a>
            <a href="quizzes?category=language">Мова</a>
        </div>
        <div>
            <#list quizzes as quiz>
            <div class="quiz-item">
                <div>
                    <strong>${quiz.title}</strong>
                    <span class="category-badge">${quiz.category}</span>
                </div>
                <a href="quiz?id=${quiz.id}&restart=true" class="btn">Почати</a>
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

    <div class="sidebar">
        <div class="sidebar-card">
            <h3>Сьогодні пройдено</h3>
            <div class="count">${completed_today}</div>
            <div class="count-label">квізів</div>
            <div class="progress-bar">
                <div class="progress-fill" style="width: <#if (completed_today * 20) gt 100>100<#else>${completed_today * 20}</#if>%"></div>
            </div>
            <div class="motivation">${motivation}</div>
        </div>

        <div class="sidebar-card">
            <h3>Ціль на сьогодні</h3>
            <div style="font-size: 13px; color: #555; line-height: 1.8;">
                <#if completed_today == 0>
                    Пройди хоча б 1 квіз!
                <#elseif completed_today < 3>
                    До 3 квізів залишилось ${3 - completed_today}!
                <#elseif completed_today < 5>
                    До 5 квізів залишилось ${5 - completed_today}!
                <#else>
                    Денна ціль виконана!
                </#if>
            </div>
        </div>
    </div>
</div>
</body>
</html>
