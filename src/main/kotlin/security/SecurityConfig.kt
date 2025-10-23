package security

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.core.userdetails.User
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.provisioning.InMemoryUserDetailsManager
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
class SecurityConfig {
    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()

    @Bean
    fun users(passwordEncoder: PasswordEncoder): InMemoryUserDetailsManager {
        val admin = User.withUsername("admin")
            .password(passwordEncoder.encode("adminpass"))
            .roles("ADMIN")
            .build()
        val user = User.withUsername("user")
            .password(passwordEncoder.encode("userpass"))
            .roles("USER")
            .build()
        return InMemoryUserDetailsManager(admin, user)
    }

    @Bean
    @Throws(Exception::class)
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain? {
        return http
            .csrf { it.disable() }
            .authorizeHttpRequests {auth ->
                auth
                    .requestMatchers("/admin/**").hasRole("ADMIN")
                    .requestMatchers("/user/**").authenticated()
                    .anyRequest().permitAll()
            }
            .formLogin { login ->
                login
                    .loginPage("/login")
                    .defaultSuccessUrl("/user/home", true)
            }
            .logout { logout ->
                logout
                    .logoutUrl("/logout")
                    .deleteCookies("JSESSIONID")
                    .invalidateHttpSession(true)
            }
            .build()


// Token example

/***
        http
            .csrf { it.disable() }
            .authorizeHttpRequests {
                securityConfig.permitSpecificEndpoints.forEach { entry ->
                    val httpMethod = HttpMethod.valueOf(entry.method.uppercase())
                    it.requestMatchers(httpMethod, entry.path).permitAll()
                }
                it.requestMatchers(*securityConfig.permitAllEndpoints.toTypedArray()).permitAll()
                    .anyRequest().authenticated()
            }
            .addFilterBefore(
                JwtAuthFilter(securityConfig, userService),
                UsernamePasswordAuthenticationFilter::class.java
            )
            .formLogin { it.disable() }
            .build()
***/
    }
}
