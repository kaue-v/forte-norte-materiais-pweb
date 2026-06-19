package br.edu.ifto.pweb_jpa.controller;

import br.edu.ifto.pweb_jpa.model.entity.Endereco;
import br.edu.ifto.pweb_jpa.model.entity.Usuario;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.Pessoa;
import br.edu.ifto.pweb_jpa.model.repository.EnderecoRepository;
import br.edu.ifto.pweb_jpa.model.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Transactional
public class EnderecoController {

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/endereco/form")
    public String form(Model model) {
        model.addAttribute("endereco", new Endereco());
        return "endereco/formEndereco";
    }

    @PostMapping("/endereco/save")
    public String save(Endereco endereco) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioRepository.usuario(auth.getName());

        Pessoa pessoa = usuario.getPessoa();
        endereco.setPessoa(pessoa);
        enderecoRepository.save(endereco);

        return "redirect:/endereco/list";


    }

    @GetMapping("/endereco/list")
    public String listar(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioRepository.usuario(auth.getName());

        Pessoa pessoa = usuario.getPessoa();

        model.addAttribute("enderecos", enderecoRepository.listarPorPessoa(pessoa.getId()));
        return "endereco/listaPorPessoa";
    }

    @GetMapping("/endereco/delete/{id}")
    public String deletaEndereco(@PathVariable("id") Long id) {
        enderecoRepository.delete(id);

        return "redirect:/endereco/list";
    }
}
