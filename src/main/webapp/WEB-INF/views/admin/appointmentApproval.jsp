<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>预约审核</title>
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
        .btn-approve { background: #4caf50; color: white; border: none; padding: 5px 12px; border-radius: 3px; cursor: pointer; margin-right: 5px; }
        .btn-reject { background: #f44336; color: white; border: none; padding: 5px 12px; border-radius: 3px; cursor: pointer; }
    </style>
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
</head>
<body>
<div class="header">
    <h2>预约审核</h2>
    <div class="nav">
        <a href="/admin/dashboard">首页</a>
        <a href="/admin/scheduleApproval">排班审核</a>
        <a href="/admin/appointmentApproval">预约审核</a>
        <a href="/logout">退出</a>
    </div>
</div>
<div class="container">
    <div class="card">
        <h3>待审核预约列表</h3>
        <table>
            <thead><tr><th>患者</th><th>医生</th><th>科室</th><th>日期</th><th>时段</th><th>症状</th><th>操作</th></tr></thead>
            <tbody>
            <c:forEach items="${appointments}" var="a">
                <tr>
                    <td>${a.patientName}</td>
                    <td>${a.doctorName}</td>
                    <td>${a.deptName}</td>
                    <td>${a.scheduleDate}</td>
                    <td>${a.timeSlot}</td>
                    <td>${a.symptom}</td>
                    <td>
                        <button class="btn-approve" onclick="approve(${a.id},'confirmed')">确认</button>
                        <button class="btn-reject" onclick="approve(${a.id},'rejected')">拒绝</button>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<script>
    function approve(id, status) {
        var remark = prompt('审核意见：');
        $.post('/admin/approveAppointment', {id: id, status: status, remark: remark}, function(res) {
            alert(res.message);
            if (res.success) location.reload();
        });
    }
</script>
</body>
</html>