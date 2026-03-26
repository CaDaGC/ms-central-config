package pe.edu.upeu.mappers;

import jakarta.enterprise.context.ApplicationScoped;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;

@ApplicationScoped
public class AlumnoMapper {
    public AlumnoResponse toResponse(AlumnoEntity entity) {
        return new AlumnoResponse(
                entity.getIdalumno(),
                entity.getDni(),
                entity.getApellidos(),
                entity.getNombres(),
                entity.getFechaNac(),
                entity.getCursoId()
        );
    }
}
