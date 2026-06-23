package org.csu.util;

import java.text.SimpleDateFormat;

/**
 * @author group12
 */
public class DateUtil {
    /**
     * 将各种类型的日期对象格式化为字符串
     * @param dateObj 日期对象（可以是 LocalDateTime、Date、Timestamp 等）
     * @param pattern 日期格式
     * @return 格式化后的日期字符串
     */
    public static String formatDate(Object dateObj, String pattern) {
        if (dateObj == null) {
            return "";
        }

        try {
            if (dateObj instanceof java.time.LocalDateTime) {
                java.time.LocalDateTime ldt = (java.time.LocalDateTime) dateObj;
                return ldt.format(java.time.format.DateTimeFormatter.ofPattern(pattern));
            } else if (dateObj instanceof java.time.LocalDate) {
                java.time.LocalDate ld = (java.time.LocalDate) dateObj;
                return ld.format(java.time.format.DateTimeFormatter.ofPattern(pattern));
            } else if (dateObj instanceof java.util.Date) {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                return sdf.format((java.util.Date) dateObj);
            } else if (dateObj instanceof java.sql.Timestamp) {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                return sdf.format((java.sql.Timestamp) dateObj);
            } else if (dateObj instanceof java.sql.Date) {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                return sdf.format((java.sql.Date) dateObj);
            } else {
                return dateObj.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return dateObj.toString();
        }
    }
}
