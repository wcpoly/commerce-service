package com.macaron.demo.services;

import com.macaron.demo.Models.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;



@Service
public class JwtService {

    private long EXPIRATION_TIME;  //毫秒

    public String generateToken(User user) {
        return Jwts.builder() ///buildToken(user);


    //private String buildToken(HashMap<Object, Object> extraClaims, User user) {
        //return Jwts.builder()
                //.setClaims(extraClaims)
                // 唯一的使用者名稱
                .setSubject(user.getUsername())
                // 發行時間
                .setIssuedAt(new Date(System.currentTimeMillis()))
                // 過期時間
                //.setExpiration(new Date(System.currentTimeMillis() + 8640000))
                .setExpiration(new Date(System.currentTimeMillis() + 1)) //馬上就過期
                // 對jwt進行簽名
                .signWith(getKey(), SignatureAlgorithm.HS256)//常用加密演算法    SHA256
                // 組合成字串aaa.aaa.aaa
                .compact(); //壓縮

    }

    private Key getKey() {
        byte[] keyByte = Decoders.BASE64.decode("dGlueXNhbWVoYW5kc29tZXlvdW5nY2FsbHJlY29yZGdpZnRpbnZlbnRlZHdpdGhvdXQ=");
        return Keys.hmacShaKeyFor(keyByte);

        //拿那堆密碼去簽名加密 HS256
    }

    public String getUsernameFromToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getKey()).build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();

    //private String extractClaims(String jwtToken, Object getSubject) {

      //  return getSubject.toString().toLowerCase().t
    }

}
