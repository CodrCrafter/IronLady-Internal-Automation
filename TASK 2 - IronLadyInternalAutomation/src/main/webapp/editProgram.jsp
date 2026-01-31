<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.ironlady.Program" %>

<html>
<head>
<title>Edit Program | Iron Lady</title>
<style>
body { font-family: Arial; }
form { width: 400px; margin: auto; }
input, textarea, select {
    width: 100%;
    padding: 8px;
    margin: 8px 0;
}
button {
    padding: 10px;
    width: 100%;
    background-color: #000;
    color: #fff;
    border: none;
}
</style>
</head>

<body>

<%
Program p = (Program) request.getAttribute("program");
%>

<h2 align="center">Edit Program</h2>

<form action="updateProgram" method="post">

<input type="hidden" name="id" value="<%= p.getId() %>" />

<label>Program Name</label>
<input type="text" name="program_name" value="<%= p.getProgramName() %>" required />

<label>Mode</label>
<select name="mode" required>
    <option value="Online" <%= "Online".equals(p.getMode()) ? "selected" : "" %>>Online</option>
    <option value="Offline" <%= "Offline".equals(p.getMode()) ? "selected" : "" %>>Offline</option>
    <option value="Hybrid" <%= "Hybrid".equals(p.getMode()) ? "selected" : "" %>>Hybrid</option>
</select>

<label>Duration</label>
<input type="text" name="duration" value="<%= p.getDuration() %>" required />

<label>Description</label>
<textarea name="description" rows="4" required><%= p.getDescription() %></textarea>

<button type="submit">Update Program</button>

</form>

<br>
<div align="center">
<a href="programs">⬅ Back to Programs</a>
</div>

</body>
</html>