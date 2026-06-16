package bd.edu.seu.fmp.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
public class SecurityConfiguration {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http.authorizeHttpRequests(requests->requests.
                        requestMatchers( "/acss/**","/css/**","/images/**","/js/**","/libs/**","/scss/**").permitAll()
                        .requestMatchers("/login","/registration","/signin","/signup").permitAll()
                       .requestMatchers("/dashboard").hasRole("ADMIN")
                        .requestMatchers("/agent-**", "/agent/**").hasRole("AGENT")
                        .requestMatchers("/user-**","/user/**").hasRole("USER")
                        .anyRequest()
                        .authenticated()
                )
                .formLogin(form->form
                        .loginPage("/login")
                        .usernameParameter("number")
                        .passwordParameter("password")
                        .failureUrl("/login?error=true")
                                .successHandler(new CustomAuthenticationSuccessHandler())
                        //.defaultSuccessUrl("/",true)

                )
                .logout(config->config
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout","Get"))
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()

                ).build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception{
        return configuration.getAuthenticationManager();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }




}
