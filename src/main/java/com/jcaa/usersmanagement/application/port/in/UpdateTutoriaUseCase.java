package com.jcaa.usersmanagement.application.port.in;

import com.jcaa.usersmanagement.domain.model.Tutoria;

public interface UpdateTutoriaUseCase {
    Tutoria update(Long id, Tutoria tutoria);
}