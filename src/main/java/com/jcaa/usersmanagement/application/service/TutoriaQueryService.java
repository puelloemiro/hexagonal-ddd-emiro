package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.GetAllTutoriasUseCase;
import com.jcaa.usersmanagement.application.port.in.GetTutoriaByIdUseCase;
import com.jcaa.usersmanagement.application.port.out.GetTutoriaPort;
import com.jcaa.usersmanagement.domain.model.Tutoria;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TutoriaQueryService implements GetTutoriaByIdUseCase, GetAllTutoriasUseCase {

    private final GetTutoriaPort getTutoriaPort;

    public TutoriaQueryService(GetTutoriaPort getTutoriaPort) {
        this.getTutoriaPort = getTutoriaPort;
    }

    @Override
    public Optional<Tutoria> getById(Long id) {
        return getTutoriaPort.getById(id);
    }

    @Override
    public List<Tutoria> getAll() {
        return getTutoriaPort.getAll();
    }
}