package br.edu.ifto.pweb_jpa.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
    @Lazy
    private UsuarioDetailsConfig usuarioDetailsConfig;

    @Autowired
    public void configure(@Lazy AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(usuarioDetailsConfig)
                .passwordEncoder(new BCryptPasswordEncoder()); // instancia diretamente
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(customizer -> customizer
                        .requestMatchers("/").permitAll()
                        .requestMatchers("/login").permitAll()
                        .requestMatchers("/cadastro/**").permitAll()
                        .requestMatchers("/venda/minhaCompra/**", "/venda/historico").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/endereco/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/produto/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/carrinho/**").hasAnyRole("USER", "ADMIN")
                        .requestMatchers("/pessoa/delete/**", "/pessoa/form/**", "/pessoa/save/**").hasRole("ADMIN")
                        .requestMatchers("/produto/delete/**", "/produto/form/**", "/produto/save/**").hasRole("ADMIN")
                        .requestMatchers("/pessoa/**").hasRole("ADMIN")
                        .requestMatchers("/venda/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(customizer ->
                        customizer
                                .loginPage("/login")
                                .defaultSuccessUrl("/produto/listProduto", true)
                                .permitAll()
                )
                .httpBasic(withDefaults())
                .csrf(csrf -> csrf.disable())
                .logout(LogoutConfigurer::permitAll);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}