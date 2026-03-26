package pe.edu.upeu.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.edu.upeu.dtos.AlumnoResponse;
import pe.edu.upeu.entities.AlumnoEntity;
import pe.edu.upeu.mappers.AlumnoMapper;
import pe.edu.upeu.repositories.AlumnoRepository;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class AlumnoService {
    @Inject
    AlumnoRepository repository;

    @Inject
    AlumnoMapper mapper;

    public List<AlumnoResponse> findAll() {
        return repository.listAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void save(AlumnoEntity entity) {
        repository.persist(entity);
    }
}
