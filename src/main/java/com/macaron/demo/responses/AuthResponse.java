package com.macaron.demo.responses;

public class AuthResponse {
    private String token;      // JWT 或 session token
    //private String username;   // 登入使用者名稱
    //private String role;       // 權限角色
    //private String message;    // 顯示用訊息（登入成功、登入失敗原因等）


    public AuthResponse(String token) {
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
}
