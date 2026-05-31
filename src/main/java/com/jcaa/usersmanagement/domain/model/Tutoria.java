package com.jcaa.usersmanagement.domain.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Tutoria {
    private Long id;
    private LocalDate fecha;
    private LocalDate fechaProgramada;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String docente;
    private String estudiante;
    private String universidad;
    private String carrera;
    private String asignatura;
    private String tematica;
    private String compromisos;
    private Boolean esGrupalOIndividual;
    private String lugar;

    public Tutoria() {
    }

    public Tutoria(Long id, LocalDate fecha, LocalDate fechaProgramada, LocalTime horaInicio, LocalTime horaFin,
                   String docente, String estudiante, String universidad, String carrera, String asignatura,
                   String tematica, String compromisos, Boolean esGrupalOIndividual, String lugar) {
        this.id = id;
        this.fecha = fecha;
        this.fechaProgramada = fechaProgramada;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.docente = docente;
        this.estudiante = estudiante;
        this.universidad = universidad;
        this.carrera = carrera;
        this.asignatura = asignatura;
        this.tematica = tematica;
        this.compromisos = compromisos;
        this.esGrupalOIndividual = esGrupalOIndividual;
        this.lugar = lugar;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalDate getFechaProgramada() { return fechaProgramada; }
    public void setFechaProgramada(LocalDate fechaProgramada) { this.fechaProgramada = fechaProgramada; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    public String getDocente() { return docente; }
    public void setDocente(String docente) { this.docente = docente; }

    public String getEstudiante() { return estudiante; }
    public void setEstudiante(String estudiante) { this.estudiante = estudiante; }

    public String getUniversidad() { return universidad; }
    public void setUniversidad(String universidad) { this.universidad = universidad; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public String getTematica() { return tematica; }
    public void setTematica(String tematica) { this.tematica = tematica; }

    public String getCompromisos() { return compromisos; }
    public void setCompromisos(String compromisos) { this.compromisos = compromisos; }

    public Boolean getEsGrupalOIndividual() { return esGrupalOIndividual; }
    public void setEsGrupalOIndividual(Boolean esGrupalOIndividual) { this.esGrupalOIndividual = esGrupalOIndividual; }

    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }
}