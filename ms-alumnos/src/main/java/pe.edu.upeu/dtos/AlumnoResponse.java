package pe.edu.upeu.dtos;

import java.time.LocalDate;

public class AlumnoResponse {
    private Integer idalumno;
    private String dni;
    private String apellidos;
    private String nombres;
    private LocalDate fechaNac;
    private Integer cursoId;

    public AlumnoResponse() {
    }

    public AlumnoResponse(Integer idalumno, String dni, String apellidos, String nombres, LocalDate fechaNac, Integer cursoId) {
        this.idalumno = idalumno;
        this.dni = dni;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.fechaNac = fechaNac;
        this.cursoId = cursoId;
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

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public LocalDate getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(LocalDate fechaNac) {
        this.fechaNac = fechaNac;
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
