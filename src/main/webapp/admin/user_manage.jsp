<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <meta charset="utf-8">
    <title>用户管理</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/AdminLTE.css">
    <script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js"></script>
    <script src="${pageContext.request.contextPath}/js/my.js"></script>
    <style>
        .role-select {
            width: 120px;
            display: inline-block;
        }
        .action-buttons {
            min-width: 200px;
        }
        .role-badge {
            padding: 3px 8px;
            border-radius: 4px;
            font-size: 12px;
        }
        .role-admin {
            background-color: #f39c12;
            color: white;
        }
        .role-user {
            background-color: #00a65a;
            color: white;
        }
    </style>
</head>

<body class="hold-transition skin-red sidebar-mini">
<div class="box-header with-border">
    <h3 class="box-title">用户管理</h3>
    <div class="box-tools pull-right">
        <span class="label label-primary" style="font-size: 14px;">
            <i class="fa fa-user"></i> 当前用户：${currentUser.userName}
        </span>
    </div>
</div>
<div class="box-body">
    <!-- 用户列表 -->
    <div class="table-box">
        <table id="dataList" class="table table-bordered table-striped table-hover dataTable text-center">
            <thead>
            <tr>
                <th class="sorting_asc">用户ID</th>
                <th class="sorting">用户名</th>
                <th class="sorting">邮箱</th>
                <th class="sorting">角色</th>
                <th class="sorting">注册时间</th>
                <th class="sorting">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${pageResult.rows}" var="user">
                <tr>
                    <td>${user.userId}</td>
                    <td>${user.userName}</td>
                    <td>${user.userEmail}</td>
                    <td>
                        <c:choose>
                            <c:when test="${user.userId == currentUser.userId}">
                                <span class="role-badge role-admin">管理员（自己）</span>
                            </c:when>
                            <c:when test="${user.userRole == 'ADMIN'}">
                                <select class="form-control role-select" data-user-id="${user.userId}">
                                    <option value="ADMIN" selected>管理员</option>
                                    <option value="USER">普通用户</option>
                                </select>
                            </c:when>
                            <c:otherwise>
                                <select class="form-control role-select" data-user-id="${user.userId}">
                                    <option value="ADMIN">管理员</option>
                                    <option value="USER" selected>普通用户</option>
                                </select>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <c:if test="${not empty user.createTime}">
                            ${user.createTime}
                        </c:if>
                    </td>
                    <td class="action-buttons">
                        <c:if test="${user.userId != currentUser.userId}">
                            <button type="button" class="btn btn-warning btn-xs update-role-btn"
                                    data-user-id="${user.userId}" data-user-name="${user.userName}">
                                <i class="fa fa-sync"></i> 更新角色
                            </button>
                            <button type="button" class="btn btn-danger btn-xs delete-user-btn"
                                    data-user-id="${user.userId}" data-user-name="${user.userName}">
                                <i class="fa fa-trash"></i> 删除
                            </button>
                        </c:if>
                        <c:if test="${user.userId == currentUser.userId}">
                            <span class="text-muted"><i class="fa fa-info-circle"></i> 当前登录用户</span>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<script>
    $(document).ready(function() {
        // 更新角色按钮点击事件
        $('.update-role-btn').click(function() {
            var userId = $(this).data('user-id');
            var userName = $(this).data('user-name');
            var roleSelect = $(this).closest('tr').find('.role-select');
            var newRole = roleSelect.val();

            if (confirm('确定要将用户"' + userName + '"的角色设置为"' +
                (newRole === 'ADMIN' ? '管理员' : '普通用户') + '"吗？')) {

                $.ajax({
                    url: '${pageContext.request.contextPath}/user/updateRole',
                    type: 'POST',
                    data: {
                        userId: userId,
                        role: newRole
                    },
                    success: function(response) {
                        if (response.success) {
                            alert(response.message);
                            // 刷新页面
                            location.reload();
                        } else {
                            alert('更新失败：' + response.message);
                        }
                    },
                    error: function() {
                        alert('网络错误，请稍后重试');
                    }
                });
            }
        });

        // 删除用户按钮点击事件
        $('.delete-user-btn').click(function() {
            var userId = $(this).data('user-id');
            var userName = $(this).data('user-name');

            if (confirm('确定要删除用户"' + userName + '"吗？\n\n注意：该操作不可恢复！')) {

                $.ajax({
                    url: '${pageContext.request.contextPath}/user/deleteUser',
                    type: 'POST',
                    data: {
                        userId: userId
                    },
                    success: function(response) {
                        if (response.success) {
                            alert(response.message);
                            // 刷新页面
                            location.reload();
                        } else {
                            alert('删除失败：' + response.message);
                        }
                    },
                    error: function() {
                        alert('网络错误，请稍后重试');
                    }
                });
            }
        });

        // 角色选择变化时，高亮显示更新按钮
        $('.role-select').change(function() {
            var userId = $(this).data('user-id');
            var updateBtn = $(this).closest('tr').find('.update-role-btn');
            updateBtn.removeClass('btn-warning').addClass('btn-success');
        });

        // 如果没有用户数据，显示提示
        <c:if test="${empty pageResult.rows or pageResult.total == 0}">
        $('#dataList tbody').append(
            '<tr><td colspan="6" style="text-align: center; padding: 50px;">' +
            '<h4><i class="fa fa-info-circle"></i> 暂无用户数据</h4></td></tr>'
        );
        </c:if>
    });
</script>
</body>
</html>