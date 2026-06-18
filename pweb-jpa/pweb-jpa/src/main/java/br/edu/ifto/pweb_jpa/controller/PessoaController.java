package br.edu.ifto.pweb_jpa.controller;

import br.edu.ifto.pweb_jpa.model.entity.pessoa.PessoaFisica;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.PessoaJuridica;
import br.edu.ifto.pweb_jpa.model.repository.PessoaRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;

@Transactional
@Controller
@RequestMapping("/pessoa")
public class PessoaController {
    @Autowired
    private PessoaRepository pessoaRepository;

    //listagem
    @GetMapping("/listPessoa")
    public String listaPessoa(Model model){
        model.addAttribute("pessoas", pessoaRepository.pessoas());
        return "pessoa/listPessoa";
    }

    //filtra por nome
    @GetMapping("/filtroNome")
    public String filtroNome(@RequestParam String nome, Model model){
        model.addAttribute("pessoas", pessoaRepository.pessoaPorNome(nome));
        return "pessoa/listPessoa";
    }

    //detalhes
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model){
        model.addAttribute("pessoa", pessoaRepository.pessoa(id));
        model.addAttribute("vendas", pessoaRepository.vendasPorCliente(id, null));
        return "pessoa/detalhePessoa";
    }

    //detalhes com filtro por data
    @GetMapping("/{id}/filtro")
    public String detailData(@PathVariable Long id, @RequestParam(required = false) LocalDate date, Model model){
        model.addAttribute("pessoa", pessoaRepository.pessoa(id));
        model.addAttribute("vendas", pessoaRepository.vendasPorCliente(id, date));
        return "pessoa/detalhePessoa";
    }

    //formulario de pessoa Fisíca
    @GetMapping("/formPessoaFisica")
    public String formPessoaFisica(Model model){
        model.addAttribute("pessoaFisica", new PessoaFisica());
        return  "pessoa/cadastroPessoaFisica";
    }

    //salvar pessoa fisica
    @PostMapping("/savePessoaFisica")
    public String save(@Valid @ModelAttribute PessoaFisica pessoaFisica, BindingResult result){
        if(result.hasErrors()){
            return "pessoa/cadastroPessoaFisica";
        }
        pessoaRepository.save(pessoaFisica);
        return "redirect:/pessoa/listPessoa";
    }

    //deletar
    @GetMapping("/delete/{id}")
    public String removeFuncionario(@PathVariable("id") Long id){
        pessoaRepository.delete(id);
        return "redirect:/pessoa/listPessoa";
    }

    //formulario de pessoa juridica
    @GetMapping("/formPessoaJuridica")
    public String formPessoaJuridica(Model model){
        model.addAttribute("pessoaJuridica", new PessoaJuridica());
        return  "pessoa/cadastroPessoaJuridica";
    }

    //salvar pessoa juridica
    @PostMapping("/savePessoaJuridica")
    public String save(@Valid @ModelAttribute PessoaJuridica pessoaJuridica, BindingResult result){
        if(result.hasErrors()){
            return "pessoa/cadastroPessoaJuridica";
        }
        pessoaRepository.save(pessoaJuridica);
        return "redirect:/pessoa/listPessoa";
    }
}