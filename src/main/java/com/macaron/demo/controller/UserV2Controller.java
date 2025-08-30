package com.macaron.demo.controller;

import com.macaron.demo.Models.User;
import com.macaron.demo.repositories.UserRepository;
import com.macaron.demo.requests.CreateUserRequest;
import com.macaron.demo.requests.UpdateUserRequest;
import com.macaron.demo.responses.CreateUserResponse;
import com.macaron.demo.responses.GetUserResponse;
import com.macaron.demo.responses.UpdateUserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v2/users")
@CrossOrigin("*")
public class UserV2Controller {

    private final UserRepository userRepository;

    @Autowired
    public UserV2Controller(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<GetUserResponse>> GetAllUsers(){
        List<User> users = userRepository.findAll();
        return ResponseEntity.ok(users.stream().map(GetUserResponse :: new).toList());
    }

    @PostMapping
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody CreateUserRequest request) {
     // 1. 將 request 轉換成 User Entity
     User user = new User();
     user.setUsername(request.getUsername());
     user.setEmail(request.getEmail());
     // 2. 存進資料庫
     User savedUser = userRepository.save(user);

     // 3. 回傳 response DTO
     CreateUserResponse response = new CreateUserResponse(savedUser.getUsername());
     //GetUserResponse response = new GetUserResponse(savedUser);
     return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<GetUserResponse>> searchUser(@RequestParam String keyword) {
        // 1. 直接抓所有使用者
        List<User> users = userRepository.findAll();

        // 2. 用 Stream 過濾 username 包含 keyword（忽略大小寫）
        List<GetUserResponse> responses = users.stream()
                .filter(user -> user.getUsername().toLowerCase().contains(keyword.toLowerCase()))
                .map(GetUserResponse::new) // 需有 User 建構子
                .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetUserResponse> getUserById(@PathVariable int id){
        Optional<User> user = userRepository.findById(id);

        if (user.isPresent()){
            System.out.println(user.get());
        }  else{
            System.out.println("value is empty");
        }
        GetUserResponse response = new GetUserResponse(user.get());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
// 只能更新 username
    public ResponseEntity<UpdateUserResponse> updateUserById(@PathVariable int id,
                                                          @RequestBody UpdateUserRequest request) {
        Optional<User> user = userRepository.findById(id);

        // find user
        if (user.isPresent()) {

            // confirm user found
            User updatedUser = user.get();
            System.out.println("Before Update:" + updatedUser);
            // update data + in corresponding user
            updatedUser.setUsername(request.getUsername());
            System.out.println("Before Save:" + updatedUser);
            updatedUser = userRepository.save(updatedUser);
            UpdateUserResponse response = new UpdateUserResponse(updatedUser.getUsername());
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

       // User updateUser = user.get();
        //updateUser.setUsername(request.getUsername());
       // User savedUser = userRepository.save(updateUser);
       // GetUserResponse response = new GetUserResponse(savedUser);
        //return ResponseEntity.ok(response);
        // 1. 先查詢使用者是否存在
    //@DeleteMapping("/{id}")
    //public ResponseEntity<Void> deleteUsersById(@PathVariable int id) {
    //    Optional<User> user = userRepository.findById(id);
    //    if (user.isPresent()){
    //        userRepository.delete(user.get());
    //        return ResponseEntity.noContent().build();
    //    }else{
    //        return ResponseEntity.notFound().build();
    //    }
   // }

    @DeleteMapping("/{id}")
    @Operation(summary = "刪除使用者", description = "操作者角色必須擁有ADMIN權限",security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<Void> deleteUsersById(@PathVariable int id) {
        Optional<User> user = userRepository.findById(id);
        if(user.isPresent()){
            userRepository.delete(user.get());
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }






}
