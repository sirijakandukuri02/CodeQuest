
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>CodeQuest - Home</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #10172a, #243b63);
            color: white;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            text-align: center;
        }

        .container {
            max-width: 650px;
            padding: 45px 25px;
        }

        h1 {
            font-size: 48px;
            color: #65d6ff;
            margin-bottom: 20px;
        }

        p {
            font-size: 18px;
            color: #d5deed;
            line-height: 1.6;
            margin-bottom: 30px;
        }

        .start-btn {
            display: inline-block;
            padding: 15px 35px;
            background: #65d6ff;
            color: #10172a;
            text-decoration: none;
            font-weight: bold;
            border-radius: 8px;
            font-size: 18px;
        }

        .start-btn:hover {
            background: white;
        }
    </style>
</head>

<body>
    <div class="container">
        <h1>CodeQuest</h1>

        <p>
            Welcome to CodeQuest!<br>
            Challenge yourself with programming questions.
            Test your knowledge and discover your coding skills.
        </p>

        <a href="categories.jsp" class="start-btn">Start Quiz</a>
    </div>
</body>
</html>
