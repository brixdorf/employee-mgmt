<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employees</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4ff; }
        .navbar { background: #1a1a2e; padding: 16px 32px; display: flex;
                  align-items: center; justify-content: space-between; }
        .navbar a { color: white; text-decoration: none; font-weight: bold; }
        .navbar .brand { font-size: 1.3em; color: #e94560; }
        .container { max-width: 1200px; margin: 40px auto; padding: 0 20px; }
        .header-row { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
        h1 { font-size: 2em; color: #1a1a2e; }
        .btn { padding: 10px 20px; background: #e94560; color: white;
               text-decoration: none; border-radius: 8px; font-weight: bold; }
        .alert-success { background: #c6f6d5; border: 1px solid #9ae6b4; color: #276749;
                         padding: 12px 18px; border-radius: 8px; margin-bottom: 20px; }
        .note { background: #ebf4ff; border: 1px solid #bee3f8; color: #2b6cb0;
                padding: 10px 16px; border-radius: 8px; margin-bottom: 20px; font-size: 0.9em; }
        table { width: 100%; background: white; border-radius: 12px;
                box-shadow: 0 4px 20px rgba(0,0,0,0.08); border-collapse: collapse; overflow: hidden; }
        thead { background: #1a1a2e; color: white; }
        th, td { padding: 13px 16px; text-align: left; }
        tbody tr:nth-child(even) { background: #f7faff; }
        tbody tr:hover { background: #eef2ff; }
        .badge { background: #ebf4ff; color: #2b6cb0; padding: 3px 10px;
                 border-radius: 12px; font-size: 0.85em; font-weight: 600; }
        .action-link { color: #e94560; text-decoration: none; font-weight: bold; }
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
            <h1>&#128100; Employees</h1>
            <a href="/employees/add" class="btn">+ Add Employee</a>
        </div>

        <c:if test="${not empty successMsg}">
            <div class="alert-success">${successMsg}</div>
        </c:if>

        <div class="note">
            &#128204; Data below is fetched via a custom JPQL <strong>INNER JOIN</strong> 
            between Employee and Department tables.
        </div>

        <table>
            <thead>
                <tr>
                    <th>#</th>
                    <th>Name</th>
                    <th>Email</th>
                    <th>Designation</th>
                    <th>Salary (&#8377;)</th>
                    <th>Department</th>
                    <th>Location</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="emp" items="${employeeDetails}" varStatus="status">
                    <tr>
                        <td>${status.count}</td>
                        <td><strong>${emp.employeeName}</strong></td>
                        <td>${emp.email}</td>
                        <td>${emp.designation}</td>
                        <td><fmt:formatNumber value="${emp.salary}" type="number" groupingUsed="true"/></td>
                        <td><span class="badge">${emp.departmentName}</span></td>
                        <td>${emp.location}</td>
                        <td><a href="/employees/edit/${emp.employeeId}" class="action-link">Edit</a></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <a href="/" class="back-link">← Back to Home</a>
    </div>
</body>
</html>
