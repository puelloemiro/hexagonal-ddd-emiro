package com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository;

import com.jcaa.usersmanagement.application.port.out.DeleteTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.GetTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.SaveTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.UpdateTutoriaPort;
import com.jcaa.usersmanagement.domain.model.Tutoria;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class TutoriaPersistenceAdapter implements SaveTutoriaPort, GetTutoriaPort, UpdateTutoriaPort, DeleteTutoriaPort {

    // Simulación de BD en memoria concurrente para asegurar compilación inmediata
    private final ConcurrentHashMap<Long, Tutoria> database = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Tutoria save(Tutoria tutoria) {
        Long id = idGenerator.getAndIncrement();
        tutoria.setId(id);
        database.put(id, tutoria);
        return tutoria;
    }

    @Override
    public Optional<Tutoria> getById(Long id) {
        return Optional.ofNullable(database.get(id));
    }

    @Override
    public List<Tutoria> getAll() {
        return new ArrayList<>(database.values());
    }

    @Override
    public Tutoria update(Long id, Tutoria tutoria) {
        if (database.containsKey(id)) {
            tutoria.setId(id);
            database.put(id, tutoria);
            return tutoria;
        }
        throw new RuntimeException("Tutoría no encontrada con ID: " + id);
    }

    @Override
    public void delete(Long id) {
        database.remove(id);
    }
}