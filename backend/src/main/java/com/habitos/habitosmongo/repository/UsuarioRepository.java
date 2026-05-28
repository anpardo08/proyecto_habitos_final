package com.habitos.habitosmongo.repository;

import com.habitos.habitosmongo.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UsuarioRepository
        extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByEmail(String email);
}
