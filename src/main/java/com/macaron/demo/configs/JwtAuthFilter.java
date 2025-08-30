package com.macaron.demo.configs;


import com.macaron.demo.Models.User;
import com.macaron.demo.repositories.UserRepository;
import com.macaron.demo.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    @Autowired
    private JwtAuthFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;

    }

    @Override
    // 必須實作繼承類的抽象方法 = 過濾器執行的主要邏輯....
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // 從Http headers中獲取Authorization欄位-> bearer...
        String authHeader = request.getHeader("Authorization");
        // 檢查Authorization格式是法正確。過濾器的功能！
        if (authHeader == null || !authHeader.startsWith("Bearer")) {
            //
            filterChain.doFilter(request, response);
            return;

        }
        String jwtToken = authHeader.substring(7);
        String username = jwtService.getUsernameFromToken(jwtToken);


        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            // db裡面找到對應的username
            Optional<User> user = userRepository.findByUsername(username);
            //todo 驗證token是否過期或無效
            if (user.isPresent()) {
                //*** 若使用Spring Security (library)必須包含 授權 (Authorization)邏輯->「該用戶能做什麼？」***
                List<? extends GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(user.get().getRole()));   //這個是寫死的

                //該token並非jwt token，而是Spring Security內部使用的token(包含user & authorities)
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(user.get(), null, authorities);
                // 將 內部使用的token 投進 Spring Security 認證箱（SecurityContextHolder）
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);


            }

        }
        // if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        //   Optional<User> user = userRepository.findByUsername(username);

        // if (user.isPresent()) {
        //   UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken();
        //  SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        //  }
        //  }
        filterChain.doFilter(request, response);
    }




}



