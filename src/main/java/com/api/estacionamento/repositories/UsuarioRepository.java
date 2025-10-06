package com.api.estacionamento.repositories;

import com.api.estacionamento.models.Usuario;
import jakarta.persistence.metamodel.SingularAttribute;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;


public interface UsuarioRepository extends
        JpaRepository<Usuario, UUID> {
    void deleteById(SingularAttribute<AbstractPersistable, Serializable> id);

    //List<ProdutoModel> findByNome(String nome);

    List<Usuario> findByNomeContainingIgnoreCase(String nome);

}
