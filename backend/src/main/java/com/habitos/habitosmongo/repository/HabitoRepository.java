package com.habitos.habitosmongo.repository;

import com.habitos.habitosmongo.model.Habito;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface HabitoRepository
        extends MongoRepository<Habito, String> {
}