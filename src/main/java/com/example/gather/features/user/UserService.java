package com.example.gather.features.user;

import com.example.gather.model.Users;
import org.springframework.web.bind.annotation.RequestBody;

public interface UserService {
    Users register(@RequestBody Users user);
//    Users login(@RequestBody Users user);
    UserDto verify(Users user);
}
