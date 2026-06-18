package br.edu.ifto.pweb_jpa.model.repository;

import br.edu.ifto.pweb_jpa.model.entity.Venda;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class PessoaRepository {
    @PersistenceContext
    private EntityManager em;

    //lista todas as pessoas
    public List<Pessoa> pessoas(){
        Query query = em.createQuery("from Pessoa ");
        return query.getResultList();
    }

    //lista pessoa por nome
    public List<Pessoa> pessoaPorNome(String nome){
        Query query = em.createQuery("select p from Pessoa p where p.nome like :nome");
        return query.setParameter("nome", "%" + nome + "%").getResultList();
    }

    // vendas de um cliente por id e data
    public List<Venda> vendasPorCliente(Long id, LocalDate data){
        Query query = em.createQuery("SELECT v FROM Venda v JOIN v.cliente c \n" +
                "WHERE c.id = :id \n" +
                "AND (:data IS NULL OR cast(v.data as LocalDate) = :data)");
        return query.setParameter("id", id).setParameter("data", data).getResultList();
    }

    // busca pessoa por id
    public Pessoa pessoa(Long id){
        return em.find(Pessoa.class, id);
    }

    //salvar pessoa
    public void save(Pessoa pessoa){
        if (pessoa.getId() == null){
            em.persist(pessoa); // nova pessoa
        } else  {
            em.merge(pessoa); // atualiza
        }
    }

    //deleta pessoa
    public void delete(Long id){
        Pessoa pessoa = em.find(Pessoa.class, id);
        em.remove(pessoa);
    }
}
