package org.csu.mapper;

import org.apache.ibatis.annotations.Param;
import org.csu.pojo.Record;
import org.csu.query.RecordQuery;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;
import java.util.Map;

@Mapper
public interface RecordMapper {
    int insert(Record record);
    Record selectById(Integer recordId);
    List<Record> selectByUserId(Integer userId);
    List<Record> selectByCondition(RecordQuery query);
    int update(Record record);
    List<Record> selectAll();

    /**
     * 根据图书ID查询借阅记录
     * @param bookId 图书ID
     * @return 借阅记录
     */
    int updateRemandTimeByBookId(@Param("bookId") Integer bookId, @Param("remandTime") String remandTime);

    /**
     * 根据图书ID和用户ID查询借阅记录
     * @param bookId 图书ID
     * @param userId 用户ID
     * @return 借阅记录列表
     */
    List<Record> selectByBookAndUser(@Param("bookId") Integer bookId, @Param("userId") Integer userId);

    /**
     * 查询用户未归还的记录
     * @param userId 用户ID
     * @return 未归还的记录列表
     */
    List<Map<String, Object>> selectUserBorrowCounts(@Param("count") int count);

    /**
     * 查询逾期用户（按逾期次数降序排列）
     * @return 逾期用户统计列表
     */
    List<Map<String, Object>> selectOverdueUsers();

    /**
     * 更新记录的逾期状态
     * @param recordId 记录ID
     * @param isLate 是否逾期
     * @return 更新结果
     */

}