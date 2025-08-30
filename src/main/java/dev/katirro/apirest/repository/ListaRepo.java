package dev.katirro.apirest.repository;

import dev.katirro.apirest.entity.ListaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ListaRepo extends JpaRepository<ListaEntity, Long> {
}
