package com.jcaa.usersmanagement.application.service;

import com.jcaa.usersmanagement.application.port.in.CreateTutoriaUseCase;
import com.jcaa.usersmanagement.application.port.in.DeleteTutoriaUseCase;
import com.jcaa.usersmanagement.application.port.in.UpdateTutoriaUseCase;
import com.jcaa.usersmanagement.application.port.out.DeleteTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.SaveTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.UpdateTutoriaPort;
import com.jcaa.usersmanagement.domain.model.Tutoria;
import org.springframework.stereotype.Service;

@Service
public class TutoriaCommandService implements CreateTutoriaUseCase, UpdateTutoriaUseCase, DeleteTutoriaUseCase {

    private final SaveTutoriaPort saveTutoriaPort;
    private final UpdateTutoriaPort updateTutoriaPort;
    private final DeleteTutoriaPort deleteTutoriaPort;

    public TutoriaCommandService(SaveTutoriaPort saveTutoriaPort, UpdateTutoriaPort updateTutoriaPort, DeleteTutoriaPort deleteTutoriaPort) {
        this.saveTutoriaPort = saveTutoriaPort;
        this.updateTutoriaPort = updateTutoriaPort;
        this.deleteTutoriaPort = deleteTutoriaPort;
    }

    @Override
    public Tutoria create(Tutoria tutoria) {
        return saveTutoriaPort.save(tutoria);
    }

    @Override
    public Tutoria update(Long id, Tutoria tutoria) {
        return updateTutoriaPort.update(id, tutoria);
    }

    @Override
    public void delete(Long id) {
        deleteTutoriaPort.delete(id);
    }
}