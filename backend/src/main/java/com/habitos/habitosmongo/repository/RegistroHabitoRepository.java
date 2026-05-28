package com.habitos.habitosmongo.repository;

import com.habitos.habitosmongo.model.RegistroHabito;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface RegistroHabitoRepository
        extends MongoRepository<RegistroHabito, String> {

    List<RegistroHabito> findByFechaBetween(LocalDate inicio, LocalDate fin);
    List<RegistroHabito> findByHabitoId(String habitoId);
    void deleteByHabitoId(String habitoId);
}
