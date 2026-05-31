package com.jcaa.usersmanagement.application.port.in;

import com.jcaa.usersmanagement.domain.model.Tutoria;
import java.util.Optional;

public interface GetTutoriaByIdUseCase {
    Optional<Tutoria> getById(Long id);
}