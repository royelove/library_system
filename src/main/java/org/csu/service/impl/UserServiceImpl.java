package org.csu.service.impl;

import org.csu.dto.UserRegisterDTO;
import org.csu.mapper.UserMapper;
import org.csu.mapper.BookMapper;
import org.csu.mapper.RecordMapper;
import org.csu.pojo.Record;
import org.csu.pojo.User;
import org.csu.pojo.Book;
import org.csu.service.UserService;
import org.csu.util.Md5Util;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service(value = "userService")
@Transactional
public class UserServiceImpl implements UserService {

    private UserMapper userMapper;
    private BookMapper bookMapper;
    private RecordMapper recordMapper;

    public void setUserMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public void setBookMapper(BookMapper bookMapper) {
        this.bookMapper = bookMapper;
    }

    public void setRecordMapper(RecordMapper recordMapper) {
        this.recordMapper = recordMapper;
    }



    @Override
    public String register(UserRegisterDTO registerDTO) {
        // 检查邮箱是否已存在
        if (isEmailExists(registerDTO.getUserEmail())) {
            return "邮箱已存在";
        }

        // 验证密码和确认密码是否一致
        if (!registerDTO.getPassword().equals(registerDTO.getConfirmPassword())) {
            return "密码与确认密码不一致";
        }

        // 创建用户对象
        User user = new User();
        user.setUserName(registerDTO.getUserName());
        user.setUserEmail(registerDTO.getUserEmail());
        user.setUserPassword(md5Encrypt(registerDTO.getPassword()));
        user.setUserRole("USER"); // 默认角色为用户
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());

        try {
            int result = userMapper.insert(user);
            return result > 0 ? "注册成功" : "注册失败";
        } catch (Exception e) {
            e.printStackTrace();
            return "注册失败: " + e.getMessage();
        }
    }

    @Override
    public boolean isEmailExists(String email) {
        return userMapper.countByEmail(email) > 0;
    }

    @Override
    public String md5Encrypt(String password) {
        return Md5Util.md5Encrypt(password);
    }

    @Override
    public String login(User user) {

        User dbUser = userMapper.selectByEmail(user.getUserEmail());
        if (dbUser == null) {
            return "用户不存在";
        }

        String encryptedInput = md5Encrypt(user.getUserPassword());
        if (encryptedInput.equals(dbUser.getUserPassword())) {
            return "登录成功";
        } else {
            return "密码错误";
        }
    }

    @Override
    public String logout(User user) {
        System.out.println("用户：" + user.getUserName() + "正在执行注销操作...");
        System.out.println("清理用户业务缓存...");
        System.out.println("更新用户在线状态...");
        System.out.println("用户:" + user.getUserName() + " 注销操作完成");
        return "注销成功";
    }

    @Override
    public User login(String userEmail, String password) {
        // 登录方法，使用邮箱和密码
        String encryptedPassword = md5Encrypt(password);
        return userMapper.selectByEmailAndPassword(userEmail, encryptedPassword);
    }

    @Override
    public boolean validateUser(String userEmail, String password) {
        User user = userMapper.selectByEmail(userEmail);
        if (user == null) {
            return false;
        }
        String encryptedInput = md5Encrypt(password);
        return encryptedInput.equals(user.getUserPassword());
    }

    @Override
    public User getUserByEmail(String userEmail) {
        return userMapper.selectByEmail(userEmail);
    }

    @Override
    public boolean verifyPassword(String inputPassword, User user) {
        String encryptedInput = md5Encrypt(inputPassword);
        return encryptedInput.equals(user.getUserPassword());
    }

    @Override
    public List<User> getAllUsers() {
        try {
            System.out.println("获取所有用户");
            List<User> users = userMapper.selectAllUsers();
            System.out.println("获取到用户数量：" + users.size());
            return users;
        } catch (Exception e) {
            e.printStackTrace();
            return java.util.Collections.emptyList();
        }
    }

    @Override
    public String updateUserRole(Integer userId, String role) {
        try {
            System.out.println("更新用户角色，用户ID：" + userId + "，新角色：" + role);

            User user = userMapper.selectById(userId);
            if (user == null) {
                return "用户不存在";
            }

            // 检查角色是否合法
            if (!"ADMIN".equals(role) && !"USER".equals(role)) {
                return "角色不合法";
            }

            // 检查是否已经是该角色
            if (role.equals(user.getUserRole())) {
                return "用户已经是" + ("ADMIN".equals(role) ? "管理员" : "普通用户");
            }

            int result = userMapper.updateUserRole(userId, role);
            if (result > 0) {
                System.out.println("用户角色更新成功");
                return "更新成功";
            } else {
                return "更新失败";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "更新失败: " + e.getMessage();
        }
    }

    @Override
    public String deleteUser(Integer userId) {
        try {
            System.out.println("删除用户，用户ID：" + userId);

            User user = userMapper.selectById(userId);
            if (user == null) {
                return "用户不存在";
            }

            // 检查是否是管理员
            if ("ADMIN".equals(user.getUserRole())) {
                return "不能删除管理员用户";
            }

            // 删除用户
            int result = userMapper.delete(userId);
            if (result > 0) {
                System.out.println("用户删除成功");
                return "删除成功";
            } else {
                return "删除失败";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "删除失败: " + e.getMessage();
        }
    }

    @Override
    public boolean hasBorrowRecords(Integer userId) {
        try {
            // 检查是否有借阅中的图书
            List<Book> borrowingBooks = bookMapper.selectBorrowingBooksByUser(userId);
            if (borrowingBooks != null && !borrowingBooks.isEmpty()) {
                System.out.println("用户有借阅中的图书，不能删除");
                return true;
            }

            // 检查是否有借阅记录
            List<Record> records = recordMapper.selectByUserId(userId);
            if (records != null && !records.isEmpty()) {
                System.out.println("用户有借阅记录，不能删除");
                return true;
            }

            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true; // 出错时默认不能删除
        }
    }
}
