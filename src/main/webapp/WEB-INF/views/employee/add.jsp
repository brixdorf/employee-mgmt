<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Employee</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4ff; }
        .navbar { background: #1a1a2e; padding: 16px 32px; }
        .navbar a { color: white; text-decoration: none; font-weight: bold; }
        .navbar .brand { font-size: 1.3em; color: #e94560; }
        .container { max-width: 620px; margin: 50px auto; padding: 0 20px; }
        .card { background: white; border-radius: 16px; padding: 40px;
                box-shadow: 0 8px 30px rgba(0,0,0,0.1); }
        h1 { font-size: 1.8em; color: #1a1a2e; margin-bottom: 28px; }
        .form-group { margin-bottom: 18px; }
        label { display: block; font-weight: 600; margin-bottom: 6px; color: #4a5568; }
        input[type=text], input[type=email], input[type=number], select {
            width: 100%; padding: 10px 14px; border: 1px solid #cbd5e0;
            border-radius: 8px; font-size: 1em; }
        input:focus, select:focus { outline: none; border-color: #667eea; }
        .error { color: #e53e3e; font-size: 0.85em; margin-top: 4px; }
        .alert-error { background: #fff5f5; border: 1px solid #feb2b2; color: #c53030;
                       padding: 12px 18px; border-radius: 8px; margin-bottom: 20px; }
        .btn { width: 100%; padding: 12px; background: #e94560; color: white;
               border: none; border-radius: 8px; font-size: 1.05em; font-weight: bold; cursor: pointer; }
        .btn:hover { background: #c73652; }
        .back-link { display: inline-block; margin-top: 16px; color: #667eea; text-decoration: none; }
    </style>
</head>
<body>
    <div class="navbar">
        <a class="brand" href="/">&#128188; EMS</a>
    </div>
    <div class="container">
        <div class="card">
            <h1>&#128100; Add Employee</h1>

            <c:if test="${not empty errorMsg}">
                <div class="alert-error">${errorMsg}</div>
            </c:if>

            <form:form action="/employees/add" method="post" modelAttribute="employee">
                <div class="form-group">
                    <label>Full Name *</label>
                    <form:input path="name" placeholder="e.g. Arjun Reddy" />
                    <form:errors path="name" cssClass="error" />
                </div>
                <div class="form-group">
                    <label>Email *</label>
                    <form:input path="email" placeholder="e.g. arjun@company.com" />
                    <form:errors path="email" cssClass="error" />
                </div>
                <div class="form-group">
                    <label>Designation *</label>
                    <form:input path="designation" placeholder="e.g. Senior Engineer" />
                    <form:errors path="designation" cssClass="error" />
                </div>
                <div class="form-group">
                    <label>Salary (&#8377;) *</label>
                    <form:input path="salary" type="number" placeholder="e.g. 75000" />
                    <form:errors path="salary" cssClass="error" />
                </div>
                <div class="form-group">
                    <label>Department *</label>
                    <form:select path="department.id">
                        <form:option value="" label="-- Select Department --" />
                        <c:forEach var="dept" items="${departments}">
                            <form:option value="${dept.id}" label="${dept.name}" />
                        </c:forEach>
                    </form:select>
                </div>
                <button type="submit" class="btn">Save Employee</button>
            </form:form>
            <a href="/employees" class="back-link">← Back to Employees</a>
        </div>
    </div>
</body>
</html>
