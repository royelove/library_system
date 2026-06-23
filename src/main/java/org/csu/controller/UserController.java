package org.csu.controller;

import org.csu.dto.RegisterResponseDTO;
import org.csu.dto.UserLoginDTO;
import org.csu.dto.UserLoginResponseDTO;
import org.csu.dto.UserRegisterDTO;
import org.csu.pojo.User;
import org.csu.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {
    private UserService userService;
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户注册页面
     */
    @GetMapping("/register")
    public String registerPage() {
        return "admin/register.jsp";
    }

    /**
     * 用户注册处理（JSON API）
     */
    @PostMapping("/register")
    @ResponseBody
    public RegisterResponseDTO register(@RequestBody UserRegisterDTO registerDTO) {
        System.out.println("接收到注册请求: " + registerDTO);

        // 检查邮箱是否已存在
        if (userService.isEmailExists(registerDTO.getUserEmail())) {
            return new RegisterResponseDTO(false, "邮箱已存在");
        }

        // 验证密码和确认密码是否一致
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            return new RegisterResponseDTO(false, "密码与确认密码不一致");
        }

        // 调用服务层注册方法
        String result = userService.register(registerDTO);

        if ("注册成功".equals(result)) {
            // 注册成功后获取用户信息
            User user = userService.getUserByEmail(registerDTO.getUserEmail());
            return new RegisterResponseDTO(true, result, user != null ? user.getUserId() : null);
        } else {
            return new RegisterResponseDTO(false, result);
        }
    }

    /**
     * 用户登录页面
     */
    @GetMapping("/login")
    public String loginPage() {
        return "admin/login.jsp";
    }

    /**
     * 用户登录处理（form提交方式）
     */
    @PostMapping("/login")
    public String login(HttpServletRequest request, HttpSession session, Model model) {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        System.out.println("接收到form登录请求: " + email);

        User user = userService.login(email, password);

        if (user != null) {
            // 登录成功，将用户信息存入session
            session.setAttribute("USER_SESSION", user);
            session.setAttribute("currentUser", user);

            // 所有用户都跳转到main.jsp
            return "redirect:/admin/main.jsp";
        } else {
            model.addAttribute("msg", "用户名或密码错误");
            return "admin/login.jsp";
        }
    }

    /**
     * 用户登录（JSON API）
     */
    @PostMapping("/login-json")
    @ResponseBody
    public UserLoginResponseDTO loginJson(@RequestBody UserLoginDTO loginDTO, HttpSession session) {
        System.out.println("接收到JSON登录请求: " + loginDTO.getUserEmail());

        User user = userService.login(loginDTO.getUserEmail(), loginDTO.getPassword());

        if (user != null) {
            // 登录成功，将用户信息存入session
            session.setAttribute("USER_SESSION", user);
            session.setAttribute("currentUser", user);

            return new UserLoginResponseDTO(
                    user.getUserId(),
                    user.getUserName(),
                    loginDTO.getUserEmail(),
                    user.getUserRole(),
                    "登录成功"
            );
        } else {
            return new UserLoginResponseDTO(
                    null,
                    null,
                    loginDTO.getUserEmail(),
                    null,
                    "用户名或密码错误"
            );
        }
    }

    /**
     * 用户注销
     */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        User user = (User) session.getAttribute("USER_SESSION");
        if (user != null) {
            System.out.println("用户注销: " + user.getUserName());
        }
        session.invalidate();
        return "redirect:/admin/login.jsp";
    }

    /**
     * 获取当前登录用户信息
     */
    @GetMapping("/current")
    @ResponseBody
    public User getCurrentUser(HttpSession session) {
        return (User) session.getAttribute("USER_SESSION");
    }
}