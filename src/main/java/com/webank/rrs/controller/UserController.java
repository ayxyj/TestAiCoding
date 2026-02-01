package com.webank.rrs.controller;

import com.webank.rrs.model.dto.UserDTO;
import com.webank.rrs.model.vo.UserVO;
import com.webank.rrs.common.result.ApiResult;
import com.webank.rrs.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ApiResult<UserVO> createUser(@Valid @RequestBody UserDTO userDTO) {
        UserVO userVO = userService.createUser(userDTO);
        return ApiResult.success(userVO);
    }

    @GetMapping("/{id}")
    public ApiResult<UserVO> getUserById(@PathVariable Long id) {
        UserVO userVO = userService.getUserById(id);
        return ApiResult.success(userVO);
    }

    @GetMapping
    public ApiResult<List<UserVO>> getAllUsers() {
        List<UserVO> users = userService.getAllUsers();
        return ApiResult.success(users);
    }

    @GetMapping("/hello")
    public ApiResult<String> hello() {
        return ApiResult.success("Hello, Spring Boot 3.x!");
    }
}
