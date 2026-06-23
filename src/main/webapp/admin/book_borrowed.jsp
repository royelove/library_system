<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html>
<head>
    <meta charset="utf-8">
    <title>当前借阅</title>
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
    <h3 class="box-title">当前借阅</h3>
</div>
<div class="box-body">
    <!--工具栏 数据搜索 -->
    <div class="box-tools pull-right">
        <div class="has-feedback">
            <form action="${pageContext.request.contextPath}/book/searchBorrowed" method="get">
                图书名称：<input name="name" value="${search.name}">&nbsp;&nbsp;&nbsp;&nbsp;
                图书作者：<input name="author" value="${search.author}">&nbsp;&nbsp;&nbsp;&nbsp;
                出版社：<input name="press" value="${search.press}">&nbsp;&nbsp;&nbsp;&nbsp;
                <input class="btn btn-default" type="submit" value="查询">
            </form>
        </div>
    </div>
    <!--工具栏 数据搜索 /-->
    <!--数据列表-->
    <div class="table-box">
        <!-- 数据表格 -->
        <table id="dataList" class="table table-bordered table-striped table-hover dataTable text-center">
            <thead>
            <tr>
                <th class="sorting_asc">图书名称</th>
                <th class="sorting">图书作者</th>
                <th class="sorting">出版社</th>
                <th class="sorting">标准ISBN</th>
                <th class="sorting">书籍状态</th>
                <th class="sorting">借阅人</th>
                <th class="sorting">借阅时间</th>
                <th class="sorting">应归还时间</th>
                <th class="text-center">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${pageResult.rows}" var="book">
                <tr>
                    <td>${book.name}</td>
                    <td>${book.author}</td>
                    <td>${book.press}</td>
                    <td>${book.isbn}</td>
                    <td>
                        <c:choose>
                            <c:when test="${book.status == '1'}">
                                <span class="label label-warning">借阅中</span>
                            </c:when>
                            <c:when test="${book.status == '2'}">
                                <span class="label label-info">归还中</span>
                            </c:when>
                        </c:choose>
                    </td>
                    <td>${book.borrower}</td>
                    <td>
                        <fmt:formatDate value="${book.borrowTime}" pattern="yyyy-MM-dd HH:mm:ss" />
                    </td>
                    <td>
                        <fmt:formatDate value="${book.returnTime}" pattern="yyyy-MM-dd HH:mm:ss" />
                    </td>
                    <td class="text-center">
                        <c:choose>
                            <c:when test="${book.status == '1'}">
                                <!-- 用户申请归还按钮 -->
                                <button type="button" class="btn btn-warning btn-xs" onclick="returnBook(${book.id})">
                                    <i class="fa fa-reply"></i> 申请归还
                                </button>
                            </c:when>
                            <c:when test="${book.status == '2'}">
                                <!-- 归还中状态 -->
                                <span class="label label-info">归还中</span>
                                <!-- 管理员确认归还按钮 -->
                                <c:if test="${USER_SESSION.userRole == 'ADMIN' or USER_SESSION.role == 'ADMIN'}">
                                    <button type="button" class="btn btn-success btn-xs" onclick="returnConfirm(${book.id})">
                                        <i class="fa fa-check"></i> 确认归还
                                    </button>
                                </c:if>
                                <c:if test="${USER_SESSION.role == 'USER'}">
                                    <span class="label label-default">等待管理员确认</span>
                                </c:if>
                            </c:when>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <!-- 数据表格 /-->
        <!-- 在book_borrowed.jsp中替换原有的分页代码 -->
        <%--分页插件--%>
        <div class="text-center">
            <div id="pagination" class="pagination">
                <%@ include file="book_pagination.jsp" %>
            </div>
        </div>
    </div>
    <!-- 数据表格 /-->
</div>
<!-- /.box-body -->
</body>
</html>