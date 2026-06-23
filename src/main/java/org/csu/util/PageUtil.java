package org.csu.util;

import java.util.Collections;
import java.util.List;

/**
 * 手动分页工具类
 * 用于在没有PageHelper或PageHelper不工作的情况下进行分页
 */
public class PageUtil {

    /**
     * 手动分页
     * @param list 所有数据列表
     * @param pageNum 页码（从1开始）
     * @param pageSize 每页大小
     * @param <T> 数据类型
     * @return 当前页数据
     */
    public static <T> List<T> getPageData(List<T> list, int pageNum, int pageSize) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }

        int total = list.size();
        int totalPages = (int) Math.ceil((double) total / pageSize);

        // 修正页码
        if (pageNum > totalPages) {
            pageNum = totalPages;
        }
        if (pageNum < 1) {
            pageNum = 1;
        }

        // 计算起始和结束位置
        int start = (pageNum - 1) * pageSize;
        int end = Math.min(start + pageSize, total);

        if (start >= total) {
            return Collections.emptyList();
        }

        return list.subList(start, end);
    }

    /**
     * 计算总页数
     * @param total 总记录数
     * @param pageSize 每页大小
     * @return 总页数
     */
    public static int getTotalPages(int total, int pageSize) {
        if (total <= 0 || pageSize <= 0) {
            return 0;
        }
        return (int) Math.ceil((double) total / pageSize);
    }

    /**
     * 获取分页信息
     * @param list 所有数据列表
     * @param pageNum 页码
     * @param pageSize 每页大小
     * @param <T> 数据类型
     * @return 分页信息对象
     */
    public static <T> PageInfo<T> getPageInfo(List<T> list, int pageNum, int pageSize) {
        int total = list != null ? list.size() : 0;
        int totalPages = getTotalPages(total, pageSize);

        // 修正页码
        if (pageNum > totalPages) pageNum = totalPages;
        if (pageNum < 1) pageNum = 1;

        List<T> pageData = getPageData(list, pageNum, pageSize);

        PageInfo<T> pageInfo = new PageInfo<>();
        pageInfo.setList(pageData);
        pageInfo.setPageNum(pageNum);
        pageInfo.setPageSize(pageSize);
        pageInfo.setTotal(total);
        pageInfo.setPages(totalPages);
        pageInfo.setHasPreviousPage(pageNum > 1);
        pageInfo.setHasNextPage(pageNum < totalPages);

        return pageInfo;
    }

    /**
     * 分页信息类
     */
    public static class PageInfo<T> {
        private List<T> list;
        private int pageNum;
        private int pageSize;
        private int total;
        private int pages;
        private boolean hasPreviousPage;
        private boolean hasNextPage;

        // Getters and Setters
        public List<T> getList() { return list; }
        public void setList(List<T> list) { this.list = list; }

        public int getPageNum() { return pageNum; }
        public void setPageNum(int pageNum) { this.pageNum = pageNum; }

        public int getPageSize() { return pageSize; }
        public void setPageSize(int pageSize) { this.pageSize = pageSize; }

        public int getTotal() { return total; }
        public void setTotal(int total) { this.total = total; }

        public int getPages() { return pages; }
        public void setPages(int pages) { this.pages = pages; }

        public boolean isHasPreviousPage() { return hasPreviousPage; }
        public void setHasPreviousPage(boolean hasPreviousPage) { this.hasPreviousPage = hasPreviousPage; }

        public boolean isHasNextPage() { return hasNextPage; }
        public void setHasNextPage(boolean hasNextPage) { this.hasNextPage = hasNextPage; }
    }
}