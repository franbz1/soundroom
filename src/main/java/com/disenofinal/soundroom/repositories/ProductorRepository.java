package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.Productor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductorRepository extends MongoRepository<Productor, String> {
    Optional<Productor> findByEmail(String email);
    List<Productor> findByEspecialidadContainingIgnoreCaseAndTarifaHoraBetween(String especialidad, BigDecimal tarifaMin, BigDecimal tarifaMax);
    List<Productor> findByDisponibleTrue();
}
