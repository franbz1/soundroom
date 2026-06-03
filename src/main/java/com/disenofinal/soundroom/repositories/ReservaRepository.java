package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.Reserva;
import com.disenofinal.soundroom.enums.EstadoReserva;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends MongoRepository<Reserva, String> {
    List<Reserva> findByClienteId(String clienteId);
    List<Reserva> findBySalaIdAndFecha(String salaId, LocalDate fecha);
    List<Reserva> findBySalaIdAndFechaAndEstadoNot(String salaId, LocalDate fecha, EstadoReserva estado);
    List<Reserva> findByClienteIdAndEstado(String clienteId, EstadoReserva estado);
    List<Reserva> findByEstado(EstadoReserva estado);
    List<Reserva> findByFechaBetween(LocalDate desde, LocalDate hasta);
}
