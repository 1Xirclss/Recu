package Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Repositories;

import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Entity.inscripcionesEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface inscripcionesRepository extends JpaRepository<inscripcionesEntity, Long> {
    Page<inscripcionesEntity> findAll(Pageable pageable);
}
