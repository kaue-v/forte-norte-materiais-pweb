package br.edu.ifto.pweb_jpa.model.repository;

import br.edu.ifto.pweb_jpa.model.entity.Produto;
import br.edu.ifto.pweb_jpa.model.entity.Venda;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class VendaRepository {
    @PersistenceContext
    private EntityManager em;

    //procura a venda pelo id
    public Venda venda(Long id){
        return em.find(Venda.class, id);
    }

    //lista todas as vendas
    public List<Venda> vendas(){
        Query query = em.createQuery("from Venda ");
        return query.getResultList();
    }

    //filtra por data
    public List<Venda> vendasData(LocalDate data){
        Query query = em.createQuery("select v from Venda v where cast(v.data as LocalDate) = :data");
        return query.setParameter("data", data).getResultList();
    }

    //lista por nome com data opcional
    public List<Venda> vendaPorDataeNome(String nome){
        Query query = em.createQuery("SELECT v FROM Venda v JOIN v.cliente c \n" +
                "WHERE c.nome LIKE :nome \n");
        return query.setParameter("nome", "%" + nome + "%").getResultList();
    }

    //filtra exclusivamente pelo login do usuário
    public List<Venda> vendaPorUsuarioLogado(String login){
        String jpql = "SELECT v FROM Venda v, Usuario u " +
                "WHERE v.cliente = u.pessoa " +
                "AND u.login = :login " +
                "ORDER BY v.data DESC";

        Query query = em.createQuery(jpql);
        return query.setParameter("login", login).getResultList();
    }

    //salvar venda
    public void salvar(Venda venda){
        if (venda.getId() == null){
            em.persist(venda);
        }else {
            em.merge(venda);
        }
    }
}
