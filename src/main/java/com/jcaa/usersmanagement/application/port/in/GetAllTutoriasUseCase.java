package com.jcaa.usersmanagement.application.port.in;

import com.jcaa.usersmanagement.domain.model.Tutoria;
import java.util.List;

public interface GetAllTutoriasUseCase {
    List<Tutoria> getAll();
}