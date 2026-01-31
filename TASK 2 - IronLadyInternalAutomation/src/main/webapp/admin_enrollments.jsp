<%@ page import="java.util.*, com.ironlady.Enrollment" %>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f5f5f5;
        }
        h2 {
            color: #333;
            border-bottom: 2px solid #4CAF50;
            padding-bottom: 10px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            background-color: white;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        th {
            background-color: #4CAF50;
            color: white;
            padding: 12px;
            text-align: left;
        }
        td {
            padding: 12px;
            border-bottom: 1px solid #ddd;
        }
        tr:hover {
            background-color: #f9f9f9;
        }
        .action-links a {
            text-decoration: none;
            padding: 5px 10px;
            border-radius: 3px;
            margin: 0 2px;
            font-size: 14px;
        }
        .approve {
            color: #4CAF50;
            border: 1px solid #4CAF50;
        }
        .reject {
            color: #f44336;
            border: 1px solid #f44336;
        }
        .delete {
            color: #ff9800;
            border: 1px solid #ff9800;
        }
        .action-links a:hover {
            opacity: 0.8;
        }
    </style>
</head>
<body>

<h2>Enrollments Dashboard</h2>

<table>
    <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Career Goal</th>
            <th>Program</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
    <%
    List<Enrollment> list = (List<Enrollment>) request.getAttribute("enrollments");
    for (Enrollment e : list) {
    %>
    <tr>
        <td><%= e.getId() %></td>
        <td><%= e.getLearnerName() %></td>
        <td><%= e.getEmail() %></td>
        <td><%= e.getCareerGoal() %></td>
        <td><%= e.getProgram() %></td>
        <td><%= e.getStatus() %></td>
        <td class="action-links">
            <a class="approve" href="updateStatus?id=<%=e.getId()%>&status=Approved">Approve</a>
            <a class="reject" href="updateStatus?id=<%=e.getId()%>&status=Rejected">Reject</a>
            <a class="delete" href="deleteEnrollment?id=<%=e.getId()%>">Delete</a>
        </td>
    </tr>
    <% } %>
    </tbody>
</table>

</body>
</html>