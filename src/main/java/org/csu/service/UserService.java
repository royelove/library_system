package org.csu.service;

import org.csu.dto.UserRegisterDTO;
import org.csu.pojo.User;

import java.util.List;

/**
 * 用户的业务逻辑处理层，负责用户相关的业务逻辑的处理
 * @author group12
 * @data 2025.11.15
 */
public interface UserService {
    /**
     * 用户注册
     * @param registerDTO 注册信息
     * @return 注册结果
     */
    String register(UserRegisterDTO registerDTO);

    /**
     * 检查邮箱是否存在
     * @param email 邮箱
     * @return 是否存在
     */
    boolean isEmailExists(String email);

    /**
     * MD5加密密码
     * @param password 密码
     * @return 加密后的密码
     */
    String md5Encrypt(String password);

    /**
     * 用户登录（旧版）
     * @param user 用户对象
     * @return 登录结果
     */
    String login(User user);

    /**
     * 用户注销
     * @param user 用户对象
     * @return 注销结果
     */
    String logout(User user);

    /**
     * 使用邮箱和密码登录（新版）
     * @param userEmail 用户邮箱
     * @param password 密码
     * @return 用户信息
     */
    User login(String userEmail, String password);

    /**
     * 验证用户
     * @param userEmail 用户邮箱
     * @param password 密码
     * @return 验证结果
     */
    boolean validateUser(String userEmail, String password);

    /**
     * 根据邮箱获取用户
     * @param userEmail 用户邮箱
     * @return 用户信息
     */
    User getUserByEmail(String userEmail);

    /**
     * 验证密码
     * @param inputPassword 输入的密码
     * @param user 用户信息
     * @return 密码是否正确
     */
    boolean verifyPassword(String inputPassword, User user);

    /**
     * 获取所有用户
     * @return 用户列表
     */
    List<User> getAllUsers();

    /**
     * 更新用户角色
     * @param userId 用户ID
     * @param role 角色
     * @return 操作结果
     */
    String updateUserRole(Integer userId, String role);

    /**
     * 删除用户
     * @param userId 用户ID
     * @return 操作结果
     */
    String deleteUser(Integer userId);

    /**
     * 检查用户是否有借阅记录
     * @param userId 用户ID
     * @return 是否有借阅记录
     */
    boolean hasBorrowRecords(Integer userId);
}