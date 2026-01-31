<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Admin Panel - Iron Lady</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f8;
            text-align: center;
            padding-top: 100px;
        }
        .card {
            background: #fff;
            width: 400px;
            margin: auto;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        a {
            display: inline-block;
            margin-top: 20px;
            padding: 12px 20px;
            background-color: #6a1b9a;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        a:hover {
            background-color: #4a148c;
        }
    </style>
</head>
<body>

<div class="card">
    <h2>👩‍💼 Admin Dashboard</h2>
    <p>Manage learner enrollments and approvals</p>

    <a href="viewEnrollments">View Enrollments</a>

    <br><br>
    <a href="index.jsp">Back to Home</a>
</div>

</body>
</html>