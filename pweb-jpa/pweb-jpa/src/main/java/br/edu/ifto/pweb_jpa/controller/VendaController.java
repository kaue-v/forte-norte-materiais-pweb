package br.edu.ifto.pweb_jpa.controller;

import br.edu.ifto.pweb_jpa.model.repository.VendaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Transactional
@Controller
@RequestMapping("/venda")
public class VendaController {
    //faz a instância com o Repository
    @Autowired
    VendaRepository repository;

    //listagem
    @GetMapping("/list")
    public String lista(Model model){
        model.addAttribute("vendas", repository.vendas());
        return "venda/list";
    }

    //detalhes
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model){
        model.addAttribute("venda", repository.venda(id));
        return "venda/detail";
    }

    //filtra por data
    @GetMapping("/filtro")
    public String filtroData(@RequestParam LocalDate data, Model model){
        model.addAttribute("vendas", repository.vendasData(data));
        return "venda/list";
    }

    //filtra por nome e data
    @GetMapping("/filtroPorClienteEData")
    public String filtroPorClienteEData(@RequestParam String nome, Model model){
        model.addAttribute("vendas", repository.vendaPorDataeNome(nome));
        return "venda/list";
    }

    //ver a venda finalizada
    @GetMapping("/minhaCompra/{id}")
    public String minhaCompra(@PathVariable Long id, Model model){
        model.addAttribute("venda", repository.venda(id));
        return "venda/minhaCompra";
    }

    //cliente ver o própio histórico
    @GetMapping("/historico")
    public String meuHistorico(Authentication authentication, Model model){

        String loginDoUsuarioLogado = authentication.getName();

        model.addAttribute("vendas", repository.vendaPorUsuarioLogado(loginDoUsuarioLogado));

        return "venda/historico";
    }
}
