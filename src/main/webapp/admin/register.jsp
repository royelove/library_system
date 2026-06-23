<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户注册 - 云借阅图书管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.css">
    <style>
        body {
            background-color: #f5f5f5;
            padding-top: 100px;
        }
        .register-container {
            max-width: 400px;
            margin: 0 auto;
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 20px rgba(0,0,0,0.1);
        }
        .register-header {
            text-align: center;
            margin-bottom: 30px;
        }
        .form-group {
            margin-bottom: 20px;
        }
        .btn-register {
            width: 100%;
            background-color: #28a745;
            border-color: #28a745;
        }
        .btn-register:hover {
            background-color: #218838;
            border-color: #1e7e34;
        }
        .login-link {
            text-align: center;
            margin-top: 20px;
        }
    </style>
    <script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
</head>
<body>
<div class="container">
    <div class="register-container">
        <div class="register-header">
            <h3>用户注册</h3>
            <p class="text-muted">创建您的云借阅账户</p>
        </div>

        <form id="registerForm">
            <div class="form-group">
                <label for="userName">姓名</label>
                <input type="text" class="form-control" id="userName" name="userName"
                       placeholder="请输入真实姓名" required>
            </div>

            <div class="form-group">
                <label for="userEmail">邮箱</label>
                <input type="email" class="form-control" id="userEmail" name="userEmail"
                       placeholder="请输入邮箱地址" required>
            </div>

            <div class="form-group">
                <label for="password">密码</label>
                <input type="password" class="form-control" id="password" name="password"
                       placeholder="请输入密码" required>
            </div>

            <div class="form-group">
                <label for="confirmPassword">确认密码</label>
                <input type="password" class="form-control" id="confirmPassword" name="confirmPassword"
                       placeholder="请再次输入密码" required>
            </div>

            <button type="submit" class="btn btn-primary btn-register">注册</button>

            <div class="login-link">
                <p>已有账户？ <a href="${pageContext.request.contextPath}/admin/login.jsp">立即登录</a></p>
            </div>
        </form>

        <div id="message" class="alert" style="display: none; margin-top: 20px;"></div>
    </div>
</div>

<script>
    $(document).ready(function() {
        $('#registerForm').submit(function(e) {
            e.preventDefault();

            // 验证密码是否一致
            if ($('#password').val() !== $('#confirmPassword').val()) {
                showMessage('密码与确认密码不一致', 'danger');
                return;
            }

            var formData = {
                userName: $('#userName').val(),
                userEmail: $('#userEmail').val(),
                password: $('#password').val(),
                confirmPassword: $('#confirmPassword').val()
            };

            $.ajax({
                url: '${pageContext.request.contextPath}/user/register',
                type: 'POST',
                contentType: 'application/json',
                data: JSON.stringify(formData),
                success: function(response) {
                    if (response.success) {
                        showMessage('注册成功！正在跳转到登录页面...', 'success');
                        setTimeout(function() {
                            window.location.href = '${pageContext.request.contextPath}/admin/login.jsp';
                        }, 2000);
                    } else {
                        showMessage('注册失败：' + response.message, 'danger');
                    }
                },
                error: function() {
                    showMessage('注册请求失败，请稍后重试', 'danger');
                }
            });
        });

        function showMessage(msg, type) {
            var alertClass = type === 'success' ? 'alert-success' : 'alert-danger';
            $('#message').removeClass('alert-success alert-danger')
                .addClass(alertClass)
                .text(msg)
                .show();
        }
    });
</script>
</body>
</html>