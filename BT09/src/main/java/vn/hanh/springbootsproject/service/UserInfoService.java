package vn.hanh.springbootsproject.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import vn.hanh.springbootsproject.SpringbootsprojectApplication;
import vn.hanh.springbootsproject.config.UserInfoUserDetals;
import vn.hanh.springbootsproject.entity.UserInfo;

import java.util.Optional;

public class UserInfoService implements UserDetailsService {
    @Autowired
    SpringbootsprojectApplication.UserInfoRepository repository;
    public UserInfoService(SpringbootsprojectApplication.UserInfoRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserInfo> user = repository.findByName(username);
        return user.map(UserInfoUserDetals::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
            }
}
