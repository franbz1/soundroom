package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.RespuestaCalificacion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RespuestaCalificacionRepository extends MongoRepository<RespuestaCalificacion, String> {
    Optional<RespuestaCalificacion> findByCalificacionId(String calificacionId);
}
