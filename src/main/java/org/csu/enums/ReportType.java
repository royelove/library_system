// src/main/java/org/csu/enums/ReportType.java
package org.csu.enums;

/**
 * **********拓展功能————报表生成**********
 * 报表类型枚举
 * @author group12
 */
public enum ReportType {
    /**
     *
     */
    BOOK_REPORT("图书统计报表"),
    USER_REPORT("用户统计报表"),
    BORROW_REPORT("借阅统计报表"),
    OVERDUE_REPORT("逾期统计报表");

    private final String description;

    ReportType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}