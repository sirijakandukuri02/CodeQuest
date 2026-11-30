
package com.codequest;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {

    private String getSubject(String subject) {
        if (subject == null) return "java";

        subject = subject.toLowerCase();

        if (subject.equals("python") ||
            subject.equals("c") ||
            subject.equals("dsa")) {
            return subject;
        }

        return "java";
    }

    private String[][] getQuestions(String subject) {

        switch (subject) {

            case "python":
                return new String[][] {
                    {"Which keyword defines a function?",
                     "function", "def", "fun", "define"},
                    {"Which data type stores True or False?",
                     "int", "str", "bool", "float"},
                    {"Which symbol starts a comment?",
                     "//", "#", "/*", "--"},
                    {"Which method adds an item to a list?",
                     "add()", "insert()", "append()", "push()"},
                    {"Which loop is used to iterate over a sequence?",
                     "for", "switch", "case", "do"}
                };

            case "c":
                return new String[][] {
                    {"Who developed C language?",
                     "James Gosling", "Dennis Ritchie",
                     "Guido van Rossum", "Bjarne Stroustrup"},
                    {"Which function prints output in C?",
                     "scanf()", "print()", "printf()", "display()"},
                    {"Which symbol ends a C statement?",
                     ":", ";", ".", ","},
                    {"Which header file is used for printf()?",
                     "stdlib.h", "string.h", "stdio.h", "math.h"},
                    {"Which data type stores a character?",
                     "int", "char", "float", "double"}
                };

            case "dsa":
                return new String[][] {
                    {"Which data structure follows FIFO?",
                     "Stack", "Queue", "Tree", "Graph"},
                    {"Which data structure follows LIFO?",
                     "Queue", "Array", "Stack", "Linked List"},
                    {"What is the time complexity of binary search?",
                     "O(n)", "O(log n)", "O(n²)", "O(1)"},
                    {"Which structure uses nodes and pointers?",
                     "Array", "Linked List", "String", "Integer"},
                    {"Which algorithm uses divide and conquer?",
                     "Linear Search", "Bubble Sort",
                     "Merge Sort", "Selection Sort"}
                };

            default:
                return new String[][] {
                    {"Which component executes Java bytecode?",
                     "Compiler", "JVM", "JDK", "JRE"},
                    {"Which is a primitive data type in Java?",
                     "String", "int", "ArrayList", "Scanner"},
                    {"Which operator compares two values?",
                     "=", "&&", "==", "!="},
                    {"Which collection allows dynamic resizing?",
                     "ArrayList", "int", "char", "boolean"},
                    {"Which keyword is used for inheritance?",
                     "implements", "import", "extends", "package"}
                };
        }
    }

    private String[] getAnswers(String subject) {

        switch (subject) {

            case "python":
                return new String[]{"1", "2", "1", "2", "0"};

            case "c":
                return new String[]{"1", "2", "1", "2", "1"};

            case "dsa":
                return new String[]{"1", "2", "1", "1", "2"};

            default:
                return new String[]{"1", "1", "2", "0", "2"};
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String subject = getSubject(request.getParameter("subject"));
        String[][] questions = getQuestions(subject);

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html><html><head>");
        out.println("<title>CodeQuest Quiz</title>");

        out.println("""
        <style>
            body {
                font-family: Arial;
                background: #10172a;
                color: white;
                padding: 30px;
            }
            .container {
                max-width: 750px;
                margin: auto;
            }
            h1 { color: #65d6ff; }
            .question {
                background: #243b63;
                padding: 20px;
                margin: 20px 0;
                border-radius: 10px;
            }
            button {
                background: #65d6ff;
                padding: 14px 30px;
                border: none;
                border-radius: 8px;
                font-weight: bold;
                cursor: pointer;
            }
            a { color: #65d6ff; }
        </style>
        </head><body><div class="container">
        """);

        out.println("<h1>CodeQuest - "
                + subject.toUpperCase() + " Quiz</h1>");
        out.println("<p>Answer all 5 questions!</p>");

        out.println("<form action='quiz' method='post'>");
        out.println("<input type='hidden' name='subject' value='"
                + subject + "'>");

        for (int i = 0; i < questions.length; i++) {

            out.println("<div class='question'>");
            out.println("<h3>" + (i + 1) + ". "
                    + questions[i][0] + "</h3>");

            for (int j = 1; j <= 4; j++) {
                out.println("<label>");
                out.println("<input type='radio' name='q" + i
                        + "' value='" + (j - 1) + "' required>");
                out.println(questions[i][j]);
                out.println("</label><br><br>");
            }

            out.println("</div>");
        }

        out.println("<button type='submit'>Submit Answers</button>");
        out.println("</form>");
        out.println("<p><a href='categories.jsp'>Back to Categories</a></p>");
        out.println("</div></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String subject = getSubject(request.getParameter("subject"));
        String[] answers = getAnswers(subject);

        int score = 0;

        for (int i = 0; i < answers.length; i++) {
            String selected = request.getParameter("q" + i);

            if (answers[i].equals(selected)) {
                score++;
            }
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("""
        <!DOCTYPE html>
        <html>
        <head>
            <title>CodeQuest Results</title>
            <style>
                body {
                    font-family: Arial;
                    background: #10172a;
                    color: white;
                    text-align: center;
                    padding: 80px 20px;
                }
                h1 { color: #65d6ff; }
                .result {
                    background: #243b63;
                    padding: 35px;
                    border-radius: 12px;
                    display: inline-block;
                }
                a {
                    display: inline-block;
                    margin: 10px;
                    background: #65d6ff;
                    color: #10172a;
                    padding: 12px 25px;
                    text-decoration: none;
                    border-radius: 8px;
                    font-weight: bold;
                }
            </style>
        </head>
        <body>
        <div class="result">
            <h1>Quiz Completed!</h1>
        """);

        out.println("<h2>" + subject.toUpperCase() + " Quiz</h2>");
        out.println("<h2>Your Score: " + score + " / 5</h2>");
        out.println("<h2>Percentage: " + (score * 20) + "%</h2>");

        if (score == 5) {
            out.println("<h3>Excellent! Perfect score!</h3>");
        } else if (score >= 3) {
            out.println("<h3>Good job! Keep learning!</h3>");
        } else {
            out.println("<h3>Keep practicing. You can do it!</h3>");
        }

        out.println("""
            <a href="categories.jsp">Choose Another Category</a>
            <a href="quiz?subject=
        """);

        out.println(subject + "\">Try Again</a>");
        out.println("</div></body></html>");
    }
}
