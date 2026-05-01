<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Departments</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4ff; color: #2d3748; }
        .navbar { background: #1a1a2e; padding: 16px 32px; display: flex;
                  align-items: center; justify-content: space-between; }
        .navbar a { color: white; text-decoration: none; font-weight: bold; }
        .navbar .brand { font-size: 1.3em; color: #e94560; }
        .container { max-width: 1100px; margin: 40px auto; padding: 0 20px; }
        .header-row { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
        h1 { font-size: 2em; color: #1a1a2e; }
        .btn { padding: 10px 20px; background: #e94560; color: white;
               text-decoration: none; border-radius: 8px; font-weight: bold; }
        .alert-success { background: #c6f6d5; border: 1px solid #9ae6b4; color: #276749;
                         padding: 12px 18px; border-radius: 8px; margin-bottom: 20px; }
        table { width: 100%; background: white; border-radius: 12px;
                box-shadow: 0 4px 20px rgba(0,0,0,0.08); border-collapse: collapse; overflow: hidden; }
        thead { background: #1a1a2e; color: white; }
        th, td { padding: 14px 18px; text-align: left; }
        tbody tr:nth-child(even) { background: #f7faff; }
        tbody tr:hover { background: #eef2ff; }
        .action-link { color: #e94560; text-decoration: none; font-weight: bold; }
        .action-link:hover { text-decoration: underline; }
        .back-link { margin-top: 24px; display: inline-block; color: #667eea; text-decoration: none; }
    </style>
</head>
<body>
    <div class="navbar">
        <a class="brand" href="/">&#128188; EMS</a>
        <div>
            <a href="/departments" style="margin-right:20px;">Departments</a>
            <a href="/employees">Employees</a>
        </div>
    </div>
    <div class="container">
        <div class="header-row">
            <h1>&#127970; Departments</h1>
            <a href="/departments/add" class="btn">+ Add Department</a>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="alert-success">${successMsg}</div>
        </c:if>

        <table>
            <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Location</th>
                    <th>Manager</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="dept" items="${departments}" varStatus="status">
                    <tr>
                        <td>${status.count}</td>
                        <td>${dept.name}</td>
                        <td>${dept.location}</td>
                        <td>${dept.managerName}</td>
                        <td><a href="/departments/edit/${dept.id}" class="action-link">Edit</a></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <a href="/" class="back-link">← Back to Home</a>
    </div>
</body>
</html>
