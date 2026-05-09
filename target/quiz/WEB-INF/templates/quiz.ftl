<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${quiz.title}</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f4f4f4; margin: 0; }
        .header { background: #333; color: #fff; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; }
        .header a { color: #fff; text-decoration: none; background: #d9534f; padding: 8px 15px; border-radius: 4px; }
        .header a:hover { background: #c9302c; }
        .container { max-width: 600px; margin: 40px auto; padding: 30px; background: #fff; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .progress-bar { background: #e9ecef; border-radius: 8px; margin-bottom: 25px; height: 12px; overflow: hidden; }
        .progress-fill { background: #007bff; height: 100%; transition: width 0.4s ease; }
        .answers { display: flex; flex-direction: column; gap: 12px; margin-top: 25px; }
        label { padding: 12px 15px; background: #f8f9fa; border: 1px solid #ced4da; border-radius: 4px; cursor: pointer; font-size: 16px; }
        label:hover { background: #e2e6ea; }
        input[type="radio"] { margin-right: 10px; }
        button[type="submit"] { margin-top: 25px; padding: 12px 25px; background: #007bff; color: #fff; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; width: 100%; font-weight: bold; }
        button[type="submit"]:hover { background: #0056b3; }
        .meta { color: #6c757d; font-size: 14px; margin-bottom: 10px; }
    </style>
</head>
<body>
    <div class="header">
        <div>Користувач: <strong>${user_name}</strong></div>
        <a href="logout">Вийти</a>
    </div>
    <div class="container">
        <h2>${quiz.title}</h2>
        <div class="meta">Питання ${currentIndex + 1} з ${totalQuestions}</div>
        <div class="progress-bar">
            <div class="progress-fill" style="width: ${progress}%"></div>
        </div>

        <h3>${question.text}</h3>
        <form action="quiz" method="post">
            <input type="hidden" name="quizId" value="${quiz.id}">
            <div class="answers">
                <#list question.answers as answer>
                    <label>
                        <input type="radio" name="answerId" value="${answer.id}" required>
                        ${answer.text}
                    </label>
                </#list>
            </div>
            <button type="submit">Наступне питання</button>
        </form>
    </div>
</body>
</html>