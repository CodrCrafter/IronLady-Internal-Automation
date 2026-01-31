<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.time.LocalDateTime" %>
<html>
<head>
    <title>Iron Lady - Internal Automation</title>
    <style>
        body { 
            font-family: 'Segoe UI', Arial, sans-serif; 
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            margin: 0;
            padding: 30px;
        }

        .container { max-width: 1200px; margin: 0 auto; }

        header { text-align: center; color: white; margin-bottom: 40px; }

        h2 { font-size: 32px; margin-bottom: 10px; }

        .subtitle { opacity: 0.85; }

        .card {
            background: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
            margin-bottom: 30px;
        }

        .stats {
            background: #667eea;
            color: white;
        }

        .stats-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
            margin-top: 20px;
        }

        .stat-item { text-align: center; }

        .stat-value { font-size: 28px; font-weight: bold; }

        .btn {
            display: block;
            padding: 14px;
            margin-top: 15px;
            background: linear-gradient(to right, #667eea, #764ba2);
            color: white;
            border-radius: 8px;
            text-decoration: none;
            text-align: center;
            font-weight: 600;
        }

        .btn:hover { opacity: 0.9; }

        footer {
            text-align: center;
            margin-top: 40px;
            color: rgba(255,255,255,0.8);
        }
    </style>
</head>

<body>

<div class="container">

<header>
    <h2>Iron Lady – Internal Automation System</h2>
    <div class="subtitle">
        Welcome, Administrator | <%= LocalDateTime.now().toString().substring(0,10) %>
    </div>
</header>

<!-- System Overview -->
<div class="card stats">
    <h3>System Overview</h3>
    <div class="stats-grid">
        <div class="stat-item">
            <div class="stat-value">42</div>
            <div>Programs</div>
        </div>
        <div class="stat-item">
            <div class="stat-value">156</div>
            <div>Learners</div>
        </div>
        <div class="stat-item">
            <div class="stat-value">89%</div>
            <div>Completion</div>
        </div>
    </div>
</div>

<!-- Learner Management -->
<div class="card">
    <h3>👥 Learner Management</h3>
    <a href="enroll.jsp" class="btn">Enroll Learner</a>
    <a href="viewEnrollments" class="btn">View Enrollments (Admin)</a>
</div>

<!-- Program Management -->
<div class="card">
    <h3>📚 Program Management</h3>
    <a href="addProgram.jsp" class="btn">Add Program</a>
    <a href="programs" class="btn">View Programs</a>
</div>

<!-- AI Recommendation -->
<div class="card">
    <h3>🤖 AI Recommendation</h3>
    <a href="recommendation.jsp" class="btn">Get Program Recommendation</a>
</div>

<footer>
    Iron Lady Automation System | Task-2 Submission
</footer>

</div>

</body>
</html>