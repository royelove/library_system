package org.csu.service.impl;

import org.csu.mapper.RecordMapper;
import org.csu.pojo.Record;
import org.csu.query.RecordQuery;
import org.csu.service.RecordService;
import org.csu.util.PageUtil;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service(value = "recordService")
public class RecordServiceImpl implements RecordService {

    private RecordMapper recordMapper;

    public void setRecordMapper(RecordMapper recordMapper) {
        this.recordMapper = recordMapper;
    }

    @Override
    public int addRecord(Record record) {
        try {
            return recordMapper.insert(record);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public List<Record> searchRecordsByCondition(RecordQuery query) {
        try {
            List<Record> records = recordMapper.selectByCondition(query);

            for (Record record : records) {
                setCompatibilityFields(record);
            }

            return records;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public List<Record> getAllRecords() {
        try {
            List<Record> records = recordMapper.selectAll();

            System.out.println("RecordService: 查询到所有借阅记录数量：" + records.size());

            for (Record record : records) {
                setCompatibilityFields(record);
            }

            return records;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("RecordService: 获取所有记录异常：" + e.getMessage());
            return Collections.emptyList();
        }
    }

    @Override
    public List<Record> getBorrowHistoryByUser(int userId) {
        try {
            List<Record> records = recordMapper.selectByUserId(userId);

            System.out.println("RecordService: 查询用户" + userId + "的借阅历史数量：" + records.size());

            for (Record record : records) {
                setCompatibilityFields(record);
            }

            return records;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("RecordService: 获取用户借阅历史异常：" + e.getMessage());
            return Collections.emptyList();
        }
    }

    @Override
    public PageUtil.PageInfo<Record> searchRecords(RecordQuery query, int page, int size) {
        try {
            // 查询所有符合条件的记录
            List<Record> allRecords = recordMapper.selectByCondition(query);

            for (Record record : allRecords) {
                setCompatibilityFields(record);
            }

            PageUtil.PageInfo<Record> pageInfo = PageUtil.getPageInfo(allRecords, page, size);

            System.out.println("RecordService: 分页查询，总记录数：" + pageInfo.getTotal() +
                    "，当前页：" + pageInfo.getPageNum() +
                    "，每页大小：" + pageInfo.getPageSize());

            return pageInfo;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("RecordService: 分页查询异常：" + e.getMessage());
            return PageUtil.getPageInfo(Collections.emptyList(), page, size);
        }
    }

    @Override
    public Record getRecordById(Integer recordId) {
        try {
            Record record = recordMapper.selectById(recordId);
            if (record != null) {
                setCompatibilityFields(record);
            }
            return record;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 设置兼容JSP页面的字段
     */
    private void setCompatibilityFields(Record record) {
        if (record != null) {
            // 确保字段正确设置
            if (record.getRecordBookname() != null) {
                record.setBookname(record.getRecordBookname());
            }
            if (record.getRecordBookisbn() != null) {
                record.setBookisbn(record.getRecordBookisbn());
            }
            if (record.getRecordBorrower() != null) {
                record.setBorrower(record.getRecordBorrower());
            }
            if (record.getRecordBorrowtime() != null) {
                record.setBorrowTime(record.getRecordBorrowtime());
            }
            if (record.getRecordRemandtime() != null) {
                record.setRemandTime(record.getRecordRemandtime());
            }
        }
    }
}