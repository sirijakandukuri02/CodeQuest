
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>CodeQuest - Categories</title>
    <style>
        body {
            font-family: Arial;
            background: linear-gradient(135deg, #10172a, #243b63);
            color: white;
            text-align: center;
            padding: 40px 20px;
        }

        h1 { color: #65d6ff; }

        .container {
            max-width: 750px;
            margin: 40px auto;
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
        }

        .card {
            background: #243b63;
            padding: 35px 15px;
            border-radius: 12px;
            text-decoration: none;
            color: white;
            font-size: 22px;
            font-weight: bold;
            border: 1px solid #45618c;
        }

        .card:hover {
            background: #36577f;
            transform: translateY(-4px);
        }

        p { color: #d5deed; }
    </style>
</head>
<body>

    <h1>Choose Your Challenge</h1>
    <p>Select a programming category to begin!</p>

    <div class="container">
        <a class="card" href="quiz?subject=java">☕<br>Java</a>
        <a class="card" href="quiz?subject=python">🐍<br>Python</a>
        <a class="card" href="quiz?subject=c">💻<br>C Programming</a>
        <a class="card" href="quiz?subject=dsa">🧠<br>DSA</a>
    </div>

</body>
</html>
