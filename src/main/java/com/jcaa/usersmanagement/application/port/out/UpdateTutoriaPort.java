package com.jcaa.usersmanagement.application.port.out;

import com.jcaa.usersmanagement.domain.model.Tutoria;

public interface UpdateTutoriaPort {
    Tutoria update(Long id, Tutoria tutoria);
}