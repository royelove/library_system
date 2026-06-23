package org.csu.controller;

import org.csu.pojo.Record;
import org.csu.pojo.User;
import org.csu.query.RecordQuery;
import org.csu.service.RecordService;
import org.csu.service.StatisticsService;
import org.csu.util.ExcelExportUtil;
import org.csu.util.PageUtil;
import org.csu.util.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.io.PrintWriter;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;

/**
 * 借阅记录控制器
 * 处理借阅记录相关的HTTP请求
 * @author group12
 */
@Component(value = "recordController")
@RequestMapping("/record")
public class RecordController {

    private RecordService recordService;
    public void setRecordService(RecordService recordService) {
        this.recordService = recordService;
    }
    private StatisticsService statisticsService;
    public void setStatisticsService(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }
    private StatisticsService getStatisticsService() {
        return this.statisticsService;
    }

    /**
     * 借阅记录页面（处理record.jsp的iframe请求）
     * 统一使用手动分页
     */
    @RequestMapping(value = "/searchRecords", method = {RequestMethod.GET, RequestMethod.POST})
    public String searchRecords(@ModelAttribute RecordQuery query,
                                @RequestParam(defaultValue = "1") int pageNum,
                                @RequestParam(defaultValue = "10") int pageSize,
                                HttpServletRequest request,
                                Model model) {
        try {
            System.out.println("=== 开始查询借阅记录（手动分页） ===");
            System.out.println("页码：" + pageNum + "，每页大小：" + pageSize);
            System.out.println("查询条件 - 借阅人：" + query.getRecordBorrower() +
                    "，图书名称：" + query.getRecordBookname());

            // 从session中获取当前用户
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("USER_SESSION");

            if (user == null) {
                System.out.println("用户未登录，重定向到登录页面");
                return "redirect:/admin/login.jsp";
            }

            System.out.println("当前用户：" + user.getUserName());
            System.out.println("用户角色：" + user.getUserRole());

            // 根据用户角色设置查询条件
            if (user != null && "USER".equals(user.getUserRole())) {
                System.out.println("普通用户查询借阅记录，用户ID：" + user.getUserId() + "，用户名：" + user.getUserName());
                // 普通用户只能查看自己的记录
                query.setRecordBorrower(user.getUserName());
            } else {
                System.out.println("管理员查询借阅记录，使用传入的查询条件");
                // 管理员可以查看所有，使用传入的查询条件
            }

            // 使用service的分页方法
            PageUtil.PageInfo<Record> pageInfo = recordService.searchRecords(query, pageNum, pageSize);

            System.out.println("分页结果 - 总记录数：" + pageInfo.getTotal() +
                    "，总页数：" + pageInfo.getPages() +
                    "，当前页记录数：" + pageInfo.getList().size() +
                    "，当前页码：" + pageInfo.getPageNum());

            // 为分页准备数据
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
            model.addAttribute("gourl", "/record/searchRecords");

            // 打印调试信息
            if (pageInfo.getList() != null && !pageInfo.getList().isEmpty()) {
                System.out.println("当前页数据示例：");
                for (int i = 0; i < Math.min(3, pageInfo.getList().size()); i++) {
                    Record record = pageInfo.getList().get(i);
                    System.out.println("  记录" + (i+1) + ": ID=" + record.getRecordId() +
                            ", 图书=" + record.getRecordBookname() +
                            ", 借阅人=" + record.getRecordBorrower() +
                            ", 图书状态=" + record.getBookStatus());
                }
            } else {
                System.out.println("借阅记录列表为空");
            }

            System.out.println("=== 结束查询借阅记录 ===");

            return "admin/record.jsp";
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("查询借阅记录异常：" + e.getMessage());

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
            model.addAttribute("gourl", "/record/searchRecords");

            return "admin/record.jsp";
        }
    }

    /**
     * 获取用户的借阅历史（JSON接口）
     * @param userId 用户ID
     * @return 借阅记录列表
     */
    @GetMapping("/user/{userId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getBorrowHistoryByUser(@PathVariable int userId) {
        try {
            java.util.List<Record> records = recordService.getBorrowHistoryByUser(userId);
            return ResponseEntity.ok(ResponseUtil.success("查询成功", records));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("查询失败: " + e.getMessage()));
        }
    }

    /**
     * 多条件分页查询借阅记录（JSON接口）
     * @param query 查询条件
     * @param page 页码，从1开始
     * @param size 每页大小
     * @return 分页结果
     */
    @GetMapping("/search")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> searchRecordsJson(
            @ModelAttribute RecordQuery query,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            List<Record> allRecords = recordService.searchRecordsByCondition(query);
            PageUtil.PageInfo<Record> pageInfo = PageUtil.getPageInfo(allRecords, page, size);
            return ResponseEntity.ok(ResponseUtil.success("查询成功", pageInfo));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("查询失败: " + e.getMessage()));
        }
    }

    /**
     * 根据ID获取借阅记录详情（JSON接口）
     * @param recordId 记录ID
     * @return 借阅记录
     */
    @GetMapping("/{recordId}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getRecordById(@PathVariable Integer recordId) {
        try {
            Record record = recordService.getRecordById(recordId);
            if (record != null) {
                return ResponseEntity.ok(ResponseUtil.success("查询成功", record));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error("记录不存在"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("查询失败: " + e.getMessage()));
        }
    }

    /**
     * 新增借阅记录（JSON接口）
     * @param record 借阅记录信息
     * @return 操作结果
     */
    @PostMapping
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addRecord(@RequestBody Record record) {
        try {
            int result = recordService.addRecord(record);
            if (result > 0) {
                return ResponseEntity.ok(ResponseUtil.success("添加成功", null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error("添加失败"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ResponseUtil.error("添加失败: " + e.getMessage()));
        }
    }

    /**
     * 导出我的借阅记录（Excel格式）
     */
    @GetMapping("/exportMyRecords")
    public void exportMyRecords(HttpServletRequest request, HttpServletResponse response) {
        try {
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("USER_SESSION");

            if (user == null) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "用户未登录");
                return;
            }

            // 查询当前用户的借阅记录
            List<Record> records = recordService.getBorrowHistoryByUser(user.getUserId());

            // 导出Excel
            String fileName = "我的借阅记录_" + user.getUserName() + "_" +
                    new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date()) + ".xlsx";

            // URL编码文件名，避免中文乱码
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");

            ExcelExportUtil.exportRecordsToExcel(records, response, encodedFileName);

        } catch (Exception e) {
            e.printStackTrace();
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "导出失败：" + e.getMessage());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * 生成用户分析报告（Markdown格式）
     */
    @GetMapping("/generateUserAnalysisReport")
    public void generateUserAnalysisReport(HttpServletRequest request, HttpServletResponse response) {
        try {
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("USER_SESSION");

            // 检查权限，只有管理员可以访问
            if (user == null || !"ADMIN".equals(user.getUserRole())) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "没有权限访问此功能");
                return;
            }

            StatisticsService statisticsService = getStatisticsService();

            // 生成报告内容
            String reportContent = statisticsService.generateUserAnalysisReport();

            // 设置响应头
            String fileName = "用户分析报告_" + new SimpleDateFormat("yyyyMMdd_HHmmssSSS").format(new Date()) + ".md";
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");

            response.setContentType("text/markdown; charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment; filename=" + encodedFileName);
            response.setCharacterEncoding("UTF-8");

            // 写入响应
            PrintWriter writer = response.getWriter();
            writer.write(reportContent);
            writer.flush();

        } catch (Exception e) {
            e.printStackTrace();
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "生成报告失败：" + e.getMessage());
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}