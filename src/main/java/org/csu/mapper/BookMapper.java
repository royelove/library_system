package org.csu.mapper;

import org.csu.pojo.Book;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BookMapper {
    int insert(Book book);
    int update(Book book);
    int delete(int bookId);
    Book selectById(int bookId);

    // 新书推荐查询
    List<Book> selectNewBooks(@Param("count") int count);

    // 条件查询
    List<Book> selectByCondition(Book book);

    // 新增的借阅相关方法
    int updateBorrowInfo(@Param("bookId") int bookId,
                         @Param("userId") int userId,
                         @Param("borrowTime") String borrowTime,
                         @Param("returnTime") String returnTime);

    int updateBookStatus(@Param("bookId") int bookId, @Param("status") String status);

    // 根据用户ID查询借阅中的图书
    List<Book> selectBorrowingBooksByUser(@Param("userId") int userId);

    // 清空借阅信息
    int clearBorrowInfo(@Param("bookId") int bookId);
    /**
     * 查询借阅中的图书
     * @param book 查询条件
     * @return 借阅中的图书列表
     */
    List<Book> selectBorrowingBooks(Book book);
    int countBorrowingBooks(Book book);

    // 获取热门图书（按借阅次数降序）
    List<Book> selectHotBooks(@Param("count") int count);
}