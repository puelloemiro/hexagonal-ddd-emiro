package com.jcaa.usersmanagement.application.port.out;

import com.jcaa.usersmanagement.domain.model.Tutoria;

public interface SaveTutoriaPort {
    Tutoria save(Tutoria tutoria);
}