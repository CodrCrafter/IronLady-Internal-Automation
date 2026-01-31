<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html>
<head>
<title>Add Program | Iron Lady</title>
<style>
    body {
        font-family: 'Segoe UI', Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 20px;
    }
    .container {
        max-width: 500px;
        margin: 40px auto;
        background: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 2px 10px rgba(0,0,0,0.1);
    }
    h2 {
        color: #333;
        text-align: center;
        margin-bottom: 25px;
        padding-bottom: 15px;
        border-bottom: 2px solid #e91e63;
    }
    label {
        display: block;
        margin: 15px 0 5px;
        color: #555;
        font-weight: 600;
    }
    input, select, textarea {
        width: 100%;
        padding: 10px;
        margin-bottom: 5px;
        border: 1px solid #ddd;
        border-radius: 4px;
        box-sizing: border-box;
        font-size: 14px;
    }
    input:focus, select:focus, textarea:focus {
        outline: none;
        border-color: #e91e63;
        box-shadow: 0 0 0 2px rgba(233,30,99,0.1);
    }
    button {
        width: 100%;
        padding: 12px;
        background-color: #e91e63;
        color: white;
        border: none;
        border-radius: 4px;
        font-size: 16px;
        font-weight: 600;
        cursor: pointer;
        margin-top: 20px;
        transition: background-color 0.3s;
    }
    button:hover {
        background-color: #c2185b;
    }
    .back-link {
        display: block;
        text-align: center;
        margin-top: 25px;
        color: #666;
        text-decoration: none;
        font-size: 14px;
    }
    .back-link:hover {
        color: #e91e63;
    }
</style>
</head>
<body>

<div class="container">
    <h2>Add New Program</h2>
    
    <form action="addProgram" method="post">
        <label>Program Name</label>
        <input type="text" name="program_name" required placeholder="Enter program name">
        
        <label>Mode</label>
        <select name="mode" required>
            <option value="">Select Mode</option>
            <option value="Online">Online</option>
            <option value="Offline">Offline</option>
            <option value="Hybrid">Hybrid</option>
        </select>
        
        <label>Duration</label>
        <input type="text" name="duration" placeholder="e.g. 3 Months" required>
        
        <label>Description</label>
        <textarea name="description" rows="4" required placeholder="Enter program description"></textarea>
        
        <button type="submit">Add Program</button>
    </form>
    
    <a href="programs" class="back-link">⬅ Back to Programs</a>
</div>

</body>
</html>