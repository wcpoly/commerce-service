package com.macaron.demo.controller;


import com.macaron.demo.requests.LoginRequest;
import com.macaron.demo.requests.RegisterRequest;
import com.macaron.demo.responses.AuthResponse;
import com.macaron.demo.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jwt")
@CrossOrigin("*")
@Tag(name = "JWT驗證", description = "提供使用者登入註冊")
public class JwtAuthController {

    @Autowired
    private AuthService authService;

    @Operation(summary = "註冊用戶",description = "1.username不得重複。 <br />" +
            "2.密碼必須8個字元以上。 <br />" +
            "3.必須提供用戶角色，並以ROLE_開頭(ROLE_USER)。")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "操作成功"),
            @ApiResponse(responseCode = "401", description = "資料格式不正確"),
            @ApiResponse(responseCode = "403", description = "權限不符")
    })


    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        if (request.getPassword().length() < 8 || !request.getRole().startsWith("ROLE_")) {
            //401
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        //200
        return ResponseEntity.ok(authService.register(request));
    }

    @Operation(summary = "登入用戶",description = "返回token")
    @PostMapping("/auth")
    public ResponseEntity<AuthResponse> auth(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.auth(request));
    }

   // @PostMapping("/register")
   // public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request){
   //     return ResponseEntity.ok(authService.register(request));
   // }

   // @PostMapping("/auth")
   // public ResponseEntity<AuthResponse> register(@RequestBody LoginRequest request) {
   //     return ResponseEntity.ok(authService.auth(request));
   // }
}
