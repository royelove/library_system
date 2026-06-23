package org.csu.controller;

import org.csu.pojo.User;
import org.csu.pojo.Book;
import org.csu.pojo.BookQuery;
import org.csu.service.BookService;
import org.csu.util.PageUtil;
import org.csu.util.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 图书查询控制器
 * 处理前端发起的图书查询请求
 * @author group12
 */
@Component(value = "bookController")
@RequestMapping("/book")
public class BookController {
    private BookService bookService;
    public void setBookService(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * 首页新书推荐页面（处理main.jsp的iframe请求）
     */
    @GetMapping("/selectNewbooks")
    public String selectNewbooks(Model model, HttpServletRequest request) {
        try {
            // 获取最新图书，默认5本
            List<Book> newBooks = bookService.getNewBooks(5);

            // 模拟分页数据，因为JSP页面需要pageResult对象
            Map<String, Object> pageResult = new HashMap<>();
            pageResult.put("rows", newBooks);
            pageResult.put("total", newBooks.size());
            pageResult.put("pageNum", 1);
            pageResult.put("pageSize", 5);
            pageResult.put("pages", 1);
            pageResult.put("hasPreviousPage", false);
            pageResult.put("hasNextPage", false);

            model.addAttribute("pageResult", pageResult);

            // 记录访问日志
            System.out.println("新书推荐页面访问成功，返回" + newBooks.size() + "本新书");

            return "admin/books_new.jsp";
        } catch (Exception e) {
            e.printStackTrace();
            // 如果出错，返回一个空的页面
            Map<String, Object> pageResult = new HashMap<>();
            pageResult.put("rows", java.util.Collections.emptyList());
            pageResult.put("total", 0);
            pageResult.put("pageNum", 1);
            pageResult.put("pageSize", 10);
            pageResult.put("pages", 0);
            pageResult.put("hasPreviousPage", false);
            pageResult.put("hasNextPage", false);
            model.addAttribute("pageResult", pageResult);
            return "admin/books_new.jsp";
        }
    }
    /**
     * 图书查询页面（处理books.jsp的iframe请求）
     */
    @GetMapping("/search")
    public String searchBooks(@ModelAttribute BookQuery query,
                              @RequestParam(defaultValue = "1") int pageNum,
                              @RequestParam(defaultValue = "10") int pageSize,
                              Model model) {
        try {
            // 查询图书数据
            PageUtil.PageInfo<Book> pageInfo = bookService.searchBooks(query, pageNum, pageSize);

            Map<String, Object> pageResult = new HashMap<>();
            pageResult.put("rows", pageInfo.getList());
            pageResult.put("total", pageInfo.getTotal());
            pageResult.put("pageNum", pageInfo.getPageNum());
            pageResult.put("pageSize", pageInfo.getPageSize());
            pageResult.put("pages", pageInfo.getPages());
            pageResult.put("hasPreviousPage", pageInfo.isHasPreviousPage());
            pageResult.put("hasNextPage", pageInfo.isHasNextPage());

            model.addAttribute("pageResult", pageResult);
            model.addAttribute("pageNum", pageInfo.getPageNum());
            model.addAttribute("search", query);
            model.addAttribute("gourl", "/book/search");

            System.out.println("图书查询分页结果 - 总记录数：" + pageInfo.getTotal() +
                    "，当前页：" + pageInfo.getPageNum());

            return "admin/books.jsp";
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> pageResult = new HashMap<>();
            pageResult.put("rows", java.util.Collections.emptyList());
            pageResult.put("total", 0);
            pageResult.put("pageNum", pageNum);
            pageResult.put("pageSize", pageSize);
            pageResult.put("pages", 0);
            pageResult.put("hasPreviousPage", false);
            pageResult.put("hasNextPage", false);

            model.addAttribute("pageResult", pageResult);
            model.addAttribute("pageNum", pageNum);
            model.addAttribute("search", query);
            model.addAttribute("gourl", "/book/search");

            return "admin/books.jsp";
        }
    }
    /**
     * 处理图书查询表单提交
     */
    @PostMapping("/search")
    public String handleSearchBooks(@ModelAttribute BookQuery query,
                                    @RequestParam(defaultValue = "1") int pageNum,
                                    @RequestParam(defaultValue = "10") int pageSize,
                                    Model model) {
        return searchBooks(query, pageNum, pageSize, model);
    }
    /**
     * 当前借阅页面（处理book_borrowed.jsp的iframe请求）
     */
    @RequestMapping(value = "/searchBorrowed", method = {RequestMethod.GET, RequestMethod.POST})
    public String searchBorrowed(@ModelAttribute BookQuery query,
                                 @RequestParam(defaultValue = "1") int pageNum,
                                 @RequestParam(defaultValue = "10") int pageSize,
                                 HttpServletRequest request,
                                 Model model) {
        try {
            System.out.println("查询当前借阅，条件：" + query);
            // 从session中获取当前用户
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("USER_SESSION");

            PageUtil.PageInfo<Book> pageInfo;

            // 如果是普通用户，只查询该用户的借阅记录
            if (user != null && "USER".equals(user.getUserRole())) {
                System.out.println("普通用户查询当前借阅，用户ID：" + user.getUserId());
                List<Book> books = bookService.getBorrowingBooksByUser(user.getUserId());
                pageInfo = PageUtil.getPageInfo(books, pageNum, pageSize);
            } else {
                // 管理员可以查看所有借阅中的图书
                System.out.println("管理员查询当前借阅");
                pageInfo = bookService.searchBorrowedBooks(query, pageNum, pageSize);
            }

            System.out.println("查询到借阅中图书数量：" + pageInfo.getTotal());

            Map<String, Object> pageResult = new HashMap<>();
            pageResult.put("rows", pageInfo.getList());
            pageResult.put("total", pageInfo.getTotal());
            pageResult.put("pageNum", pageInfo.getPageNum());
            pageResult.put("pageSize", pageInfo.getPageSize());
            pageResult.put("pages", pageInfo.getPages());
            pageResult.put("hasPreviousPage", pageInfo.isHasPreviousPage());
            pageResult.put("hasNextPage", pageInfo.isHasNextPage());

            model.addAttribute("pageResult", pageResult);
            model.addAttribute("pageNum", pageInfo.getPageNum());
            model.addAttribute("search", query);
            model.addAttribute("gourl", "/book/searchBorrowed");

            return "admin/book_borrowed.jsp";
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Object> pageResult = new HashMap<>();
            pageResult.put("rows", Collections.emptyList());
            pageResult.put("total", 0);
            pageResult.put("pageNum", pageNum);
            pageResult.put("pageSize", pageSize);
            pageResult.put("pages", 0);
            pageResult.put("hasPreviousPage", false);
            pageResult.put("hasNextPage", false);

            model.addAttribute("pageResult", pageResult);
            model.addAttribute("pageNum", pageNum);
            model.addAttribute("search", query);
            model.addAttribute("gourl", "/book/searchBorrowed");

            return "admin/book_borrowed.jsp";
        }
    }

    /**
     * 添加图书
     * @param book 图书信息
     * @return 操作结果
     */
    @PostMapping("/add")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addBook(Book book) {
        return addBookForm(book);
    }

    /**
     * 添加图书（表单提交）
     */
    @PostMapping("/addBook")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addBookForm(Book book) {
        try {
            System.out.println("收到添加图书请求（表单），书名：" + book.getName());
            System.out.println("ISBN：" + book.getIsbn());
            System.out.println("作者：" + book.getAuthor());
            System.out.println("出版社：" + book.getPress());

            String result = bookService.addBook(book);
            if ("添加成功".equals(result)) {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error(result));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.error("添加图书失败: " + e.getMessage()));
        }
    }

