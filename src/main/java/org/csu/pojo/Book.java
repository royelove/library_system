package org.csu.pojo;

import java.math.BigDecimal;
import java.util.Date;

public class Book {
    private Integer bookId;
    private String bookName;
    private String bookIsbn;
    private String bookPress;
    private String bookAuthor;
    private Integer bookPagination;
    private BigDecimal bookPrice;
    private Date bookUploadtime;
    private String bookStatus;
    private Integer userId;
    private Date bookBorrowtime;
    private Date bookReturntime;
    private Date createTime;
    private Date updateTime;

    // 为了兼容JSP页面中的字段名
    private String name;        // 对应bookName
    private String isbn;        // 对应bookIsbn
    private String press;       // 对应bookPress
    private String author;      // 对应bookAuthor
    private Integer pagination; // 对应bookPagination
    private BigDecimal price;   // 对应bookPrice
    private String status;      // 对应bookStatus
    private String borrower;    // 借阅人姓名（通过关联查询）
    private Date borrowTime;    // 对应bookBorrowtime
    private Date returnTime;    // 对应bookReturntime

    // 无参构造
    public Book() {}

    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    public String getBookName() { return bookName; }
    public void setBookName(String bookName) {
        this.bookName = bookName;
        this.name = bookName;
    }

    public String getBookIsbn() { return bookIsbn; }
    public void setBookIsbn(String bookIsbn) {
        this.bookIsbn = bookIsbn;
        this.isbn = bookIsbn;
    }

    public String getBookPress() { return bookPress; }
    public void setBookPress(String bookPress) {
        this.bookPress = bookPress;
        this.press = bookPress;
    }

    public String getBookAuthor() { return bookAuthor; }
    public void setBookAuthor(String bookAuthor) {
        this.bookAuthor = bookAuthor;
        this.author = bookAuthor;
    }

    public Integer getBookPagination() { return bookPagination; }
    public void setBookPagination(Integer bookPagination) {
        this.bookPagination = bookPagination;
        this.pagination = bookPagination;
    }

    public BigDecimal getBookPrice() { return bookPrice; }
    public void setBookPrice(BigDecimal bookPrice) {
        this.bookPrice = bookPrice;
        this.price = bookPrice;
    }

    public Date getBookUploadtime() { return bookUploadtime; }
    public void setBookUploadtime(Date bookUploadtime) { this.bookUploadtime = bookUploadtime; }

    public String getBookStatus() { return bookStatus; }
    public void setBookStatus(String bookStatus) {
        this.bookStatus = bookStatus;
        this.status = bookStatus;
    }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Date getBookBorrowtime() { return bookBorrowtime; }
    public void setBookBorrowtime(Date bookBorrowtime) {
        this.bookBorrowtime = bookBorrowtime;
        this.borrowTime = bookBorrowtime;
    }

    public Date getBookReturntime() { return bookReturntime; }
    public void setBookReturntime(Date bookReturntime) {
        this.bookReturntime = bookReturntime;
        this.returnTime = bookReturntime;
    }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }

    public String getName() { return name != null ? name : bookName; }
    public void setName(String name) {
        this.name = name;
        this.bookName = name;
    }

    public String getIsbn() { return isbn != null ? isbn : bookIsbn; }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
        this.bookIsbn = isbn;
    }

    public String getPress() { return press != null ? press : bookPress; }
    public void setPress(String press) {
        this.press = press;
        this.bookPress = press;
    }

    public String getAuthor() { return author != null ? author : bookAuthor; }
    public void setAuthor(String author) {
        this.author = author;
        this.bookAuthor = author;
    }

    public Integer getPagination() { return pagination != null ? pagination : bookPagination; }
    public void setPagination(Integer pagination) {
        this.pagination = pagination;
        this.bookPagination = pagination;
    }

    public BigDecimal getPrice() { return price != null ? price : bookPrice; }
    public void setPrice(BigDecimal price) {
        this.price = price;
        this.bookPrice = price;
    }

    public String getStatus() { return status != null ? status : bookStatus; }
    public void setStatus(String status) {
        this.status = status;
        if (status != null) {
            this.bookStatus = status;
        }
    }

    public String getBorrower() { return borrower; }
    public void setBorrower(String borrower) { this.borrower = borrower; }

    public Date getBorrowTime() { return borrowTime != null ? borrowTime : bookBorrowtime; }
    public void setBorrowTime(Date borrowTime) {
        this.borrowTime = borrowTime;
        this.bookBorrowtime = borrowTime;
    }

    public Date getReturnTime() { return returnTime != null ? returnTime : bookReturntime; }
    public void setReturnTime(Date returnTime) {
        this.returnTime = returnTime;
        this.bookReturntime = returnTime;
    }

    //id属性
    public Integer getId() { return bookId; }
    public void setId(Integer id) { this.bookId = id; }

    // 借阅次数字段
    private Integer bookBorrowCount;

    public Integer getBookBorrowCount() { return bookBorrowCount; }
    public void setBookBorrowCount(Integer bookBorrowCount) {
        this.bookBorrowCount = bookBorrowCount;
    }

    // 兼容字段
    private Integer borrowCount;

    public Integer getBorrowCount() {
        return borrowCount != null ? borrowCount : bookBorrowCount;
    }
    public void setBorrowCount(Integer borrowCount) {
        this.borrowCount = borrowCount;
        this.bookBorrowCount = borrowCount;
    }
}