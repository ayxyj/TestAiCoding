package com.webank.rrs.service.impl;

import com.webank.rrs.common.exception.BusinessException;
import com.webank.rrs.model.dto.UserDTO;
import com.webank.rrs.model.vo.UserVO;
import com.webank.rrs.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserServiceImpl implements UserService {

    private static final AtomicLong ID_GENERATOR = new AtomicLong(1);
    private final Map<Long, UserVO> userStorage = new ConcurrentHashMap<>();

    @Override
    public UserVO createUser(UserDTO userDTO) {
        if (userDTO == null) {
            throw new BusinessException("User data cannot be null");
        }

        UserVO userVO = new UserVO();
        userVO.setId(ID_GENERATOR.getAndIncrement());
        userVO.setUsername(userDTO.getUsername());
        userVO.setEmail(userDTO.getEmail());
        userVO.setCreateTime(LocalDateTime.now());

        userStorage.put(userVO.getId(), userVO);
        return userVO;
    }

    @Override
    public UserVO getUserById(Long id) {
        if (id == null) {
            throw new BusinessException("User id cannot be null");
        }

        UserVO userVO = userStorage.get(id);
        if (userVO == null) {
            throw new BusinessException("User not found");
        }
        return userVO;
    }

    @Override
    public List<UserVO> getAllUsers() {
        return new ArrayList<>(userStorage.values());
    }
}
