package org.csu.dto;

/**
 * 用户登录请求DTO
 * 用于接收前端登录请求数据
 * @author group12
 */
public class UserLoginDTO {
    private String userEmail;
    private String password;

    /**构造方法
     *
     */
    public UserLoginDTO() {}

    public UserLoginDTO(String userEmail, String password) {
        this.userEmail = userEmail;
        this.password = password;
    }

    /**Getter和Setter
     * 
     * @return
     */
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "UserLoginDTO{" +
                "userEmail='" + userEmail + '\'' +
                '}';
    }
}