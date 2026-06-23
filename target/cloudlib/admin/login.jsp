<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>云借阅-图书管理系统</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/webbase.css"/>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/pages-login-manage.css"/>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.css">
    <style>
        /* 覆盖原有的.loginmanage样式 */
        .loginmanage {
            height: 100vh !important;
            width: 100vw !important;
            background: url('${pageContext.request.contextPath}/img/manage-bg.png') no-repeat center center fixed !important;
            background-size: cover !important;
            display: flex !important;
            justify-content: center !important;
            align-items: center !important;
            position: relative !important;
        }

        /* 或者直接在body上设置背景 */
        body {
            background: url('${pageContext.request.contextPath}/img/manage-bg.png') no-repeat center center fixed !important;
            background-size: cover !important;
            margin: 0 !important;
            padding: 0 !important;
            min-height: 100vh !important;
        }

        /* 确保.loginmanage透明以显示body背景 */
        .loginmanage {
            background: none !important;
            height: 100vh !important;
            width: 100vw !important;
            display: flex !important;
            justify-content: center !important;
            align-items: center !important;
        }
        sign_before_text{
            margin: 50px;
        }

    </style>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
</head>
<body>
<div class="loginmanage">
    <div class="py-container">
        <h4 class="manage-title">云借阅-图书管理系统</h4>
        <div class="loginform">
            <ul class="sui-nav nav-tabs tab-wraped">
                <li class="active">
                    <h3>账户登录</h3>
                </li>
            </ul>
            <div class="tab-content tab-wraped">
                <%--登录提示信息--%>
                <span style="color: red">${msg}</span>
                <div id="profile" class="tab-pane  active">
                    <form id="loginform" class="sui-form" action="${pageContext.request.contextPath}/user/login"
                          method="post">
                        <div class="input-prepend"> <div class="sign_before_text"><span class="add-on loginname">用户名</span> </div>
                            <input type="text" placeholder="企业邮箱" class="span2 input-xfat" name="email" required>
                        </div>
                        <div class="input-prepend"> <div class="sign_before_text"><span class="add-on loginpwd">密码</span> </div>
                            <input type="password" placeholder="请输入密码" class="span2 input-xfat" name="password" required>
                        </div>
                        <div class="logined">
                            <a class="sui-btn btn-block btn-xlarge btn-danger"
                               href='javascript:document.getElementById("loginform").submit();' target="_self">登&nbsp;&nbsp;录</a>
                        </div>
                        <div style="text-align: center; margin-top: 15px;">
                            <%-- 修改注册链接 --%>
                            <a href="${pageContext.request.contextPath}/user/register">没有账户？立即注册</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
<script type="text/javascript">
    /**
     * 登录超时 展示区跳出iframe
     */
    var _topWin = window;
    while (_topWin != _topWin.parent.window) {
        _topWin = _topWin.parent.window;
    }
    if (window != _topWin)
        _topWin.document.location.href = '${pageContext.request.contextPath}/admin/login.jsp';
</script>
</html>