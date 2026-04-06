<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>统计报表</title>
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
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 20px;
            margin-bottom: 30px;
        }
        .stat-card {
            background: white;
            border-radius: 10px;
            padding: 20px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .stat-card h3 {
            color: #667eea;
            margin-bottom: 15px;
            border-bottom: 2px solid #667eea;
            padding-bottom: 10px;
        }
        .stat-item {
            display: flex;
            justify-content: space-between;
            padding: 10px 0;
            border-bottom: 1px solid #eee;
        }
        .stat-label {
            font-weight: bold;
            color: #555;
        }
        .stat-value {
            color: #333;
            font-size: 18px;
        }
        .stat-number {
            font-size: 36px;
            font-weight: bold;
            color: #667eea;
            text-align: center;
            margin: 15px 0;
        }
    </style>
</head>
<body>
<div class="header">
    <h2>统计报表</h2>
    <div class="nav">
        <a href="/admin/dashboard">首页</a>
        <a href="/admin/scheduleApproval">排班审核</a>
        <a href="/admin/appointmentApproval">预约审核</a>
        <a href="/admin/statistics">统计报表</a>
        <a href="/logout">退出</a>
    </div>
</div>
<div class="container">
    <div class="stats-grid">
        <div class="stat-card">
            <h3>用户统计</h3>
            <div class="stat-item">
                <span class="stat-label">医生总数：</span>
                <span class="stat-value" id="doctorCount">-</span>
            </div>
            <div class="stat-item">
                <span class="stat-label">患者总数：</span>
                <span class="stat-value" id="patientCount">-</span>
            </div>
        </div>

        <div class="stat-card">
            <h3>排班统计</h3>
            <div class="stat-item">
                <span class="stat-label">总排班数：</span>
                <span class="stat-value" id="totalSchedules">-</span>
            </div>
            <div class="stat-item">
                <span class="stat-label">已通过：</span>
                <span class="stat-value" id="approvedSchedules">-</span>
            </div>
            <div class="stat-item">
                <span class="stat-label">待审核：</span>
                <span class="stat-value" id="pendingSchedules">-</span>
            </div>
        </div>

        <div class="stat-card">
            <h3>预约统计</h3>
            <div class="stat-item">
                <span class="stat-label">总预约数：</span>
                <span class="stat-value" id="totalAppointments">-</span>
            </div>
            <div class="stat-item">
                <span class="stat-label">已确认：</span>
                <span class="stat-value" id="confirmedAppointments">-</span>
            </div>
            <div class="stat-item">
                <span class="stat-label">待审核：</span>
                <span class="stat-value" id="pendingAppointments">-</span>
            </div>
            <div class="stat-item">
                <span class="stat-label">已取消：</span>
                <span class="stat-value" id="cancelledAppointments">-</span>
            </div>
        </div>
    </div>

    <div class="stat-card">
        <h3>系统信息</h3>
        <div class="stat-item">
            <span class="stat-label">系统名称：</span>
            <span class="stat-value">医院管理系统</span>
        </div>
        <div class="stat-item">
            <span class="stat-label">版本：</span>
            <span class="stat-value">1.0.0</span>
        </div>
        <div class="stat-item">
            <span class="stat-label">当前时间：</span>
            <span class="stat-value" id="currentTime"></span>
        </div>
    </div>
</div>

<script>
    function loadStatistics() {
        $.get('/admin/getStatistics', function(res) {
            if (res.success) {
                var data = res.data;
                $('#doctorCount').text(data.doctorCount || 0);
                $('#patientCount').text(data.patientCount || 0);

                if (data.scheduleStats) {
                    $('#totalSchedules').text(data.scheduleStats.totalSchedules || 0);
                    $('#approvedSchedules').text(data.scheduleStats.approvedSchedules || 0);
                    $('#pendingSchedules').text(data.scheduleStats.pendingSchedules || 0);
                }

                if (data.appointmentStats) {
                    $('#totalAppointments').text(data.appointmentStats.totalAppointments || 0);
                    $('#confirmedAppointments').text(data.appointmentStats.confirmedAppointments || 0);
                    $('#pendingAppointments').text(data.appointmentStats.pendingAppointments || 0);
                    $('#cancelledAppointments').text(data.appointmentStats.cancelledAppointments || 0);
                }
            }
        });
    }

    function updateTime() {
        var now = new Date();
        $('#currentTime').text(now.toLocaleString());
    }

    $(document).ready(function() {
        loadStatistics();
        updateTime();
        setInterval(updateTime, 1000);
    });
</script>
</body>
</html>