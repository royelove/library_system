package org.csu.service.impl;

import org.csu.mapper.BookMapper;
import org.csu.mapper.RecordMapper;//statisticServiceImpl是record的衍生，因此导入recordMapper
import org.csu.mapper.UserMapper;
import org.csu.pojo.Book;
import org.csu.service.StatisticsService;
import org.springframework.stereotype.Service;
import org.csu.util.DateUtil;

import java.text.SimpleDateFormat;
import java.util.*;

@Service(value = "statisticsService")
public class StatisticsServiceImpl implements StatisticsService {

    private BookMapper bookMapper;
    private RecordMapper recordMapper;
    private UserMapper userMapper;

    public void setBookMapper(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

    public void setRecordMapper(RecordMapper recordMapper) {
        this.recordMapper = recordMapper;
    }

    public void setUserMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public List<Book> getHotBooks(int count) {
        try {
            System.out.println("获取热门图书，数量：" + count);
            List<Book> hotBooks = bookMapper.selectHotBooks(count);
            System.out.println("热门图书数量：" + hotBooks.size());
            return hotBooks;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("获取热门图书异常：" + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<Map<String, Object>> getActiveUsers(int count) {
        try {
            System.out.println("获取活跃用户，数量：" + count);

            // 调用Mapper方法
            List<Map<String, Object>> activeUsers = recordMapper.selectUserBorrowCounts(count);

            System.out.println("活跃用户数量：" + activeUsers.size());
            for (Map<String, Object> user : activeUsers) {
                System.out.println("用户：" + user.get("userName") + "，借阅次数：" + user.get("borrowCount"));
            }

            return activeUsers;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("获取活跃用户异常：" + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public List<Map<String, Object>> getOverdueUsers() {
        try {
            System.out.println("获取逾期用户");

            // 调用Mapper方法
            List<Map<String, Object>> overdueUsers = recordMapper.selectOverdueUsers();

            System.out.println("逾期用户数量：" + overdueUsers.size());
            for (Map<String, Object> user : overdueUsers) {
                System.out.println("逾期用户：" + user.get("userName") + "，逾期次数：" + user.get("overdueCount"));
            }

            return overdueUsers;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("获取逾期用户异常：" + e.getMessage());
            return new ArrayList<>();
        }
    }

    @Override
    public String generateUserAnalysisReport() {
        StringBuilder markdown = new StringBuilder();

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            markdown.append("# 用户分析报告\n\n");
            markdown.append("生成时间：").append(sdf.format(new Date())).append("\n\n");
            markdown.append("---\n\n");

            // 热门图书
            markdown.append("## 一、热门图书排行榜（前5名）\n\n");
            List<Book> hotBooks = getHotBooks(5);
            if (hotBooks.isEmpty()) {
                markdown.append("暂无数据\n\n");
            } else {
                markdown.append("| 排名 | 图书名称 | 作者 | 出版社 | ISBN | 借阅次数 |\n");
                markdown.append("|------|----------|------|--------|------|----------|\n");
                int rank = 1;
                for (Book book : hotBooks) {
                    markdown.append(String.format("| %d | %s | %s | %s | %s | %d |\n",
                            rank++,
                            book.getBookName() != null ? book.getBookName() : "",
                            book.getBookAuthor() != null ? book.getBookAuthor() : "",
                            book.getBookPress() != null ? book.getBookPress() : "",
                            book.getBookIsbn() != null ? book.getBookIsbn() : "",
                            book.getBookBorrowCount() != null ? book.getBookBorrowCount() : 0));
                }
                markdown.append("\n");
            }

            markdown.append("---\n\n");

            // 活跃用户
            markdown.append("## 二、阅读最积极的用户（前5名）\n\n");
            List<Map<String, Object>> activeUsers = getActiveUsers(5);
            if (activeUsers.isEmpty()) {
                markdown.append("暂无数据\n\n");
            } else {
                markdown.append("| 排名 | 用户名 | 邮箱 | 借阅次数 | 注册时间 |\n");
                markdown.append("|------|--------|------|----------|----------|\n");
                int rank = 1;
                for (Map<String, Object> userData : activeUsers) {
                    String createTime = "";
                    createTime = DateUtil.formatDate(userData.get("createTime"), "yyyy-MM-dd");

                    markdown.append(String.format("| %d | %s | %s | %s | %s |\n",
                            rank++,
                            userData.get("userName") != null ? userData.get("userName").toString() : "",
                            userData.get("userEmail") != null ? userData.get("userEmail").toString() : "",
                            userData.get("borrowCount") != null ? userData.get("borrowCount").toString() : "0",
                            createTime));
                }
                markdown.append("\n");
            }

            markdown.append("---\n\n");

            // 不守信用户
            markdown.append("## 三、不守信用户列表（按逾期次数降序）\n\n");
            List<Map<String, Object>> overdueUsers = getOverdueUsers();
            if (overdueUsers.isEmpty()) {
                markdown.append("暂无逾期用户，大家都按时归还图书！🎉\n\n");
            } else {
                markdown.append("**统计说明**：统计实际归还时间晚于预计归还时间的用户\n\n");
                markdown.append("| 用户名 | 邮箱 | 逾期次数 | 最后逾期时间 | 注册时间 |\n");
                markdown.append("|--------|------|----------|--------------|----------|\n");
                for (Map<String, Object> userData : overdueUsers) {
                    String lastOverdueTime = DateUtil.formatDate(userData.get("lastOverdueTime"), "yyyy-MM-dd HH:mm:ss");

                    String createTime = "";
                    if (userData.get("createTime") != null) {
                        createTime = DateUtil.formatDate(userData.get("createTime"), "yyyy-MM-dd");
                    }

                    markdown.append(String.format("| %s | %s | %s | %s | %s |\n",
                            userData.get("userName") != null ? userData.get("userName").toString() : "",
                            userData.get("userEmail") != null ? userData.get("userEmail").toString() : "",
                            userData.get("overdueCount") != null ? userData.get("overdueCount").toString() : "0",
                            lastOverdueTime,
                            createTime));
                }
                markdown.append("\n");
            }

            markdown.append("---\n\n");

            // 统计总结
            markdown.append("## 四、统计总结\n\n");
            markdown.append("- **统计时间范围**：从系统运行至今\n");
            markdown.append("- **热门图书标准**：按借阅次数统计\n");
            markdown.append("- **活跃用户标准**：按借阅总次数统计\n");
            markdown.append("- **不守信用户标准**：实际归还时间 > 预计归还时间\n");
            markdown.append("- **数据更新时间**：").append(sdf.format(new Date())).append("\n\n");

            markdown.append("---\n\n");
            markdown.append("*报告生成结束*\n");

        } catch (Exception e) {
            e.printStackTrace();
            markdown.append("生成报告时出错：").append(e.getMessage()).append("\n");
        }

        return markdown.toString();
    }
}