package com.macaron.demo.controller;

import com.macaron.demo.Models.User;
import com.macaron.demo.requests.UpdateUserRequest;
import com.macaron.demo.responses.GetUserResponse;
import com.macaron.demo.responses.UpdateUserResponse;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import com.macaron.demo.requests.CreateUserRequest;
import com.macaron.demo.responses.CreateUserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@CrossOrigin("*")
public class UserV1Controller {
    // private final JdbcTemplate jdbcTemplate;

    // @Autowired
    //public UserV1Controller(JdbcTemplate jdbcTemplate){
    //   this.jdbcTemplate = jdbcTemplate;
    // }


    private final JdbcTemplate jdbcTemplate;

    @Autowired
    UserV1Controller(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostMapping
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody CreateUserRequest request) {
        String sql = "insert into users (username, email) values (?,?)";
        int rowsAffected = jdbcTemplate.update(sql, request.getUsername(), request.getEmail());
        if (rowsAffected > 0) {
            CreateUserResponse response = new CreateUserResponse(request.getUsername());
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping
    public ResponseEntity<List<GetUserResponse>> getAllUsers() {
        String sql = "SELECT * FROM users";
        List<User> users = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
        return ResponseEntity.ok(users.stream().map(GetUserResponse::new).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetUserResponse> getUserById(@PathVariable int id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        try {
            User user = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(User.class), id);
            return ResponseEntity.ok(new GetUserResponse(user));
        } catch (EmptyResultDataAccessException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateUserResponse> updateUserById(@PathVariable int id, @RequestBody UpdateUserRequest request) {
        String sql = "UPDATE users SET username = ? WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, request.getUsername(), id);
        if (rowsAffected > 0) {
            UpdateUserResponse response = new UpdateUserResponse(request.getUsername());
            return ResponseEntity.ok(response);
        }
        return ResponseEntity.notFound().build();
    }


    @GetMapping("/search")
    public ResponseEntity<List<GetUserResponse>> searchUser(@RequestParam String keyword) {
        // SQL: 模糊查詢 username
        String sql = "SELECT * FROM users WHERE username LIKE ?";   // select * from users
        // 使用 '%' 包住 keyword 以實現模糊查詢
        List<User> users = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(User.class),
                "%" + keyword + "%"   // no need
        );
        // 將查詢結果轉換為 GetUserResponse
        List<GetUserResponse> responses = users.stream()
               // .filter(user-> user.getUsername().toLowerCase().contains(keyword.toLowerCase())
                .map(GetUserResponse::new) // 需要有 User 的建構子
                .toList();
        return ResponseEntity.ok(responses);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUserById(@PathVariable int id) {
        String sql = "Delete FROM users WHERE id = ? ";
        int rowsAffected = jdbcTemplate.update(sql, id);
        if (rowsAffected > 0) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}


