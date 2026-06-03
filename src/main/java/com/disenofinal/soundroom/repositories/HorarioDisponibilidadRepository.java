package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.HorarioDisponibilidad;
import com.disenofinal.soundroom.enums.DiaSemana;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HorarioDisponibilidadRepository extends MongoRepository<HorarioDisponibilidad, String> {
    List<HorarioDisponibilidad> findBySalaIdAndDiaSemana(String salaId, DiaSemana diaSemana);
    List<HorarioDisponibilidad> findBySalaId(String salaId);
}
