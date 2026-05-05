package com.examly.springapp.service;

import com.examly.springapp.entity.User;
import java.util.List;

public interface UserService {
    User registerUser(User user);
    List<User> getAllUser();
    User loginUser(User user);
}
