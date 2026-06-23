package org.csu.service.impl;

import org.csu.mapper.BookMapper;
import org.csu.mapper.RecordMapper;
import org.csu.mapper.UserMapper;
import org.csu.pojo.Book;
import org.csu.pojo.BookQuery;
import org.csu.pojo.Record;
import org.csu.pojo.User;
import org.csu.service.BookService;
import org.csu.util.PageUtil;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;

@Service(value = "bookService")
public class BookServiceImpl implements BookService {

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
    public List<Book> getNewBooks(int count) {
        try {
            System.out.println("获取最新" + count + "本图书");
            List<Book> books = bookMapper.selectNewBooks(count);

            for (Book book : books) {
                book.setName(book.getBookName());
                book.setAuthor(book.getBookAuthor());
                book.setPress(book.getBookPress());
                book.setIsbn(book.getBookIsbn());
                book.setStatus(book.getBookStatus());
                book.setPrice(book.getBookPrice());
                book.setPagination(book.getBookPagination());
                book.setId(book.getBookId());
            }
            return books;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public List<Book> getRecommendedBooks() {
        // 默认推荐5本新书
        return getNewBooks(5);
    }

    @Override
    public String addBook(Book book) {
        try {
            System.out.println("开始添加图书...");

            book.setBookUploadtime(new Date());

            if (book.getStatus() == null || book.getStatus().trim().isEmpty()) {
                book.setStatus("0");
            }
            book.setBookStatus(book.getStatus());

            book.setBookName(book.getName());
            book.setBookAuthor(book.getAuthor());
            book.setBookPress(book.getPress());
            book.setBookIsbn(book.getIsbn());

            // 处理价格，如果为空则设为0
            if (book.getPrice() == null) {
                book.setPrice(new BigDecimal("0.00"));
            }
            book.setBookPrice(book.getPrice());

            // 处理页数，如果为空则设为0
            if (book.getPagination() == null) {
                book.setPagination(0);
            }
            book.setBookPagination(book.getPagination());

            System.out.println("调用mapper插入数据...");
            int result = bookMapper.insert(book);
            System.out.println("插入结果：" + result);

            return result > 0 ? "添加成功" : "添加失败";
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("添加图书异常：" + e.getMessage());
            return "添加失败: " + e.getMessage();
        }
    }

    @Override
    public String updateBook(Book book) {
        try {

            book.setBookName(book.getName());
            book.setBookAuthor(book.getAuthor());
            book.setBookPress(book.getPress());
            book.setBookIsbn(book.getIsbn());
            book.setBookPrice(book.getPrice());
            book.setBookPagination(book.getPagination());
            book.setBookStatus(book.getStatus());

            int result = bookMapper.update(book);
            return result > 0 ? "更新成功" : "更新失败";
        } catch (Exception e) {
            e.printStackTrace();
            return "更新失败: " + e.getMessage();
        }
    }

    @Override
    public String deleteBook(int bookId) {
        try {
            int result = bookMapper.delete(bookId);
            return result > 0 ? "删除成功" : "删除失败";
        } catch (Exception e) {
            e.printStackTrace();
            return "删除失败: " + e.getMessage();
        }
    }

    @Override
    public Book getBookById(int bookId) {
        try {
            Book book = bookMapper.selectById(bookId);
            if (book != null) {

                book.setName(book.getBookName());
                book.setAuthor(book.getBookAuthor());
                book.setPress(book.getBookPress());
                book.setIsbn(book.getBookIsbn());
                book.setStatus(book.getBookStatus());
                book.setPrice(book.getBookPrice());
                book.setPagination(book.getBookPagination());
                book.setId(book.getBookId());
                book.setBorrowTime(book.getBookBorrowtime());
                book.setReturnTime(book.getBookReturntime());
            }
            return book;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public PageUtil.PageInfo<Book> searchBooks(BookQuery query, int page, int size) {
        try {

            List<Book> allBooks = searchBooksByCondition(query);

            PageUtil.PageInfo<Book> pageInfo = PageUtil.getPageInfo(allBooks, page, size);

            System.out.println("图书搜索分页结果 - 总记录数：" + pageInfo.getTotal() +
                    "，当前页：" + pageInfo.getPageNum() +
                    "，每页大小：" + pageInfo.getPageSize());

            return pageInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return PageUtil.getPageInfo(Collections.emptyList(), page, size);
        }
    }

    @Override
    public List<Book> searchBooksByCondition(BookQuery query) {
        try {
            // 将BookQuery转换为Book对象用于查询
            Book bookCondition = new Book();
            if (query != null) {
                bookCondition.setBookName(query.getBookName());
                bookCondition.setBookAuthor(query.getBookAuthor());
                bookCondition.setBookPress(query.getBookPress());
                bookCondition.setBookStatus(query.getBookStatus());
                bookCondition.setBookIsbn(query.getBookIsbn());
            }

            List<Book> books = bookMapper.selectByCondition(bookCondition);

            for (Book book : books) {
                setCompatibleFields(book);
            }

            return books;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public String borrowBook(int bookId, int userId, String returnTime) {
        try {
            System.out.println("开始借阅图书，图书ID：" + bookId + "，用户ID：" + userId);

            // 获取图书信息
            Book book = bookMapper.selectById(bookId);
            if (book == null) {
                return "图书不存在";
            }

            // 检查图书状态
            if (!"0".equals(book.getBookStatus())) {
                return "图书当前不可借阅，状态为：" + book.getBookStatus();
            }

            // 获取用户信息
            User user = userMapper.selectById(userId);
            if (user == null) {
                return "用户不存在";
            }

            // 更新借阅信息
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            sdf.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
            String borrowTime = sdf.format(new Date());
            String formattedReturnTime = returnTime + " 23:59:59";

            System.out.println("借阅时间：" + borrowTime + "，预计归还时间：" + formattedReturnTime);

            // 更新图书借阅信息
            int result = bookMapper.updateBorrowInfo(bookId, userId, borrowTime, formattedReturnTime);

            if (result > 0) {
                System.out.println("图书借阅成功，图书ID：" + bookId);

                try {
                    Record record = new Record();
                    record.setRecordBookname(book.getBookName());
                    record.setRecordBookisbn(book.getBookIsbn());
                    record.setRecordBorrower(user.getUserName());
                    record.setUserId(userId);
                    record.setBookId(bookId);
                    record.setRecordBorrowtime(sdf.parse(borrowTime));

                    record.setRecordBookname(book.getBookName());  // 确保设置了recordBookname
                    record.setRecordBookisbn(book.getBookIsbn());  // 确保设置了recordBookisbn
                    record.setRecordBorrower(user.getUserName());  // 确保设置了recordBorrower

                    System.out.println("创建借阅记录，书名：" + record.getRecordBookname() +
                            "，ISBN：" + record.getRecordBookisbn() +
                            "，借阅人：" + record.getRecordBorrower());

                    int recordResult = recordMapper.insert(record);
                    System.out.println("创建借阅记录结果：" + (recordResult > 0 ? "成功" : "失败"));

                    if (recordResult <= 0) {
                        System.out.println("警告：借阅记录插入失败！");
                    }
                } catch (Exception e) {
                    System.out.println("创建借阅记录异常：" + e.getMessage());
                    e.printStackTrace();
                }

                return "借阅成功";
            } else {
                return "借阅失败";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "借阅失败: " + e.getMessage();
        }
    }

    @Override
    public String returnBook(int bookId) {
        try {
            System.out.println("开始归还图书，图书ID：" + bookId);

            // 获取图书信息
            Book book = bookMapper.selectById(bookId);
            if (book == null) {
                return "图书不存在";
            }

            // 检查图书状态，只有借阅中的图书可以申请归还
            if (!"1".equals(book.getBookStatus())) {
                return "图书当前状态不可归还，状态为：" + book.getBookStatus();
            }

            // 将图书状态改为归还中(2)
            int result = bookMapper.updateBookStatus(bookId, "2");

            if (result > 0) {
                System.out.println("图书归还申请成功，图书ID：" + bookId);

                try {
                    // 更新借阅记录的归还时间
                    if (book.getUserId() != null) {
                        String remandTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
                        recordMapper.updateRemandTimeByBookId(bookId, remandTime);
                        System.out.println("更新借阅记录归还时间成功");
                    }
                } catch (Exception e) {
                    System.out.println("更新借阅记录失败：" + e.getMessage());
                }

                return "归还申请已提交，请等待管理员确认";
            } else {
                return "归还申请失败";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "归还申请失败: " + e.getMessage();
        }
    }

    @Override
    public String returnConfirm(int bookId) {
        try {
            System.out.println("开始归还确认，图书ID：" + bookId);

            // 获取图书信息
            Book book = bookMapper.selectById(bookId);
            if (book == null) {
                return "图书不存在";
            }

            // 检查图书状态，只有归还中的图书可以确认归还
            if (!"2".equals(book.getBookStatus())) {
                return "图书当前状态不可确认归还，状态为：" + book.getBookStatus();
            }

            // 获取用户信息
            User user = null;
            if (book.getUserId() != null) {
                user = userMapper.selectById(book.getUserId());
            }

            // 记录归还时间
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            sdf.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
            Date returnTime = new Date();
            String returnTimeStr = sdf.format(returnTime);

            // 更新借阅记录的归还时间
            if (book.getUserId() != null) {
                try {
                    // 查找该图书的借阅记录
                    List<Record> records = recordMapper.selectByBookAndUser(bookId, book.getUserId());
                    if (records != null && !records.isEmpty()) {
                        // 更新最后一条借阅记录
                        Record record = records.get(0);
                        record.setRecordRemandtime(returnTime);

                        // 判断是否逾期：实际归还时间是否晚于预计归还时间
                        if (book.getBookReturntime() != null && returnTime.after(book.getBookReturntime())) {
                            record.setIsLate(1); // 设置逾期状态
                            System.out.println("记录逾期归还，图书ID：" + bookId + "，用户ID：" + book.getUserId());
                        }

                        recordMapper.update(record);
                        System.out.println("更新借阅记录归还时间成功");
                    }
                } catch (Exception e) {
                    System.out.println("更新借阅记录失败：" + e.getMessage());
                }
            }

            // 清空借阅信息，并将状态改为可借阅(0)
            bookMapper.clearBorrowInfo(bookId);
            int result = bookMapper.updateBookStatus(bookId, "0");

            if (result > 0) {
                System.out.println("图书归还确认成功，图书ID：" + bookId);
                return "归还确认成功";
            } else {
                return "归还确认失败";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "归还确认失败: " + e.getMessage();
        }
    }

    @Override
    public PageUtil.PageInfo<Book> searchBorrowedBooks(BookQuery query, int page, int size) {
        try {

            List<Book> allBooks = searchBorrowedBooks(query);

            PageUtil.PageInfo<Book> pageInfo = PageUtil.getPageInfo(allBooks, page, size);

            System.out.println("当前借阅分页结果 - 总记录数：" + pageInfo.getTotal() +
                    "，当前页：" + pageInfo.getPageNum() +
                    "，每页大小：" + pageInfo.getPageSize());

            return pageInfo;
        } catch (Exception e) {
            e.printStackTrace();
            return PageUtil.getPageInfo(Collections.emptyList(), page, size);
        }
    }

    @Override
    public List<Book> searchBorrowedBooks(BookQuery query) {
        try {
            // 设置查询条件
            Book bookCondition = new Book();
            if (query != null) {
                bookCondition.setBookName(query.getBookName());
                bookCondition.setBookAuthor(query.getBookAuthor());
                bookCondition.setBookPress(query.getBookPress());
                bookCondition.setBookStatus("1,2"); // 借阅中或归还中
            }

            // 调用Mapper查询
            List<Book> books = bookMapper.selectBorrowingBooks(bookCondition);

            for (Book book : books) {
                setCompatibleFields(book);

                // 获取借阅人姓名
                if (book.getUserId() != null) {
                    User user = userMapper.selectById(book.getUserId());
                    if (user != null) {
                        book.setBorrower(user.getUserName());
                    } else {
                        book.setBorrower("用户" + book.getUserId());
                    }
                }
            }

            return books;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public List<Book> searchBorrowedBooksByCondition(BookQuery query) {
        try {
            // 设置查询状态为借阅中(1)或归还中(2)
            Book bookCondition = new Book();
            if (query != null) {
                bookCondition.setBookName(query.getBookName());
                bookCondition.setBookAuthor(query.getBookAuthor());
                bookCondition.setBookPress(query.getBookPress());
                bookCondition.setBookStatus("1,2");
            }

            List<Book> books = bookMapper.selectByCondition(bookCondition);

            for (Book book : books) {
                setCompatibleFields(book);

                // 获取借阅人姓名
                if (book.getUserId() != null) {
                    User user = userMapper.selectById(book.getUserId());
                    if (user != null) {
                        book.setBorrower(user.getUserName());
                    }
                }
            }

            return books;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public List<Book> getBorrowingBooksByUser(int userId) {
        try {
            List<Book> books = bookMapper.selectBorrowingBooksByUser(userId);

            for (Book book : books) {
                setCompatibleFields(book);
            }

            return books;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    private void setCompatibleFields(Book book) {
        try {
            book.setName(book.getBookName());
            book.setAuthor(book.getBookAuthor());
            book.setPress(book.getBookPress());
            book.setIsbn(book.getBookIsbn());
            book.setStatus(book.getBookStatus());
            book.setPrice(book.getBookPrice());
            book.setPagination(book.getBookPagination());
            book.setId(book.getBookId());
            book.setBorrowTime(book.getBookBorrowtime());
            book.setReturnTime(book.getBookReturntime());

            if (book.getUserId() != null) {
                User user = userMapper.selectById(book.getUserId());
                if (user != null) {
                    book.setBorrower(user.getUserName()); // 使用真实姓名
                } else {
                    book.setBorrower("用户" + book.getUserId());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            book.setBorrower("用户" + book.getUserId());
        }
    }
}