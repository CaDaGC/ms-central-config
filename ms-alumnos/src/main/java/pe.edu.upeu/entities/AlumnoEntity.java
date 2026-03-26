package pe.edu.upeu.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "alumno")

public class AlumnoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idalumno;

    private String dni;
    private String apellidos;
    private String nombres;

    @Column(name = "fecha_nac")
    private LocalDate fechaNac;

    @Column(name = "curso_id")
    private Integer cursoId;

    public AlumnoEntity() {
    }

    public AlumnoEntity(Integer idalumno, Integer cursoId, LocalDate fechaNac, String nombres, String dni, String apellidos) {
        this.idalumno = idalumno;
        this.cursoId = cursoId;
        this.fechaNac = fechaNac;
        this.nombres = nombres;
        this.dni = dni;
        this.apellidos = apellidos;
    }

    public Integer getIdalumno() {
        return idalumno;
    }

    public void setIdalumno(Integer idalumno) {
        this.idalumno = idalumno;
    }

    public Integer getCursoId() {
        return cursoId;
    }

    public void setCursoId(Integer cursoId) {
        this.cursoId = cursoId;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }
}
