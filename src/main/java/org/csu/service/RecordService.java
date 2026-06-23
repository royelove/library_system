package org.csu.service;

import org.csu.pojo.Record;
import org.csu.query.RecordQuery;
import org.csu.util.PageUtil;

import java.util.List;

/**
 * @author group12
 */
public interface RecordService {
    /**
     * get history
     * @param userId userId
     * @return Record list
     */
    List<Record> getBorrowHistoryByUser(int userId);

    /**
     * search records
     * @param query
     * @param page
     * @param size
     * @return PageUtil.PageInfo 修改返回类型
     */
    PageUtil.PageInfo<Record> searchRecords(RecordQuery query, int page, int size);

    /**
     * 添加借阅记录
     * @param record 借阅记录
     * @return 操作结果
     */
    int addRecord(Record record);

    /**
     * 根据条件查询借阅记录（不分页）
     * @param query 查询条件
     * @return 借阅记录列表
     */
    List<Record> searchRecordsByCondition(RecordQuery query);

    /**
     * 获取所有借阅记录
     * @return 借阅记录列表
     */
    List<Record> getAllRecords();

    Record getRecordById(Integer recordId);
}