package org.csu.dto;

/**
 * 用户注册数据传输对象
 * @author group12
 */
public class UserRegisterDTO {
    private String userName;
    private String userEmail;
    private String password;
    private String confirmPassword;

    /**构造方法
     *
     */
    public UserRegisterDTO() {}

    public UserRegisterDTO(String userName, String userEmail, String password, String confirmPassword) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    /**Getter和Setter
     *
     * @return
     */
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getConfirmPassword() { return confirmPassword; }
    public void setConfirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; }

    @Override
    public String toString() {
        return "UserRegisterDTO{" +
                "userName='" + userName + '\'' +
                ", userEmail='" + userEmail + '\'' +
                '}';
    }
}