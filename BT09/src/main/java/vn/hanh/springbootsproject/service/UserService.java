package vn.hanh.springbootsproject.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import vn.hanh.springbootsproject.SpringbootsprojectApplication;

@Service
public record UserService (SpringbootsprojectApplication.UserInfoRepository repository, PasswordEncoder passwordEncoder)
{
    public String addUser(UserInfo user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        repository.save(user);
        return "User added successfully";
    }
}
