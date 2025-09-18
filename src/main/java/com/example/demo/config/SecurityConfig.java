package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // 为了简化演示，禁用CSRF
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login").permitAll() // 允许登录接口匿名访问
                .anyRequest().authenticated() // 其他所有请求需要认证
            )
            .formLogin(form -> form
                .loginProcessingUrl("/login") // 登录接口路径
                .defaultSuccessUrl("/hello", true) // 登录成功后跳转的路径
            );
            
        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // 创建一个测试用户，用户名为test，密码为123456，拥有USER角色
        UserDetails user = User.builder()
            .username("test")
            .password("{noop}123456") // {noop}表示不加密存储密码
            .roles("USER")
            .build();
            
        return new InMemoryUserDetailsManager(user);
    }
}
