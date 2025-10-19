package com.shoppingCardBackend.service.user;

import com.shoppingCardBackend.dto.UserDto;
import com.shoppingCardBackend.model.User;
import com.shoppingCardBackend.request.CreateUserRequest;
import com.shoppingCardBackend.request.UserUpdateRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);
}
