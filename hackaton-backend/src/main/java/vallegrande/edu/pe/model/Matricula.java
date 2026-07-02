package vallegrande.edu.pe.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "Matricula")
@Data
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "id_matricula")
    private String idMatricula;

    private String estudiante;

    @Column(name = "nombre_carrera")
    private String nombreCarrera;

    @Column(name = "nombre_sede")
    private String nombreSede;

    @Column(name = "promotor")
    private String promotor;

    private Double monto;

    @Column(name = "estado")
    private String estado;

    // Campos de auditoría
    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @Column(name = "fecha_eliminacion")
    private LocalDateTime fechaEliminacion;

    @Column(name = "fecha_restauracion")
    private LocalDateTime fechaRestauracion;

    // Se ejecuta automáticamente al guardar por primera vez
    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();

        if (this.estado == null) {
            this.estado = "Activo";
        }
    }
}