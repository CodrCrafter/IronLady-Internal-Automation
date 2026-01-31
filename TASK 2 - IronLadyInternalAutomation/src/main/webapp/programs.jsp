<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ironlady.Program" %>

<html>
<head>
<title>Programs | Iron Lady</title>
<style>
    body {
        font-family: 'Segoe UI', Arial, sans-serif;
        background-color: #f9f9f9;
        margin: 0;
        padding: 20px;
    }
    h2 {
        color: #333;
        margin-bottom: 25px;
        padding-bottom: 10px;
        border-bottom: 2px solid #e91e63;
    }
    .add-btn {
        display: inline-block;
        background-color: #e91e63;
        color: white;
        padding: 10px 20px;
        text-decoration: none;
        border-radius: 4px;
        margin-bottom: 20px;
        font-weight: 600;
        transition: background-color 0.3s;
    }
    .add-btn:hover {
        background-color: #c2185b;
    }
    table {
        width: 100%;
        border-collapse: collapse;
        background: white;
        box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        border-radius: 8px;
        overflow: hidden;
    }
    thead {
        background-color: #2c3e50;
    }
    th {
        color: white;
        padding: 15px;
        text-align: left;
        font-weight: 600;
        border: none;
    }
    td {
        padding: 15px;
        border-bottom: 1px solid #eee;
        color: #555;
    }
    tr:hover {
        background-color: #f8f9fa;
    }
    .action-links a {
        display: inline-block;
        padding: 6px 12px;
        margin-right: 8px;
        border-radius: 4px;
        text-decoration: none;
        font-size: 14px;
        transition: all 0.2s;
    }
    .edit-btn {
        background-color: #3498db;
        color: white;
        border: 1px solid #2980b9;
    }
    .delete-btn {
        background-color: #e74c3c;
        color: white;
        border: 1px solid #c0392b;
    }
    .edit-btn:hover {
        background-color: #2980b9;
    }
    .delete-btn:hover {
        background-color: #c0392b;
    }
    .back-link {
        display: inline-block;
        margin-top: 25px;
        color: #666;
        text-decoration: none;
        padding: 8px 16px;
        border: 1px solid #ddd;
        border-radius: 4px;
        transition: all 0.3s;
    }
    .back-link:hover {
        color: #e91e63;
        border-color: #e91e63;
    }
</style>
</head>

<body>

<h2>Programs Dashboard</h2>

<a href="addProgram.jsp" class="add-btn">➕ Add Program</a>

<table>
<thead>
<tr>
<th>ID</th>
<th>Name</th>
<th>Mode</th>
<th>Duration</th>
<th>Description</th>
<th>Action</th>
</tr>
</thead>

<tbody>
<%
List programs = (List) request.getAttribute("programs");

if (programs != null) {
    for (Object obj : programs) {
        Program p = (Program) obj;
%>
<tr>
<td><%= p.getId() %></td>
<td><%= p.getProgramName() %></td>
<td><%= p.getMode() %></td>
<td><%= p.getDuration() %></td>
<td><%= p.getDescription() %></td>
<td class="action-links">
<a href="editProgram?id=<%= p.getId() %>" class="edit-btn">Edit</a>
<a href="deleteProgram?id=<%= p.getId() %>" class="delete-btn" onclick="return confirm('Are you sure you want to delete this program?')">Delete</a>
</td>
</tr>
<%
    }
}
%>
</tbody>
</table>

<br>
<a href="index.jsp" class="back-link">⬅ Back to Dashboard</a>

</body>
</html>