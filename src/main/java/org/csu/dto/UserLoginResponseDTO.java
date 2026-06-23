package org.csu.dto;

/**
 * 用户登录响应DTO
 * 返回给前端的登录结果数据
 * @author group12
 */
public class UserLoginResponseDTO {
    private Integer userId;
    private String userName;
    private String userEmail;
    private String userRole;
    private String loginStatus;

    /**构造方法
     *
     */
    public UserLoginResponseDTO() {}

    public UserLoginResponseDTO(Integer userId, String userName, String userEmail,
                                String userRole, String loginStatus) {
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.userRole = userRole;
        this.loginStatus = loginStatus;
    }

    /**Getter和Setter
     *
     * @return
     */
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getUserRole() { return userRole; }
    public void setUserRole(String userRole) { this.userRole = userRole; }

    public String getLoginStatus() { return loginStatus; }
    public void setLoginStatus(String loginStatus) { this.loginStatus = loginStatus; }

    @Override
    public String toString() {
        return "UserLoginResponseDTO{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", userRole='" + userRole + '\'' +
                ", loginStatus='" + loginStatus + '\'' +
                '}';
    }
}