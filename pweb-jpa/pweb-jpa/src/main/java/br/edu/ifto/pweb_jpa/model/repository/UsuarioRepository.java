package br.edu.ifto.pweb_jpa.model.repository;

import br.edu.ifto.pweb_jpa.model.entity.Usuario;
import br.edu.ifto.pweb_jpa.model.entity.pessoa.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UsuarioRepository {

    @PersistenceContext
    private EntityManager em;

    public Usuario usuario(String login){
        List<Usuario> usuarios = em.createQuery(
                "SELECT u FROM Usuario u WHERE u.login = :login", Usuario.class)
                .setParameter("login", login)
                .getResultList();
        return usuarios.isEmpty() ? null : usuarios.get(0);
    }

    //salvar
    public void save(Usuario usuario){
        if (usuario.getId() == null){
            em.persist(usuario); // nova pessoa
        } else  {
            em.merge(usuario); // atualiza
        }
    }
}
