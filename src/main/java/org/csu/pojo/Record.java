package org.csu.pojo;

import java.util.Date;

public class Record {
    private Integer recordId;
    private String recordBookname;
    private String recordBookisbn;
    private String recordBorrower;
    private Date recordBorrowtime;
    private Date recordRemandtime;
    private Integer userId;
    private Integer bookId;
    private Date createTime;

    // 兼容JSP页面
    private String bookname;
    private String bookisbn;
    private String borrower;
    private Date borrowTime;
    private Date remandTime;

    private Integer bookStatus;

    private Integer isLate;  // 是否逾期：0-未逾期，1-逾期

    // 兼容JSP字段
    private Integer late;  // 兼容字段

    // 无参构造
    public Record() {}

    public Integer getRecordId() { return recordId; }
    public void setRecordId(Integer recordId) { this.recordId = recordId; }

    public String getRecordBookname() { return recordBookname; }
    public void setRecordBookname(String recordBookname) {
        this.recordBookname = recordBookname;
        this.bookname = recordBookname;
    }

    public String getRecordBookisbn() { return recordBookisbn; }
    public void setRecordBookisbn(String recordBookisbn) {
        this.recordBookisbn = recordBookisbn;
        this.bookisbn = recordBookisbn;
    }

    public String getRecordBorrower() { return recordBorrower; }
    public void setRecordBorrower(String recordBorrower) {
        this.recordBorrower = recordBorrower;
        this.borrower = recordBorrower;
    }

    public Date getRecordBorrowtime() { return recordBorrowtime; }
    public void setRecordBorrowtime(Date recordBorrowtime) {
        this.recordBorrowtime = recordBorrowtime;
        this.borrowTime = recordBorrowtime;
    }

    public Date getRecordRemandtime() { return recordRemandtime; }
    public void setRecordRemandtime(Date recordRemandtime) {
        this.recordRemandtime = recordRemandtime;
        this.remandTime = recordRemandtime;
    }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getBookId() { return bookId; }
    public void setBookId(Integer bookId) { this.bookId = bookId; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Integer getBookStatus() { return bookStatus; }
    public void setBookStatus(Integer bookStatus) { this.bookStatus = bookStatus; }


    public String getBookname() {
        return bookname != null ? bookname : recordBookname;
    }
    public void setBookname(String bookname) {
        this.bookname = bookname;
        this.recordBookname = bookname;
    }

    public String getBookisbn() {
        return bookisbn != null ? bookisbn : recordBookisbn;
    }

    public String getBookIsbn() {
        return recordBookisbn;
    }

    public void setBookisbn(String bookisbn) {
        this.bookisbn = bookisbn;
        this.recordBookisbn = bookisbn;
    }

    public String getBorrower() {
        return borrower != null ? borrower : recordBorrower;
    }
    public void setBorrower(String borrower) {
        this.borrower = borrower;
        this.recordBorrower = borrower;
    }

    public Date getBorrowTime() {
        return borrowTime != null ? borrowTime : recordBorrowtime;
    }
    public void setBorrowTime(Date borrowTime) {
        this.borrowTime = borrowTime;
        this.recordBorrowtime = borrowTime;
    }

    public Date getRemandTime() {
        return remandTime != null ? remandTime : recordRemandtime;
    }
    public void setRemandTime(Date remandTime) {
        this.remandTime = remandTime;
        this.recordRemandtime = remandTime;
    }

    /**
     * 判断归还状态的方法 - 用于JSP页面
     */
    public String getReturnStatus() {
        // 如果bookStatus为2（归还中），显示"归还中"
        if (bookStatus != null && bookStatus == 2) {
            return "归还中";
        }
        if (recordRemandtime != null) {
            return "已归还";
        }
        return "未归还";
    }

    public boolean getShowRemandTime() {
        // 当recordRemandtime不为null且bookStatus不为2时，显示归还时间
        return recordRemandtime != null && (bookStatus == null || bookStatus != 2);
    }

    public boolean getShowReturning() {
        // bookStatus为2时显示"归还中"
        return bookStatus != null && bookStatus == 2;
    }

    public boolean getShowNotReturned() {
        // recordRemandtime为null且bookStatus不为2时，显示"未归还"
        return recordRemandtime == null && (bookStatus == null || bookStatus != 2);
    }

    /**
     * 获取显示用的归还时间（解决时区问题）
     */
    public String getDisplayRemandTime() {
        if (bookStatus != null && bookStatus == 2) {
            return "归还中";
        }
        if (recordRemandtime != null) {
            return "已归还";
        }
        return "未归还";
    }

    public Integer getIsLate() { return isLate; }
    public void setIsLate(Integer isLate) {
        this.isLate = isLate;
        this.late = isLate;
    }

    public Integer getLate() {
        return late != null ? late : isLate;
    }
    public void setLate(Integer late) {
        this.late = late;
        this.isLate = late;
    }

    @Override
    public String toString() {
        return "Record{" +
                "recordId=" + recordId +
                ", recordBookname='" + recordBookname + '\'' +
                ", recordBookisbn='" + recordBookisbn + '\'' +
                ", recordBorrower='" + recordBorrower + '\'' +
                ", bookStatus=" + bookStatus +
                '}';
    }
}