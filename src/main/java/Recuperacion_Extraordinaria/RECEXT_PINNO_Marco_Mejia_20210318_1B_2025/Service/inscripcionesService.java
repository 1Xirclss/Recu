package Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Service;

import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Entity.inscripcionesEntity;
import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Exceptions.ExceptionInscripcionNotFound;
import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Models.DTO.inscripcionesDTO;
import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Repositories.inscripcionesRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@Service
public class inscripcionesService {

    @Autowired
    private inscripcionesRepository repo;

    //Metodo de paginación
    public Page<inscripcionesDTO> getAllinscripciones_paginado(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        //Guardamos los datos en la pagina pageable
        Page<inscripcionesEntity> pageEntity = repo.findAll(pageable);
        return pageEntity.map(this::convertirADTO);
    }

    public List<inscripcionesDTO> getAllinscripciones() {
        List<inscripcionesEntity> ListEntity = repo.findAll();
        return ListEntity.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public List<inscripcionesDTO> getAllinscripciones() {
        List<inscripcionesEntity> ListEntity = repo.findAll();
        return ListEntity.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public inscripcionesDTO update(Long id, @Valid inscripcionesDTO jsonDTO) {
        if (jsonDTO == null){
            throw new IllegalArgumentException("La inscripcion no puede ser nula");
        }
        //1. Verificar la existencia del usuario
        inscripcionesEntity categoryData = repo.findById(id).orElseThrow(()-> new ExceptionInscripcionNotFound("Categoría no encontrada"));
        //2. Actualizar campos
        categoryData.setIdInscripcion((long) jsonDTO.getIdInscripcion());
        categoryData.setEstado(jsonDTO.getEstado());
        //3. Actualizar registro
        inscripcionesEntity categoryUpdate = repo.save(categoryData);
        //4. Retonar y convertir a DTO
        return convertirADTO(categoryUpdate);
    }

    public boolean delete (Long id){
        try {
            inscripcionesEntity objEntity = repo.findAllById(id).orElse(null);
            //
            if (objEntity != null){
                repo.deleteById(id);
                return true;
            }
            return false;
        }catch (EmptyResultDataAccessException e){
            throw new EmptyResultDataAccessException("No se encontro inscripcion con ID: " +id,1);
        }

    }

    private inscripcionesEntity convertirAEntity(@Valid inscripcionesDTO jsonData) {

    }

    private inscripcionesDTO convertirADTO(inscripcionesEntity inscripcionesSave) {
    }
}





















