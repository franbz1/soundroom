package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.Pago;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PagoRepository extends MongoRepository<Pago, String> {
    Optional<Pago> findByReservaId(String reservaId);
    List<Pago> findByClienteId(String clienteId);
    List<Pago> findByReservaIdAndEstado(String reservaId, String estado);
}
