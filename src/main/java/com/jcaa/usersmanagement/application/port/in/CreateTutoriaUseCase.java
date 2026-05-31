package com.jcaa.usersmanagement.application.port.in;

import com.jcaa.usersmanagement.domain.model.Tutoria;

public interface CreateTutoriaUseCase {
    Tutoria create(Tutoria tutoria);
}