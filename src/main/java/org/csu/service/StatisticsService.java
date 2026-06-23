package org.csu.service;

import org.csu.pojo.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface StatisticsService {

    /**
     * 获取热门图书（按借阅次数降序）
     * @param count 获取数量
     * @return 热门图书列表
     */
    List<Book> getHotBooks(int count);

    /**
     * 获取活跃用户（按借阅次数降序）
     * @param count 获取数量
     * @return 活跃用户列表
     */
    List<Map<String, Object>> getActiveUsers(int count);

    /**
     * 获取不守信用户（逾期归还的用户）
     * @return 不守信用户列表
     */
    List<Map<String, Object>> getOverdueUsers();

    /**
     * 生成用户分析报告（Markdown格式）
     * @return Markdown报告内容
     */
    String generateUserAnalysisReport();






}