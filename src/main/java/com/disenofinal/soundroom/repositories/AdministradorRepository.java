package com.disenofinal.soundroom.repositories;

import com.disenofinal.soundroom.entities.Administrador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdministradorRepository extends MongoRepository<Administrador, String> {
}
