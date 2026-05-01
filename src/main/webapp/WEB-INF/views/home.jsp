<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Management System</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
               background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
               min-height: 100vh; display: flex; flex-direction: column;
               align-items: center; justify-content: center; color: white; }
        .hero { text-align: center; padding: 40px; }
        .hero h1 { font-size: 2.8em; margin-bottom: 10px; color: #e94560; }
        .hero p { font-size: 1.2em; color: #a8b2d8; margin-bottom: 40px; }
        .cards { display: flex; gap: 30px; flex-wrap: wrap; justify-content: center; }
        .card { background: rgba(255,255,255,0.05); border: 1px solid rgba(255,255,255,0.1);
                border-radius: 16px; padding: 30px 40px; text-align: center;
                transition: transform 0.3s, background 0.3s; cursor: pointer; }
        .card:hover { transform: translateY(-8px); background: rgba(233,69,96,0.15); }
        .card h2 { font-size: 1.5em; margin-bottom: 15px; color: #e94560; }
        .card p { color: #a8b2d8; margin-bottom: 20px; }
        .btn { display: inline-block; padding: 10px 24px; background: #e94560;
               color: white; text-decoration: none; border-radius: 8px;
               font-weight: bold; transition: background 0.3s; }
        .btn:hover { background: #c73652; }
    </style>
</head>
<body>
    <div class="hero">
        <h1>&#128188; Employee Management System</h1>
        <p>Manage your workforce — departments and employees in one place</p>
        <div class="cards">
            <div class="card">
                <h2>&#127970; Departments</h2>
                <p>View, add, and update department records</p>
                <a href="/departments" class="btn">Manage Departments</a>
            </div>
            <div class="card">
                <h2>&#128100; Employees</h2>
                <p>View, add, and update employee records</p>
                <a href="/employees" class="btn">Manage Employees</a>
            </div>
        </div>
    </div>
</body>
</html>
