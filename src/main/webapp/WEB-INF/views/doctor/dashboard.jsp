<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>医生控制台</title>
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
        .btn-apply {
            background: #4caf50;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            cursor: pointer;
        }
    </style>
</head>
<body>
<div class="header">
    <h2>医生控制台</h2>
    <div class="nav">
        <a href="/doctor/dashboard">首页</a>
        <a href="/doctor/scheduleApply">排班申请</a>
        <a href="/logout">退出</a>
    </div>
</div>
<div class="container">
    <div class="card">
        <h3>欢迎，${sessionScope.currentUser.realName}医生</h3>
    </div>
    <div class="card">
        <h3>我的排班</h3>
        <table>
            <thead><tr><th>科室</th><th>日期</th><th>时段</th><th>最大号源</th><th>已预约</th><th>状态</th></tr></thead>
            <tbody>
            <c:forEach items="${schedules}" var="s">
                <tr>
                    <td>${s.deptName}</td>
                    <td>${s.scheduleDate}</td>
                    <td>${s.timeSlot}</td>
                    <td>${s.maxPatients}</td>
                    <td>${s.currentPatients}</td>
                    <td>${s.status}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
    <div class="card">
        <h3>我的预约患者</h3>
        <table>
            <thead><tr><th>患者</th><th>日期</th><th>时段</th><th>症状</th><th>状态</th></tr></thead>
            <tbody>
            <c:forEach items="${appointments}" var="a">
                <tr>
                    <td>${a.patientName}</td>
                    <td>${a.scheduleDate}</td>
                    <td>${a.timeSlot}</td>
                    <td>${a.symptom}</td>
                    <td>${a.status}</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>