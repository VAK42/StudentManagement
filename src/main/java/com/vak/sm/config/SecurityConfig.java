package com.vak.sm.config;
import com.vak.sm.model.AdminUser;
import com.vak.sm.repository.AdminUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
  private final AdminUserRepository adminUserRepository;
  public SecurityConfig(AdminUserRepository adminUserRepository) {
    this.adminUserRepository = adminUserRepository;
  }
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
  @Bean
  public UserDetailsService userDetailsService() {
    return username -> {
      AdminUser adminUser = adminUserRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User Not Found: " + username));
      return User.builder().username(adminUser.getUsername()).password(adminUser.getPassword()).roles(adminUser.getRole()).disabled(!adminUser.isEnabled()).build();
    };
  }
  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(auth -> auth.requestMatchers("/css/**", "/js/**", "/images/**", "/webjars/**").permitAll().requestMatchers("/login", "/error").permitAll().anyRequest().authenticated()).formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/dashboard", true).permitAll()).logout(logout -> logout.logoutRequestMatcher(request -> request.getServletPath().equals("/logout")).logoutSuccessUrl("/login?logout").invalidateHttpSession(true).deleteCookies("JSESSIONID").permitAll());
    return http.build();
  }
}