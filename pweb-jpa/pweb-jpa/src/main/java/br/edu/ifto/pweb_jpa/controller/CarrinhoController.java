package br.edu.ifto.pweb_jpa.controller;

import br.edu.ifto.pweb_jpa.model.entity.*;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.Pessoa;
import br.edu.ifto.pweb_jpa.model.repository.*;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Controller
@RequestMapping("/carrinho")
@SessionAttributes("carrinho")
public class CarrinhoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @ModelAttribute("carrinho")
    public Carrinho initCarrinho(){
        return new Carrinho();
    }

    //exibir carrinho
    @GetMapping
    public String verCarrinho(@ModelAttribute("carrinho") Carrinho carrinho, Model model){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioRepository.usuario(auth.getName());
        Pessoa pessoa = usuario.getPessoa();

        if (pessoa == null){
            model.addAttribute("enderecos", List.of());
            model.addAttribute("carrinho", carrinho);
            model.addAttribute("pessoas", pessoaRepository.pessoas());
            return "carrinho/carrinho";
        }
        model.addAttribute("enderecos", enderecoRepository.listarPorPessoa(pessoa.getId()));
        model.addAttribute("carrinho", carrinho);
        model.addAttribute("pessoas", pessoaRepository.pessoas());
        return "carrinho/carrinho";
    }

    //adiciona produto ao carrinho
    @PostMapping("/adicionar")
    public String adicionar(@RequestParam Long produtoId,
                            @RequestParam BigDecimal quantidade,
                            @ModelAttribute("carrinho") Carrinho carrinho,
                            HttpSession session){

        if (carrinho == null){
            carrinho = new Carrinho();
            session.setAttribute("carrinho", carrinho);
        }

        Produto produto = produtoRepository.produto(produtoId);
        Item item = new Item();
        item.setProduto(produto);
        item.setQuantidade(quantidade);
        carrinho.adicionarItem(item);
        return "redirect:/produto/listProduto";
    }

    //remover item do carrinho
    @GetMapping("/remover/{produtoId}")
    public String remover(@PathVariable Long produtoId,
                          @ModelAttribute("carrinho") Carrinho carrinho){
        carrinho.removerItem(produtoId);
        return "redirect:/carrinho";
    }


    @PostMapping("/incrementar")
    public String incrementar(@RequestParam Long produtoId, @ModelAttribute("carrinho") Carrinho carrinho){
        carrinho.incrementar(produtoId);
        return "redirect:/carrinho";
    }

    @PostMapping("/decrementar")
    public String decrementar(@RequestParam Long produtoId, @ModelAttribute("carrinho") Carrinho carrinho){
        carrinho.decrementar(produtoId);
        return "redirect:/carrinho";
    }

    @PostMapping("/finalizar")
    public String finalizar(@RequestParam(required = false) Long clienteId,
                            @RequestParam(required = false) Long enderecoId,
                            @RequestParam FormaPagamento formaPagamento,
                            @ModelAttribute("carrinho") Carrinho carrinho,
                            SessionStatus sessionStatus){

        // valida se o carrinho está vazio
        if (carrinho == null || carrinho.getItens().isEmpty()){
            return "redirect:/carrinho";
        }

        // pega o usuário logado
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioRepository.usuario(auth.getName());

        Venda venda = new Venda();
        venda.setData(LocalDateTime.now());
        venda.setFormaPagamento(formaPagamento);

        // ADMIN seleciona cliente, USER usa a própria pessoa
        if (clienteId != null){
            venda.setCliente(pessoaRepository.pessoa(clienteId));
        } else {
            venda.setCliente(usuario.getPessoa());
        }

        if (enderecoId != null){
            venda.setEnderecoEntrega(enderecoRepository.endereco(enderecoId));
        }

        for (Item item : carrinho.getItens()){
            item.setVenda(venda);
            venda.getItens().add(item);
        }

        vendaRepository.salvar(venda);
        sessionStatus.setComplete();
        return "redirect:/venda/minhaCompra/" + venda.getId();
    }
}