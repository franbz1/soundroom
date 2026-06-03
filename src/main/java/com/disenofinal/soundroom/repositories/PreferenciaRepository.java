package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.PreferenciaEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PreferenciaRepository extends MongoRepository<PreferenciaEntity, String> {
    Optional<PreferenciaEntity> findByUsuarioId(String usuarioId);
}
