package org.csu.service;

import org.csu.pojo.Book;
import org.csu.pojo.BookQuery;
import org.csu.util.PageUtil;

import java.util.List;

/**
 * 图书业务逻辑处理接口
 * 定义图书查询相关的业务方法
 * @author group12
 */
public interface BookService {
    /**
     * 添加图书
     * @param book 图书信息
     * @return 操作结果
     */
    String addBook(Book book);

    /**
     * 更新图书
     * @param book 图书信息
     * @return 操作结果
     */
    String updateBook(Book book);

    /**
     * 删除图书
     * @param bookId 图书ID
     * @return 操作结果
     */
    String deleteBook(int bookId);

    /**
     * 根据ID获取图书
     * @param bookId 图书ID
     * @return 图书信息
     */
    Book getBookById(int bookId);

    /**
     * 分页查询图书
     * @param query 查询条件
     * @param page 页码
     * @param size 每页大小
     * @return 分页结果
     */
    PageUtil.PageInfo<Book> searchBooks(BookQuery query, int page, int size);

    /**
     * 多条件组合查询
     * @param query 查询条件
     * @return 图书列表
     */
    List<Book> searchBooksByCondition(BookQuery query);

    /**
     * 获取推荐的新书列表
     * @param count 推荐数量
     * @return 新书列表
     */
    List<Book> getNewBooks(int count);

    /**
     * 获取默认推荐的5本新书
     * @return 新书列表
     */
    List<Book> getRecommendedBooks();

    /**
     * 借阅图书
     * @param bookId 图书ID
     * @param userId 用户ID
     * @param returnTime 归还时间
     * @return 操作结果
     */
    String borrowBook(int bookId, int userId, String returnTime);

    /**
     * 归还图书
     * @param bookId 图书ID
     * @return 操作结果
     */
    String returnBook(int bookId);

    /**
     * 归还确认
     * @param bookId 图书ID
     * @return 操作结果
     */
    String returnConfirm(int bookId);

    /**
     * 查询借阅中的图书（分页）
     * @param query 查询条件
     * @param page 页码
     * @param size 每页大小
     * @return 分页结果
     */
    PageUtil.PageInfo<Book> searchBorrowedBooks(BookQuery query, int page, int size);

    /**
     * 查询借阅中的图书（不分页）
     * @param query 查询条件
     * @return 借阅中的图书列表
     */
    List<Book> searchBorrowedBooks(BookQuery query);

    /**
     * 根据条件查询借阅中的图书
     * @param query 查询条件
     * @return 借阅中的图书列表
     */
    List<Book> searchBorrowedBooksByCondition(BookQuery query);

    /**
     * 根据用户ID查询借阅中的图书
     * @param userId 用户ID
     * @return 借阅中的图书列表
     */
    List<Book> getBorrowingBooksByUser(int userId);
}