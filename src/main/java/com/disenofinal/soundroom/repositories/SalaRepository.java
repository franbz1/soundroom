package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.Sala;
import com.disenofinal.soundroom.enums.EstadoSala;
import com.disenofinal.soundroom.enums.TipoSala;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SalaRepository extends MongoRepository<Sala, String> {
    List<Sala> findBySucursalId(String sucursalId);
    List<Sala> findByTipoAndEstado(TipoSala tipo, EstadoSala estado);
    List<Sala> findByCapacidadGreaterThanEqual(Integer capacidad);
    List<Sala> findByEstado(EstadoSala estado);
}
