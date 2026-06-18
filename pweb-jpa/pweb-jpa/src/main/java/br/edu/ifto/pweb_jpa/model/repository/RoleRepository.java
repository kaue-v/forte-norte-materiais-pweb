package br.edu.ifto.pweb_jpa.model.repository;

import br.edu.ifto.pweb_jpa.model.entity.Role;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

@Repository
public class RoleRepository {

    @PersistenceContext
    private EntityManager em;

    public Role encontraPorNome(String nome) {
        TypedQuery<Role> query = em.createQuery("select r from Role r where r.nome = :nome", Role.class);
        query.setParameter("nome", nome);

        // Retorna o primeiro que encontrar, ou null se não achar nada
        return query.getResultStream().findFirst().orElse(null);
    }
}
