package br.edu.ifto.pweb_jpa.advice;

import br.edu.ifto.pweb_jpa.model.entity.Carrinho;
import br.edu.ifto.pweb_jpa.model.entity.Produto;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class CarrinhoAdvice {

    @ModelAttribute("carrinho")
    public Carrinho carrinho(HttpSession session){
        return (Carrinho) session.getAttribute("carrinho");
    };
}
