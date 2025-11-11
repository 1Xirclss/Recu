package Recuperacion_Extraordinaria.RECEXT_PINNO_Marco_Mejia_20210318_1B_2025.Entity;


import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Table(name = "INSCRIPCIONES")
public class inscripcionesEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator =  "seq_inscripcion_id")
    @SequenceGenerator(sequenceName = "seq_inscripcion_id", name = "seq_inscripcion_id" , allocationSize = 1)
    @Column(name = "INSCRIPCION_ID")
    private Long idInscripcion;
    @Column(name = "CURSO_ID")
    private Long idCurso;
    @Column(name = "ESTUDIANTE_ID")
    private Long idEstudiante;
    @Column(name = "FECHA_INSCRIPCION")
    private LocalDate fechaInscripcion;
    @Column(name = "ESTADO")
    private String estado;
    @Column(name = "CALIFICACION")
    private Long calificacion;
}