    /**
     * 编辑图书
     */
    @PostMapping("/editBook")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> editBookForm(Book book) {
        try {
            System.out.println("收到编辑图书请求，图书ID：" + book.getId());
            String result = bookService.updateBook(book);
            if ("更新成功".equals(result)) {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error(result));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.error("更新图书失败: " + e.getMessage()));
        }
    }

    /**
     * 根据ID查询图书（用于编辑和借阅时回显数据）
     */
    @GetMapping("/findById")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> findBookById(Integer id) {
        try {
            Book book = bookService.getBookById(id);
            if (book != null) {
                return ResponseEntity.ok(ResponseUtil.success("获取图书成功", book));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error("图书不存在"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.error("获取图书失败: " + e.getMessage()));
        }
    }

    /**
     * 更新图书
     * @param book 图书信息
     * @return 操作结果
     */
    @PostMapping("/update")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateBook(@RequestBody Book book) {
        try {
            String result = bookService.updateBook(book);
            if ("更新成功".equals(result)) {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error(result));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("更新图书失败: " + e.getMessage()));
        }
    }

    /**
     * 删除图书
     * @param bookId 图书ID
     * @return 操作结果
     */
    @PostMapping("/delete/{bookId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteBook(@PathVariable int bookId) {
        try {
            String result = bookService.deleteBook(bookId);
            if ("删除成功".equals(result)) {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error(result));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("删除图书失败: " + e.getMessage()));
        }
    }

    /**
     * 根据ID获取图书
     * @param bookId 图书ID
     * @return 图书信息
     */
    @GetMapping("/{bookId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getBookById(@PathVariable int bookId) {
        try {
            Book book = bookService.getBookById(bookId);
            if (book != null) {
                return ResponseEntity.ok(ResponseUtil.success("获取图书成功", book));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error("图书不存在"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("获取图书失败: " + e.getMessage()));
        }
    }

    /**
     * 分页查询图书（JSON接口）
     * @param query 查询条件
     * @param page 页码
     * @param size 每页大小
     * @return 查询结果
     */
    @GetMapping("/search/json")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> searchBooksJson(
            @ModelAttribute BookQuery query,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            PageUtil.PageInfo<Book> books = bookService.searchBooks(query, page, size);
            return ResponseEntity.ok(ResponseUtil.success("查询成功", books));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("查询失败: " + e.getMessage()));
        }
    }

    /**
     * 多条件查询图书（JSON接口）
     * @param query 查询条件
     * @return 查询结果
     */
    @GetMapping("/search/condition")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> searchBooksByCondition(@ModelAttribute BookQuery query) {
        try {
            List<Book> books = bookService.searchBooksByCondition(query);
            return ResponseEntity.ok(ResponseUtil.success("查询成功", books));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("查询失败: " + e.getMessage()));
        }
    }

    /**
     * 获取图书推荐（JSON接口）
     */
    @GetMapping("/recommendations")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getBookRecommendations(
            @RequestParam(defaultValue = "5") int count) {

        try {
            List<Book> recommendedBooks = bookService.getNewBooks(count);

            Map<String, Object> response = ResponseUtil.success(
                    "获取推荐成功",
                    recommendedBooks
            );
            response.put("count", recommendedBooks.size());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> response = ResponseUtil.error(
                    "获取推荐失败: " + e.getMessage()
            );
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * 获取默认推荐的5本新书（JSON接口）
     */
    @GetMapping("/recommendations/default")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getDefaultRecommendations() {
        return getBookRecommendations(5);
    }

    /**
     * 借阅图书（处理表单提交）
     */
    @PostMapping("/borrowBook")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> borrowBookForm(HttpServletRequest request,
                                                              Integer id, String returnTime) {
        try {
            // 从session中获取当前用户
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("USER_SESSION");

            if (user == null) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("用户未登录"));
            }

            int userId = user.getUserId();

            System.out.println("借阅图书，图书ID：" + id + "，用户ID：" + userId + "，归还时间：" + returnTime);

            // 调用借阅服务
            String result = bookService.borrowBook(id, userId, returnTime);

            if ("借阅成功".equals(result)) {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error(result));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.error("借阅失败: " + e.getMessage()));
        }
    }

    /**
     * 借阅图书的业务方法
     */
    private String borrowBook(int bookId, int userId, String returnTime) {
        try {
            Book book = bookService.getBookById(bookId);
            if (book == null) {
                return "图书不存在";
            }

            if (!"0".equals(book.getStatus())) {
                return "图书当前不可借阅，状态为：" + book.getStatus();
            }
            book.setUserId(userId);
            book.setStatus("1"); // 借阅中
            book.setBorrowTime(new Date());
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date returnDate = sdf.parse(returnTime);
                book.setReturnTime(returnDate);
            } catch (Exception e) {
                book.setReturnTime(new Date());
            }
            String updateResult = bookService.updateBook(book);
            if (!"更新成功".equals(updateResult)) {
                return "更新图书状态失败";
            }

            return "借阅成功";
        } catch (Exception e) {
            e.printStackTrace();
            return "借阅失败: " + e.getMessage();
        }
    }

    /**
     * 归还图书（用户申请归还）
     */
    @GetMapping("/returnBook")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> returnBook(@RequestParam("id") Integer bookId) {
        try {
            System.out.println("用户申请归还图书，图书ID：" + bookId);
            String result = bookService.returnBook(bookId);
            System.out.println("归还申请结果：" + result);
            if ("归还申请已提交，请等待管理员确认".equals(result) || result.contains("归还申请")) {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            } else {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(ResponseUtil.error("归还申请失败: " + e.getMessage()));
        }
    }

    /**
     * 归还确认（管理员确认归还）
     */
    @GetMapping("/returnConfirm")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> returnConfirm(@RequestParam("id") Integer bookId) {
        try {
            System.out.println("管理员确认归还图书，图书ID：" + bookId);
            String result = bookService.returnConfirm(bookId);

            System.out.println("归还确认结果：" + result);

            if ("归还确认成功".equals(result) || result.contains("成功")) {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            } else {
                return ResponseEntity.ok(ResponseUtil.success(result, null));
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.ok(ResponseUtil.error("归还确认失败: " + e.getMessage()));
        }
    }
}