package Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Models.DTO;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter@Setter
@ToString @EqualsAndHashCode
public class inscripcionesDTO {

    private int idInscripcion;

    private int idCurso;

    private int idEstudiante;

    private LocalDate fechaInscripcion;

    private String estado;

    private int calificacion;


}
