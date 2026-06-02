package com.jcaa.usersmanagement.application.port.out;

import com.jcaa.usersmanagement.domain.model.Tutoria;
import java.util.List;
import java.util.Optional;

public interface GetTutoriaPort {
    Optional<Tutoria> getById(Long id);
    List<Tutoria> getAll();
}