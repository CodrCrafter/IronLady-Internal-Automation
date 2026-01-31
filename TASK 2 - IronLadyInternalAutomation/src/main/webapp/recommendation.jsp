<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Program Recommendation</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 40px auto;
            padding: 20px;
            background-color: #f8f9fa;
        }
        h2 {
            color: #2c3e50;
            text-align: center;
            margin-bottom: 30px;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
            color: #34495e;
        }
        input[type="text"] {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 16px;
            box-sizing: border-box;
        }
        button {
            background-color: #3498db;
            color: white;
            padding: 12px 24px;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
            width: 100%;
            transition: background-color 0.3s;
        }
        button:hover {
            background-color: #2980b9;
        }
        #result {
            margin-top: 20px;
            padding: 15px;
            background-color: #e8f4fc;
            border-left: 4px solid #3498db;
            border-radius: 4px;
            font-size: 16px;
            color: #2c3e50;
        }
        .back-link {
            display: block;
            text-align: center;
            margin-top: 30px;
            color: #7f8c8d;
            text-decoration: none;
        }
        .back-link:hover {
            color: #3498db;
        }
    </style>
    <script>
        function getRecommendation() {
            var goal = document.getElementById("goal").value;
            
            if (!goal.trim()) {
                alert("Please enter your career goal");
                return;
            }

            fetch("recommend", {
                method: "POST",
                headers: { "Content-Type": "application/x-www-form-urlencoded" },
                body: "goal=" + encodeURIComponent(goal)
            })
            .then(res => res.json())
            .then(data => {
                document.getElementById("result").innerText =
                    "Recommended Program: " + data.program;
            })
            .catch(error => {
                document.getElementById("result").innerText =
                    "Error getting recommendation. Please try again.";
            });
        }
    </script>
</head>
<body>

<h2>Get Program Recommendation</h2>

<div class="form-group">
    <label for="goal">Career Goal:</label>
    <input type="text" id="goal" placeholder="Enter your career goal">
</div>

<button onclick="getRecommendation()">Get Recommendation</button>

<p id="result"></p>

<a href="index.jsp" class="back-link">Back to Home</a>

</body>
</html>