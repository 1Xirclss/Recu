package Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Controller;

import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Exceptions.ExceptionColumDuplicate;
import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Exceptions.ExceptionInscripcionNotFound;
import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Models.DTO.inscripcionesDTO;
import Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Service.inscripcionesService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.naming.Binding;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController@RequestMapping("/api/inscripcion")
public class inscripcionesController {

    @Autowired
    private inscripcionesService service;

    @GetMapping("/getDataInscripciones-paginado")
    private ResponseEntity<Page<inscripcionesDTO>> getData(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        if (size <= 0 || size > 50) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "El tamaño de la página debe estar entre 1 y 50"
            ));
            return ResponseEntity.ok(null);
        }
        Page<inscripcionesDTO> inscripciones = service.getAllinscripciones_paginado(page, size);
        if (inscripciones == null) {
            ResponseEntity.badRequest().body(Map.of(
                    "Status", "No hay inscripciones registradas"
            ));
        }
        return ResponseEntity.ok(inscripciones);

    }

    @GetMapping("/getDataInscripciones")
    private ResponseEntity<List<inscripcionesDTO>> getData() {
        List<inscripcionesDTO> inscripciones = service.getAllinscripciones();
        if (inscripciones == null) {
            ResponseEntity.badRequest().body(Map.of(
                    "status", "No hay inscripciones registradas"
            ));
        }
        return ResponseEntity.ok(inscripciones);
    }

    @PostMapping("/newInscripcion")
    private ResponseEntity<Map<String, Object>> insertInscripcion(@Valid @RequestBody inscripcionesDTO json, HttpServletRequest request) {
        try {
            inscripcionesDTO response = service.insert(json);
            if (response == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "Error", "Insercion incorrecta",
                        "Estatus", "Insercion incorrecta",
                        "Descripcion", "Verifique los valores"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "Estado", "Completado",
                    "data", response
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "error",
                            "message", "Error al registrar Categoria",
                            "detail", e.getMessage()
                    ));


        }
    }

    @PutMapping("/updateInscripcion/{id}")
    public ResponseEntity<?> modificarUsuario(
            @PathVariable Long id,
            @Valid @RequestBody inscripcionesDTO usuario,
            BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }
        try {
            inscripcionesDTO inscripcionActualizada = service.update(id, usuario);
            return new ResponseEntity.ok(inscripcionActualizada);
        } catch (ExceptionInscripcionNotFound e) {
            return ResponseEntity.notFound().build();
        } catch (ExceptionColumDuplicate e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(
                    Map.of("error", "Datos duplicados", "campo", e.getColumnDuplicate())
            );
        }
    }

    @DeleteMapping("/deleteInscripcion/{id}")
    public ResponseEntity<Map<String, Object>> eliminarinscripcion(@PathVariable Long id) {
        try {
            if (!service.delete(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .header("X-Mensaje-Error", "Categoría no encontrada")
                        .body(Map.of(
                                "error", "Not found",
                                "mensaje", "La categoria no ha sido encontrada",
                                "timestamp", Instant.now().toString()
                        ));
            }
            return ResponseEntity.ok().body(Map.of(
                    "status", "Proceso completado",
                    "message", "inscripcion eliminada exitosamente"
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "Error",
                    "message", "Error al eliminar la inscripcion",
                    "detail", e.getMessage()
            ));


        }
    }
}
