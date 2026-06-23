package org.csu.mapper;

import org.csu.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface UserMapper {
    int insert(User user);
    User selectByEmail(String email);
    User selectByEmailAndPassword(@Param("email") String email, @Param("password") String password);
    int update(User user);
    User selectById(Integer userId);
    int countByEmail(String email);

    /**
     * 获取所有用户
     * @return 用户列表
     */
    List<User> selectAllUsers();

    /**
     * 更新用户角色
     * @param userId 用户ID
     * @param role 角色
     * @return 更新结果
     */
    int updateUserRole(@Param("userId") Integer userId, @Param("role") String role);

    /**
     * 删除用户
     * @param userId 用户ID
     * @return 删除结果
     */
    int delete(@Param("userId") Integer userId);
}