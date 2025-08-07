package com.learn.SpringSecDemo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration// We have to say to spring security that this file or class is configuration. Which means we are implementing our own setting rather than default spring security settings. To do our own configuration we have to create seperate package named with config and then in that package we have to create a new class such as SecurityConfig.
@EnableWebSecurity //This is used for to disable default spring security configurations. We are saying that go with this configuration instead of default spring security configuration.
public class SecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JwtFilter jwtFilter;

    //By using the @EnableWebSecurity and @bean annotation, we can access the browser without login into the spring security by providing username and password.
    //We have to create Bean for Security Filter Chain.
    @Bean //It is used to declare a method as a bean, indicating that the object returned by that method should be registered as a bean in the Spring IoC (Inversion of Control) container
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(customizer -> customizer.disable()); //Here we are disabling csrf token.
        http.authorizeHttpRequests(request -> request
                .requestMatchers("register","login")//Here we are saying that don't authenticate fro this request matchers known as register API, and login Api. We can skip this by entering the credentials when we are doing any mapping.
                .permitAll()
                .anyRequest().authenticated()); // By using this no one can get access to the page without authentication.
        //http.formLogin(Customizer.withDefaults());// Here we are enabling login form. This line will for browser but not Postman.
        http.httpBasic(Customizer.withDefaults());//This line will work for Postman for RestAPIs
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));// In the above we are disabling csrf because we want HTTP stateless without SessionId. This will work for Postman but not for web browser. To get access from the browser you need disable the formLogin as shown in above command lines.
        http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider provider= new DaoAuthenticationProvider(); //Here we are creating an object from the class of DaoAuthenticationProvider
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12)); //here we used BCrypt encoder because to hide the password or data in the database.
        provider.setUserDetailsService(userDetailsService);
        return provider;
    }

    //if we use AuthenticationManager, it means that you have to handle the security.

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
//    @Bean //@Bean will read the Spring container and the spring security will pick it from there.
//    public UserDetailsService userDetailsService(){
//
//        UserDetails user1= User
//                .withDefaultPasswordEncoder()
//                .username("kumar")
//                .password("1234")
//                .roles("USER")
//                .build();
//
//        return new InMemoryUserDetailsManager(user1);
//    }

}
