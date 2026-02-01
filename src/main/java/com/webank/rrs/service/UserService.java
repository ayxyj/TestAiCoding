package com.webank.rrs.service;

import com.webank.rrs.model.dto.UserDTO;
import com.webank.rrs.model.vo.UserVO;

import java.util.List;

public interface UserService {

    UserVO createUser(UserDTO userDTO);

    UserVO getUserById(Long id);

    List<UserVO> getAllUsers();
}
