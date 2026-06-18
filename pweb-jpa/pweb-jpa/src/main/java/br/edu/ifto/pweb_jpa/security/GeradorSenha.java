package br.edu.ifto.pweb_jpa.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeradorSenha {

    public static void main(String[] args) {
        System.out.println("Senha admin: " + new BCryptPasswordEncoder().encode("admin"));
        System.out.println("Senha 123: " + new BCryptPasswordEncoder().encode("123"));
    }
}