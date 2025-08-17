package com.ecommerce.Controller;

import com.ecommerce.DTO.UserDTO;
import com.ecommerce.Service.UserService;
import com.ecommerce.respone.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody UserDTO userDTO){
        String token=userService.Login(userDTO);
        return ResponseEntity.ok(new ApiResponse("Success" ,token));
    }
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody UserDTO userDTO){
        userService.Register(userDTO);
        return ResponseEntity.ok(new ApiResponse("success",userDTO.getUsername()));
    }



}
