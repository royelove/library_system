package org.csu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import javax.servlet.http.HttpSession;

@Controller
public class MainController {

    /**
     * 首页
     */
    @GetMapping("/")
    public String index(HttpSession session) {
        // 检查用户是否登录
        Object user = session.getAttribute("USER_SESSION");
        if (user == null) {
            return "redirect:/admin/login.jsp";
        }
        return "admin/main.jsp";
    }

    /**
     * 主页面
     */
    @GetMapping("/main")
    public String main(HttpSession session) {
        // 检查用户是否登录
        Object user = session.getAttribute("USER_SESSION");
        if (user == null) {
            return "redirect:/admin/login.jsp";
        }
        return "admin/main.jsp";
    }

    /**
     * 管理主页
     */
    @GetMapping("/admin/main")
    public String adminMain(HttpSession session) {
        // 检查用户是否登录
        Object user = session.getAttribute("USER_SESSION");
        if (user == null) {
            return "redirect:/admin/login.jsp";
        }
        return "admin/main.jsp";
    }
}