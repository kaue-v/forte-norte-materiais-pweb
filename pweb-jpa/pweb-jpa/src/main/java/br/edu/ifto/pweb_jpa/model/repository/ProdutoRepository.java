package br.edu.ifto.pweb_jpa.model.repository;

import br.edu.ifto.pweb_jpa.model.entity.Produto;
import br.edu.ifto.pweb_jpa.model.entity.Venda;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProdutoRepository {
    @PersistenceContext
    private EntityManager em;

    //lista todos os produtos
    public List<Produto> produtos(){
        Query query = em.createQuery("from Produto ");
        return query.getResultList();
    }

    //lista produto por nome
    public List<Produto> produtoPorNome(String descricao){
        Query query = em.createQuery("select p from Produto p where p.descricao like :descricao");
        return query.setParameter("descricao", "%" + descricao + "%").getResultList();
    }

    //salvar produto
    public void save(Produto produto){
        if (produto.getId() == null){
            em.persist(produto); // nova produto
        } else  {
            em.merge(produto); // atualiza
        }
    }

    //deleta produto
    public void delete(Long id){
        Produto produto = em.find(Produto.class, id);
        em.remove(produto);
    }

    //busca produto por id
    public Produto produto(Long id){
        return em.find(Produto.class, id);
    }
}
