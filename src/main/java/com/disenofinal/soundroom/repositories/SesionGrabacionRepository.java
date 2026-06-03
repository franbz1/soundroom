package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.SesionGrabacion;
import com.disenofinal.soundroom.enums.EstadoSesion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SesionGrabacionRepository extends MongoRepository<SesionGrabacion, String> {
    Optional<SesionGrabacion> findByReservaId(String reservaId);
    List<SesionGrabacion> findByProductorId(String productorId);
    List<SesionGrabacion> findByEstado(EstadoSesion estado);
}
