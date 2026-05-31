package com.jcaa.usersmanagement.infrastructure.entrypoint.rest;

import com.jcaa.usersmanagement.application.port.in.*;
import com.jcaa.usersmanagement.domain.model.Tutoria;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tutorias")
public class TutoriaRestController {

    private final CreateTutoriaUseCase createTutoriaUseCase;
    private final GetTutoriaByIdUseCase getTutoriaByIdUseCase;
    private final GetAllTutoriasUseCase getAllTutoriasUseCase;
    private final UpdateTutoriaUseCase updateTutoriaUseCase;
    private final DeleteTutoriaUseCase deleteTutoriaUseCase;

    public TutoriaRestController(CreateTutoriaUseCase createTutoriaUseCase,
                                 GetTutoriaByIdUseCase getTutoriaByIdUseCase,
                                 GetAllTutoriasUseCase getAllTutoriasUseCase,
                                 UpdateTutoriaUseCase updateTutoriaUseCase,
                                 DeleteTutoriaUseCase deleteTutoriaUseCase) {
        this.createTutoriaUseCase = createTutoriaUseCase;
        this.getTutoriaByIdUseCase = getTutoriaByIdUseCase;
        this.getAllTutoriasUseCase = getAllTutoriasUseCase;
        this.updateTutoriaUseCase = updateTutoriaUseCase;
        this.deleteTutoriaUseCase = deleteTutoriaUseCase;
    }

    @PostMapping
    public ResponseEntity<Tutoria> crear(@RequestBody Tutoria tutoria) {
        return new ResponseEntity<>(createTutoriaUseCase.create(tutoria), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tutoria> obtenerPorId(@PathVariable Long id) {
        return getTutoriaByIdUseCase.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Tutoria>> listarTodas() {
        return ResponseEntity.ok(getAllTutoriasUseCase.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tutoria> actualizar(@PathVariable Long id, @RequestBody Tutoria tutoria) {
        try {
            return ResponseEntity.ok(updateTutoriaUseCase.update(id, tutoria));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            deleteTutoriaUseCase.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}