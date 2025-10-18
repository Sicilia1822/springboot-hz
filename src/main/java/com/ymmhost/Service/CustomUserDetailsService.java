package com.ymmhost.Service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 配置用户：用户名test，密码123456
        if ("test".equals(username)) {
            return User.withUsername("test")
                    .password("$2a$10$VRoJAskqZLlF3cHh/NMQy.o9W.Fmvl.lwFAgWH5CijTTFDKRf35OK")
                    .roles("USER")
                    .build();
        } else {
            throw new UsernameNotFoundException("用户不存在");
        }
    }
}