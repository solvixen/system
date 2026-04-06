<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>排班申请</title>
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
            max-width: 600px;
            margin: 50px auto;
            padding: 0 20px;
        }
        .card {
            background: white;
            border-radius: 10px;
            padding: 30px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .form-group {
            margin-bottom: 20px;
        }
        .form-group label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
        }
        .form-group select, .form-group input, .form-group textarea {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
        }
        button {
            background: #667eea;
            color: white;
            border: none;
            padding: 12px 30px;
            border-radius: 5px;
            cursor: pointer;
            width: 100%;
        }
    </style>
</head>
<body>
<div class="header">
    <h2>排班申请</h2>
    <div class="nav">
        <a href="/doctor/dashboard">首页</a>
        <a href="/doctor/scheduleApply">排班申请</a>
        <a href="/logout">退出</a>
    </div>
</div>
<div class="container">
    <div class="card">
        <h3>申请新排班</h3>
        <form id="applyForm">
            <div class="form-group">
                <label>科室</label>
                <select id="deptId" required>
                    <option value="">请选择</option>
                    <c:forEach items="${departments}" var="d">
                        <option value="${d.id}">${d.deptName}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="form-group">
                <label>日期</label>
                <input type="date" id="date" required>
            </div>
            <div class="form-group">
                <label>时段</label>
                <select id="timeSlot" required>
                    <option value="morning">上午</option>
                    <option value="afternoon">下午</option>
                    <option value="evening">晚上</option>
                </select>
            </div>
            <div class="form-group">
                <label>最大预约人数</label>
                <input type="number" id="maxPatients" value="20" required>
            </div>
            <div class="form-group">
                <label>申请理由</label>
                <textarea id="reason" rows="3"></textarea>
            </div>
            <button type="submit">提交申请</button>
        </form>
    </div>
</div>
<script>
    $('#applyForm').submit(function(e) {
        e.preventDefault();
        $.ajax({
            url: '/doctor/applySchedule',
            type: 'POST',
            data: {
                deptId: $('#deptId').val(),
                date: $('#date').val(),
                timeSlot: $('#timeSlot').val(),
                maxPatients: $('#maxPatients').val(),
                reason: $('#reason').val()
            },
            success: function(res) {
                alert(res.message);
                if (res.success) location.href = '/doctor/dashboard';
            }
        });
    });
</script>
</body>
</html>