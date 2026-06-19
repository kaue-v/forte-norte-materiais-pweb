package br.edu.ifto.pweb_jpa.model.repository;

import br.edu.ifto.pweb_jpa.model.entity.Endereco;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EnderecoRepository {

    @PersistenceContext
    private EntityManager em;

    public List<Endereco> listarPorPessoa(Long idPessoa){
        String jpql = "SELECT e FROM Endereco e WHERE e.pessoa.id = :idPessoa";
        Query query = em.createQuery(jpql);
        query.setParameter("idPessoa", idPessoa);
        return query.getResultList();
    }

    public Endereco endereco(Long id){
        return em.find(Endereco.class, id);
    }

    public void save(Endereco endereco){
        if (endereco.getId() == null){
            em.persist(endereco);
        }else {
            em.merge(endereco);
        }
    }

    public void delete(Long id){
        Endereco endereco = em.find(Endereco.class, id);
        em.remove(endereco);
    }
}
