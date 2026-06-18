package br.edu.ifto.pweb_jpa.controller;


import br.edu.ifto.pweb_jpa.model.entity.Usuario;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.PessoaFisica;
import br.edu.ifto.pweb_jpa.model.repository.PessoaRepository;
import br.edu.ifto.pweb_jpa.model.repository.RoleRepository;
import br.edu.ifto.pweb_jpa.model.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Transactional
public class CadastroController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/cadastro")
    public String formCadastro(Model model){
        model.addAttribute("usuario", new Usuario());
        return "cadastro";
    }

    @PostMapping("/cadastro/save")
    public String save(@ModelAttribute Usuario usuario,
                       @RequestParam String nome,
                       @RequestParam String email,
                       @RequestParam String telefone,
                       @RequestParam String cpf,
                       BindingResult result){

        // cria a PessoaFisica
        PessoaFisica pessoa = new PessoaFisica();
        pessoa.setNome(nome);
        pessoa.setEmail(email);
        pessoa.setTelefone(telefone);
        pessoa.setCpf(cpf);

        pessoaRepository.save(pessoa);

        // associa a pessoa ao usuario
        usuario.setPessoa(pessoa);

        // criptografa a senha
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));

        // associa a role USER
        usuario.getRoles().add(roleRepository.encontraPorNome("ROLE_USER"));

        usuarioRepository.save(usuario);
        return "redirect:/login";
    }
}