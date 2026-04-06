<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>在线预约</title>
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
        .form-group {
            margin-bottom: 15px;
        }
        .form-group label {
            display: inline-block;
            width: 100px;
        }
        .form-group select, .form-group input {
            padding: 8px;
            width: 200px;
        }
        button {
            background: #667eea;
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 5px;
            cursor: pointer;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #eee;
        }
        th {
            background: #f8f9fa;
        }
        .btn-book {
            background: #4caf50;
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
    <h2>在线预约</h2>
    <div class="nav">
        <a href="/patient/dashboard">首页</a>
        <a href="/patient/appointment">预约</a>
        <a href="/logout">退出</a>
    </div>
</div>
<div class="container">
    <div class="card">
        <h3>选择科室和日期</h3>
        <div class="form-group">
            <label>科室：</label>
            <select id="deptId">
                <option value="">请选择</option>
                <c:forEach items="${departments}" var="d">
                    <option value="${d.id}">${d.deptName}</option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label>日期：</label>
            <input type="date" id="date">
        </div>
        <button onclick="search()">查询排班</button>
    </div>
    <div class="card" id="resultCard" style="display:none;">
        <h3>可预约排班</h3>
        <table id="scheduleTable">
            <thead><tr><th>医生</th><th>科室</th><th>日期</th><th>时段</th><th>剩余号源</th><th>操作</th></tr></thead>
            <tbody id="scheduleBody"></tbody>
        </table>
    </div>
</div>
<script>
    function search() {
        var deptId = $('#deptId').val();
        var date = $('#date').val();
        if (!deptId || !date) {
            alert('请选择科室和日期');
            return;
        }
        $.get('/patient/schedules', {deptId: deptId, date: date}, function(res) {
            if (res.success && res.data.length > 0) {
                var html = '';
                $.each(res.data, function(i, s) {
                    var remaining = s.maxPatients - s.currentPatients;
                    html += '<tr>' +
                        '<td>' + s.doctorName + '</td>' +
                        '<td>' + s.deptName + '</td>' +
                        '<td>' + s.scheduleDate + '</td>' +
                        '<td>' + s.timeSlot + '</td>' +
                        '<td>' + remaining + '</td>' +
                        '<td><button class="btn-book" onclick="book(' + s.id + ')">预约</button></td>' +
                        '</tr>';
                });
                $('#scheduleBody').html(html);
                $('#resultCard').show();
            } else {
                alert('没有可预约的排班');
            }
        });
    }
    function book(scheduleId) {
        var symptom = prompt('请描述症状：');
        if (symptom) {
            $.ajax({
                url: '/patient/book',
                type: 'POST',
                contentType: 'application/json',
                data: JSON.stringify({scheduleId: scheduleId, symptom: symptom}),
                success: function(res) {
                    alert(res.message);
                    if (res.success) search();
                }
            });
        }
    }
</script>
</body>
</html>