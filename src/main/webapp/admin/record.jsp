<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>

<head>
    <meta charset="utf-8">
    <title>借阅记录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/AdminLTE.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pagination.css">
    <script src="${pageContext.request.contextPath}/js/jquery.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js"></script>
    <script src="${pageContext.request.contextPath}/js/pagination.js"></script>
    <script src="${pageContext.request.contextPath}/js/my.js"></script>
</head>

<body class="hold-transition skin-red sidebar-mini">
<!-- .box-body -->
<div class="box-header with-border">
    <h3 class="box-title">借阅记录</h3>
</div>
<div class="box-body">
    <!--工具栏 数据搜索 -->
    <div class="box-tools pull-right">
        <div class="has-feedback">
            <form action="${pageContext.request.contextPath}/record/searchRecords" method="get" id="searchForm">
                <input type="hidden" name="pageNum" value="1">
                <input type="hidden" name="pageSize" value="10">
                <c:if test="${USER_SESSION.userRole == 'ADMIN'}">
                    借阅人：<input name="recordBorrower" value="${search.recordBorrower}">&nbsp;&nbsp;&nbsp;&nbsp;
                </c:if>
                图书名称：<input name="recordBookname" value="${search.recordBookname}">&nbsp;&nbsp;&nbsp;&nbsp;
                <button class="btn btn-default" type="submit">查询</button>
            </form>
        </div>
    </div>

    <div class="text-center">
        <!-- 导出按钮 -->
        <button class="btn btn-success" onclick="exportMyRecords()" style="margin-left: 10px;">
            <i class="fa fa-download"></i> 导出我的借阅记录
        </button>

        <c:if test="${USER_SESSION.userRole == 'ADMIN'}">
            <button class="btn btn-primary" onclick="generateUserAnalysisReport()" style="margin-left: 10px;">
                <i class="fa fa-chart-bar"></i> 生成用户分析报告
            </button>
        </c:if>
    </div>

    <!--工具栏 数据搜索 /-->
    <!-- 数据列表 -->
    <div class="table-box">
        <!--数据表格-->
        <table id="dataList" class="table table-bordered table-striped table-hover dataTable text-center">
            <thead>
            <tr>
                <th class="sorting">借阅人</th>
                <th class="sorting_asc">图书名称</th>
                <th class="sorting">标准ISBN</th>
                <th class="sorting">借阅时间</th>
                <th class="sorting">归还状态</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${pageResult.rows}" var="record">
                <tr>
                    <td>${record.borrower}</td>
                    <td>${record.bookname}</td>
                    <td>${record.bookisbn}</td>
                    <td>
                        <c:choose>
                            <c:when test="${record.borrowTime != null}">
                                <fmt:formatDate value="${record.borrowTime}" pattern="yyyy-MM-dd HH:mm"/>
                            </c:when>
                            <c:otherwise>暂无</c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <c:choose>
                            <%-- 如果有归还时间且状态不是"归还中"，显示具体归还时间 --%>
                            <c:when test="${record.remandTime != null and record.bookStatus != 2}">
                                <fmt:formatDate value="${record.remandTime}" pattern="yyyy-MM-dd HH:mm"/>
                            </c:when>
                            <%-- 如果状态是"归还中"，显示"归还中" --%>
                            <c:when test="${record.bookStatus == 2}">
                                <span class="label label-warning">归还中</span>
                            </c:when>
                            <%-- 否则显示"未归还" --%>
                            <c:otherwise>
                                <span class="label label-default">未归还</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <!--数据表格/-->

        <!-- 统一分页导航 -->
        <%@ include file="common_pagination.jsp" %>

        <%--如果没有记录--%>
        <c:if test="${empty pageResult.rows or pageResult.total == 0}">
            <div class="alert alert-info" style="margin-top: 20px;">
                <h4><i class="fa fa-info-circle"></i> 提示</h4>
                暂无借阅记录。
            </div>
        </c:if>
    </div>
    <!-- 数据列表 /-->
</div>
<!-- /.box-body -->
</body>
<script>
    // 导出我的借阅记录
    function exportMyRecords() {
        // 显示加载提示
        alert('正在生成Excel文件，请稍候...');

        // 创建iframe来下载文件
        var iframe = document.createElement('iframe');
        iframe.style.display = 'none';
        iframe.src = '${pageContext.request.contextPath}/record/exportMyRecords';
        document.body.appendChild(iframe);

        // 5秒后移除iframe
        setTimeout(function() {
            document.body.removeChild(iframe);
        }, 5000);
    }

    // 生成用户分析报告
    function generateUserAnalysisReport() {
        // 确认是否生成报告
        if (confirm('确定要生成用户分析报告吗？\n报告内容：\n1. 热门图书排行榜\n2. 活跃用户\n3. 不守信用户')) {
            // 显示加载提示
            alert('正在生成分析报告，请稍候...');

            // 创建iframe来下载文件
            var iframe = document.createElement('iframe');
            iframe.style.display = 'none';
            iframe.src = '${pageContext.request.contextPath}/record/generateUserAnalysisReport';
            document.body.appendChild(iframe);

            // 5秒后移除iframe
            setTimeout(function() {
                document.body.removeChild(iframe);
            }, 5000);
        }
    }
</script>
</html>