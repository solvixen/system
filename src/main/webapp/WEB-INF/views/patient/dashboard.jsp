<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>患者首页</title>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Microsoft YaHei', sans-serif; background: #f5f5f5; }
        .header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
        }
        .nav a {
            color: white;
            text-decoration: none;
            margin-left: 20px;
        }
        .container {
            max-width: 1200px;
            margin: 30px auto;
            padding: 0 20px;
        }
        .card {
            background: white;
            border-radius: 10px;
            padding: 20px;
            margin-bottom: 20px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #eee;
        }
        th {
            background: #f8f9fa;
        }
        .status-pending { color: #ff9800; }
        .status-confirmed { color: #4caf50; }
        .status-cancelled { color: #f44336; }
        .btn-cancel {
            background: #f44336;
            color: white;
            border: none;
            padding: 5px 12px;
            border-radius: 3px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div class="header">
    <h2>患者控制台</h2>
    <div class="nav">
        <a href="/patient/dashboard">首页</a>
        <a href="/patient/appointment">在线预约</a>
        <a href="/logout">退出</a>
    </div>
</div>
<div class="container">
    <div class="card">
        <h3>欢迎，${sessionScope.currentUser.realName}</h3>
    </div>
    <div class="card">
        <h3>我的预约记录</h3>
        <table>
            <thead>
            <tr><th>医生</th><th>科室</th><th>日期</th><th>时段</th><th>症状</th><th>状态</th><th>操作</th></tr>
            </thead>
            <tbody>
            <c:forEach items="${appointments}" var="a">
                <tr>
                    <td>${a.doctorName}</td>
                    <td>${a.deptName}</td>
                    <td>${a.scheduleDate}</td>
                    <td>${a.timeSlot}</td>
                    <td>${a.symptom}</td>
                    <td class="status-${a.status}">${a.status}</td>
                    <td>
                        <c:if test="${a.status == 'pending'}">
                            <button class="btn-cancel" onclick="cancel(${a.id})">取消</button>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<script>
    function cancel(id) {
        if (confirm('确定取消吗？')) {
            $.post('/patient/cancel', {id: id}, function(res) {
                if (res.success) location.reload();
                else alert(res.message);
            });
        }
    }
</script>
</body>
</html>