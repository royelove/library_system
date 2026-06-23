<%-- 图书管理分页导航模板 --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<c:if test="${pageResult.total > 0}">
    <div class="text-center">
        <nav>
            <ul class="pagination" style="margin: 10px 0;">
                    <%-- 上一页 --%>
                <c:choose>
                    <c:when test="${pageResult.hasPreviousPage}">
                        <li>
                            <a href="${pageContext.request.contextPath}${gourl}?pageNum=${pageResult.pageNum - 1}&pageSize=${pageResult.pageSize}&bookName=${search.bookName}&bookAuthor=${search.bookAuthor}&bookPress=${search.bookPress}"
                               aria-label="Previous">
                                <span aria-hidden="true">&laquo; 上一页</span>
                            </a>
                        </li>
                    </c:when>
                    <c:otherwise>
                        <li class="disabled">
                            <span aria-hidden="true">&laquo; 上一页</span>
                        </li>
                    </c:otherwise>
                </c:choose>

                    <%-- 页码显示（最多显示5个页码） --%>
                <c:set var="startPage" value="${pageResult.pageNum - 2 > 0 ? pageResult.pageNum - 2 : 1}" />
                <c:set var="endPage" value="${startPage + 4 > pageResult.pages ? pageResult.pages : startPage + 4}" />

                <c:forEach begin="${startPage}" end="${endPage}" var="i">
                    <c:choose>
                        <c:when test="${i == pageResult.pageNum}">
                            <li class="active"><span>${i}</span></li>
                        </c:when>
                        <c:otherwise>
                            <li>
                                <a href="${pageContext.request.contextPath}${gourl}?pageNum=${i}&pageSize=${pageResult.pageSize}&bookName=${search.bookName}&bookAuthor=${search.bookAuthor}&bookPress=${search.bookPress}">
                                        ${i}
                                </a>
                            </li>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>

                    <%-- 下一页 --%>
                <c:choose>
                    <c:when test="${pageResult.hasNextPage}">
                        <li>
                            <a href="${pageContext.request.contextPath}${gourl}?pageNum=${pageResult.pageNum + 1}&pageSize=${pageResult.pageSize}&bookName=${search.bookName}&bookAuthor=${search.bookAuthor}&bookPress=${search.bookPress}"
                               aria-label="Next">
                                <span aria-hidden="true">下一页 &raquo;</span>
                            </a>
                        </li>
                    </c:when>
                    <c:otherwise>
                        <li class="disabled">
                            <span aria-hidden="true">下一页 &raquo;</span>
                        </li>
                    </c:otherwise>
                </c:choose>
            </ul>
        </nav>

            <%-- 分页信息 --%>
        <div class="text-muted" style="margin-bottom: 10px;">
            第 ${pageResult.pageNum}/${pageResult.pages} 页，
            共 ${pageResult.total} 条记录，
            每页 ${pageResult.pageSize} 条
        </div>

            <%-- 跳转到指定页 --%>
        <div class="form-inline" style="margin-bottom: 20px;">
            <div class="form-group">
                <label>跳转到：</label>
                <input type="number" id="jumpPage" class="form-control" style="width: 80px; margin: 0 5px;"
                       min="1" max="${pageResult.pages}" value="${pageResult.pageNum}">
                <button class="btn btn-default" onclick="jumpToBookPage('${gourl}')">确定</button>
            </div>
        </div>
    </div>

    <script>
        // 跳转到指定页
        function jumpToBookPage(gourl) {
            var pageNum = document.getElementById('jumpPage').value;
            if (!pageNum || pageNum < 1 || pageNum > ${pageResult.pages}) {
                alert('请输入有效的页码（1-${pageResult.pages}）');
                return;
            }

            // 构建URL
            var url = '${pageContext.request.contextPath}' + gourl + '?pageNum=' + pageNum +
                '&pageSize=${pageResult.pageSize}' +
                '&bookName=${search.bookName}' +
                '&bookAuthor=${search.bookAuthor}' +
                '&bookPress=${search.bookPress}';

            window.location.href = url;
        }
    </script>
</c:if>