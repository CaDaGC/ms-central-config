package pe.edu.upeu.dtos;

public class CursoResponse {
    public Integer id;
    public String nombre;
    public String ciclo;

    public CursoResponse() {
    }

    public CursoResponse(Integer id, String ciclo, String nombre) {
        this.id = id;
        this.ciclo = ciclo;
        this.nombre = nombre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
