package org.csu.query;

import java.util.Date;

public class RecordQuery {
    private String recordBorrower;   // 借阅人
    private String recordBookname;   // 图书名称
    private String bookname;        // 兼容字段
    private String borrower;        // 兼容字段
    private Date startDate;         // 开始时间
    private Date endDate;           // 结束时间

    public String getRecordBorrower() {
        return recordBorrower;
    }

    public void setRecordBorrower(String recordBorrower) {
        this.recordBorrower = recordBorrower;
        this.borrower = recordBorrower;
    }

    public String getRecordBookname() {
        return recordBookname;
    }

    public void setRecordBookname(String recordBookname) {
        this.recordBookname = recordBookname;
        this.bookname = recordBookname;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
        this.recordBookname = bookname;
    }

    public String getBorrower() {
        return borrower;
    }

    public void setBorrower(String borrower) {
        this.borrower = borrower;
        this.recordBorrower = borrower;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "RecordQuery{" +
                "recordBorrower='" + recordBorrower + '\'' +
                ", recordBookname='" + recordBookname + '\'' +
                '}';
    }
}