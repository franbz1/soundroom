package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.Notificacion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificacionRepository extends MongoRepository<Notificacion, String> {
    List<Notificacion> findByUsuarioIdOrderByFechaCreacionDesc(String usuarioId);
}
