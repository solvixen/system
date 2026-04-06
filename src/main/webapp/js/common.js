// 通用工具函数

// 显示消息
function showMessage(message, type) {
    var $msg = $('#message');
    if ($msg.length === 0) {
        $msg = $('<div id="message" class="message"></div>');
        $('body').prepend($msg);
    }
    $msg.removeClass('success error').addClass(type).text(message).fadeIn();
    setTimeout(function() {
        $msg.fadeOut();
    }, 3000);
}

// 格式化日期
function formatDate(date, format) {
    if (!date) return '';
    var d = new Date(date);
    var year = d.getFullYear();
    var month = String(d.getMonth() + 1).padStart(2, '0');
    var day = String(d.getDate()).padStart(2, '0');
    var hours = String(d.getHours()).padStart(2, '0');
    var minutes = String(d.getMinutes()).padStart(2, '0');
    var seconds = String(d.getSeconds()).padStart(2, '0');

    if (format === 'date') return year + '-' + month + '-' + day;
    if (format === 'time') return hours + ':' + minutes + ':' + seconds;
    return year + '-' + month + '-' + day + ' ' + hours + ':' + minutes + ':' + seconds;
}

// 获取URL参数
function getUrlParam(name) {
    var reg = new RegExp('(^|&)' + name + '=([^&]*)(&|$)');
    var r = window.location.search.substr(1).match(reg);
    if (r != null) return decodeURIComponent(r[2]);
    return null;
}

// AJAX请求封装
function ajaxRequest(url, method, data, successCallback, errorCallback) {
    $.ajax({
        url: url,
        type: method,
        contentType: 'application/json',
        data: data ? JSON.stringify(data) : null,
        dataType: 'json',
        success: function(response) {
            if (response.success) {
                if (successCallback) successCallback(response);
            } else {
                showMessage(response.message, 'error');
                if (errorCallback) errorCallback(response);
            }
        },
        error: function(xhr, status, error) {
            showMessage('请求失败：' + error, 'error');
            if (errorCallback) errorCallback({message: error});
        }
    });
}

// 确认对话框
function confirmDialog(message, callback) {
    if (confirm(message)) {
        callback();
    }
}

// 加载状态显示
function showLoading(show) {
    if (show) {
        if ($('#loading').length === 0) {
            $('body').append('<div id="loading" style="position:fixed;top:0;left:0;width:100%;height:100%;background:rgba(0,0,0,0.5);z-index:9999;display:flex;justify-content:center;align-items:center;"><div style="background:white;padding:20px;border-radius:10px;">加载中...</div></div>');
        } else {
            $('#loading').show();
        }
    } else {
        $('#loading').hide();
    }
}

// 表格排序
function sortTable(tableId, columnIndex, order) {
    var table = document.getElementById(tableId);
    var tbody = table.tBodies[0];
    var rows = Array.from(tbody.rows);

    rows.sort(function(a, b) {
        var aVal = a.cells[columnIndex].innerText;
        var bVal = b.cells[columnIndex].innerText;

        if (order === 'asc') {
            return aVal.localeCompare(bVal);
        } else {
            return bVal.localeCompare(aVal);
        }
    });

    rows.forEach(function(row) {
        tbody.appendChild(row);
    });
}

// 导出为CSV
function exportToCSV(data, filename) {
    var csv = data.map(row => row.join(',')).join('\n');
    var blob = new Blob(["\uFEFF" + csv], {type: 'text/csv;charset=utf-8;'});
    var link = document.createElement('a');
    var url = URL.createObjectURL(blob);
    link.href = url;
    link.setAttribute('download', filename);
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    URL.revokeObjectURL(url);
}