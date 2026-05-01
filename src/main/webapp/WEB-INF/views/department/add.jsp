<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Department</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f4ff; }
        .navbar { background: #1a1a2e; padding: 16px 32px; }
        .navbar a { color: white; text-decoration: none; font-weight: bold; }
        .navbar .brand { font-size: 1.3em; color: #e94560; }
        .container { max-width: 600px; margin: 60px auto; padding: 0 20px; }
        .card { background: white; border-radius: 16px; padding: 40px;
                box-shadow: 0 8px 30px rgba(0,0,0,0.1); }
        h1 { font-size: 1.8em; color: #1a1a2e; margin-bottom: 28px; }
        .form-group { margin-bottom: 20px; }
        label { display: block; font-weight: 600; margin-bottom: 6px; color: #4a5568; }
        input[type=text] { width: 100%; padding: 10px 14px; border: 1px solid #cbd5e0;
                           border-radius: 8px; font-size: 1em; transition: border 0.2s; }
        input[type=text]:focus { outline: none; border-color: #667eea; }
        .error { color: #e53e3e; font-size: 0.85em; margin-top: 4px; }
        .alert-error { background: #fff5f5; border: 1px solid #feb2b2; color: #c53030;
                       padding: 12px 18px; border-radius: 8px; margin-bottom: 20px; }
        .btn { width: 100%; padding: 12px; background: #e94560; color: white;
               border: none; border-radius: 8px; font-size: 1.05em;
               font-weight: bold; cursor: pointer; margin-top: 8px; }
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
            <h1>&#127970; Add Department</h1>

            <c:if test="${not empty errorMsg}" xmlns:c="http://java.sun.com/jsp/jstl/core">
                <div class="alert-error">${errorMsg}</div>
            </c:if>

            <form:form action="/departments/add" method="post" modelAttribute="department">
                <div class="form-group">
                    <label>Department Name *</label>
                    <form:input path="name" placeholder="e.g. Engineering" />
                    <form:errors path="name" cssClass="error" />
                </div>
                <div class="form-group">
                    <label>Location</label>
                    <form:input path="location" placeholder="e.g. Bengaluru" />
                </div>
                <div class="form-group">
                    <label>Manager Name</label>
                    <form:input path="managerName" placeholder="e.g. Ravi Kumar" />
                </div>
                <button type="submit" class="btn">Save Department</button>
            </form:form>
            <a href="/departments" class="back-link">← Back to Departments</a>
        </div>
    </div>
</body>
</html>
