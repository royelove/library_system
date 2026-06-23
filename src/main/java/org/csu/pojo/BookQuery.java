// org/csu/pojo/BookQuery.java
package org.csu.pojo;

import java.util.Date;

public class BookQuery {
    private String bookName;    // 对应book_name
    private String bookAuthor;  // 对应book_author
    private String bookPress;   // 对应book_press
    private String bookIsbn;    // 对应book_isbn
    private String bookStatus;  // 对应book_status

    // JSP页面需要的字段名（兼容页面）
    private String name;        // 兼容name字段
    private String author;      // 兼容author字段
    private String press;       // 兼容press字段

    // 分页参数
    private Integer pageNum = 1;
    private Integer pageSize = 10;

    // 开始时间和结束时间（可选）
    private Date startTime;
    private Date endTime;

    // Getters and Setters
    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
        this.name = bookName; //兼容字段
    }

    public String getBookAuthor() {
        return bookAuthor;
    }

    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
        this.author = bookAuthor; //兼容字段
    }

    public String getBookPress() {
        return bookPress;
    }

    public void setBookPress(String bookPress) {
        this.bookPress = bookPress;
        this.press = bookPress; //兼容字段
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public void setBookIsbn(String bookIsbn) {
        this.bookIsbn = bookIsbn;
    }

    public String getBookStatus() {
        return bookStatus;
    }

    public void setBookStatus(String bookStatus) {
        this.bookStatus = bookStatus;
    }

    // 兼容JSP页面的getter方法
    public String getName() {
        return name != null ? name : bookName;
    }

    public void setName(String name) {
        this.name = name;
        this.bookName = name;
    }

    public String getAuthor() {
        return author != null ? author : bookAuthor;
    }

    public void setAuthor(String author) {
        this.author = author;
        this.bookAuthor = author;
    }

    public String getPress() {
        return press != null ? press : bookPress;
    }

    public void setPress(String press) {
        this.press = press;
        this.bookPress = press;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }
}