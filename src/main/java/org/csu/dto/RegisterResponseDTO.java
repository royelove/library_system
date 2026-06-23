package org.csu.dto;

/**
 * 注册响应DTO
 */
public class RegisterResponseDTO {
    private boolean success;
    private String message;
    private Integer userId;

    // 构造方法
    public RegisterResponseDTO() {}

    public RegisterResponseDTO(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public RegisterResponseDTO(boolean success, String message, Integer userId) {
        this.success = success;
        this.message = message;
        this.userId = userId;
    }
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "RegisterResponseDTO{" +
                "success=" + success +
                ", message='" + message + '\'' +
                ", userId=" + userId +
                '}';
    }
}