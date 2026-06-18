package br.edu.ifto.pweb_jpa.controller;

import br.edu.ifto.pweb_jpa.model.entity.Produto;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.PessoaFisica;
import br.edu.ifto.pweb_jpa.model.repository.PessoaRepository;
import br.edu.ifto.pweb_jpa.model.repository.ProdutoRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Transactional
@Controller
@RequestMapping("/produto")
public class ProdutoController {
    @Autowired
    private ProdutoRepository produtoRepository;

    //listagem
    @GetMapping("/listProduto")
    public String listaProduto(Model model){
        model.addAttribute("produtos", produtoRepository.produtos());
        return "produto/listProduto";
    }

    //filtra por nome
    @GetMapping("/filtroNomeProduto")
    public String filtroNomeProduto(@RequestParam String descricao, Model model){
        model.addAttribute("produtos", produtoRepository.produtoPorNome(descricao));
        return "produto/listProduto";
    }

    //formulario de produto
    @GetMapping("/formProduto")
    public String formProduto(Model model){
        model.addAttribute("produto", new Produto());
        return  "produto/formProduto";
    }

    //salvar  produto
    @PostMapping("/saveProduto")
    public String save(@Valid @ModelAttribute Produto produto, BindingResult result){
        if(result.hasErrors()){
            return "produto/formProduto";
        }
        produtoRepository.save(produto);
        return "redirect:/produto/listProduto";
    }

    //deletar
    @GetMapping("/delete/{id}")
    public String removeProduto(@PathVariable("id") Long id){
        produtoRepository.delete(id);
        return "redirect:/produto/listProduto";
    }
}
