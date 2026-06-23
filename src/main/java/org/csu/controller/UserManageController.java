package org.csu.controller;

import org.csu.pojo.User;
import org.csu.service.UserService;
import org.csu.util.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component(value = "userManageController")
@RequestMapping("/user")
public class UserManageController {

    private UserService userService;
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户管理页面
     */
    @GetMapping("/manage")
    public String userManagePage(Model model, HttpServletRequest request) {
        try {
            // 检查权限
            HttpSession session = request.getSession();
            User currentUser = (User) session.getAttribute("USER_SESSION");

            if (currentUser == null || !"ADMIN".equals(currentUser.getUserRole())) {
                return "redirect:/admin/login.jsp";
            }

            // 获取所有用户
            List<User> users = userService.getAllUsers();

            Map<String, Object> pageResult = new HashMap<>();
            pageResult.put("rows", users);
            pageResult.put("total", users.size());
            pageResult.put("pageNum", 1);
            pageResult.put("pageSize", users.size());

            model.addAttribute("pageResult", pageResult);
            model.addAttribute("currentUser", currentUser);

            return "admin/user_manage.jsp";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/admin/login.jsp";
        }
    }

    /**
     * 更新用户角色
     */
    @PostMapping("/updateRole")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> updateUserRole(
            @RequestParam("userId") Integer userId,
            @RequestParam("role") String role,
            HttpServletRequest request) {

        try {
            // 检查权限
            HttpSession session = request.getSession();
            User currentUser = (User) session.getAttribute("USER_SESSION");

            if (currentUser == null || !"ADMIN".equals(currentUser.getUserRole())) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("没有权限"));
            }

            // 不能修改自己的角色
            if (currentUser.getUserId().equals(userId)) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("不能修改自己的角色"));
            }

            // 检查角色是否合法
            if (!"ADMIN".equals(role) && !"USER".equals(role)) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("角色不合法"));
            }

            String result = userService.updateUserRole(userId, role);

            if ("更新成功".equals(result)) {
                return ResponseEntity.ok(ResponseUtil.success("角色更新成功", null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error(result));
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.error("更新失败: " + e.getMessage()));
        }
    }

    /**
     * 删除用户
     */
    @PostMapping("/deleteUser")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> deleteUser(
            @RequestParam("userId") Integer userId,
            HttpServletRequest request) {

        try {
            // 检查权限
            HttpSession session = request.getSession();
            User currentUser = (User) session.getAttribute("USER_SESSION");

            if (currentUser == null || !"ADMIN".equals(currentUser.getUserRole())) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("没有权限"));
            }

            // 不能删除自己
            if (currentUser.getUserId().equals(userId)) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("不能删除自己"));
            }

            // 检查用户是否存在借阅记录
            boolean hasBorrowRecords = userService.hasBorrowRecords(userId);
            if (hasBorrowRecords) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("该用户有借阅记录，不能删除"));
            }

            String result = userService.deleteUser(userId);

            if ("删除成功".equals(result)) {
                return ResponseEntity.ok(ResponseUtil.success("用户删除成功", null));
            } else {
                return ResponseEntity.badRequest().body(ResponseUtil.error(result));
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.error("删除失败: " + e.getMessage()));
        }
    }

    /**
     * 获取所有用户（JSON接口）
     */
    @GetMapping("/all")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> getAllUsers(HttpServletRequest request) {
        try {
            // 检查权限
            HttpSession session = request.getSession();
            User currentUser = (User) session.getAttribute("USER_SESSION");

            if (currentUser == null || !"ADMIN".equals(currentUser.getUserRole())) {
                return ResponseEntity.badRequest().body(ResponseUtil.error("没有权限"));
            }

            List<User> users = userService.getAllUsers();
            return ResponseEntity.ok(ResponseUtil.success("查询成功", users));

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.error("查询失败: " + e.getMessage()));
        }
    }
}