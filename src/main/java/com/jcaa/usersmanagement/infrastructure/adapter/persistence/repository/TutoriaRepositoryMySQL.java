package com.jcaa.usersmanagement.infrastructure.adapter.persistence.repository;

import com.jcaa.usersmanagement.application.port.out.DeleteTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.GetTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.SaveTutoriaPort;
import com.jcaa.usersmanagement.application.port.out.UpdateTutoriaPort;
import com.jcaa.usersmanagement.domain.exception.TutoriaNotFoundException;
import com.jcaa.usersmanagement.domain.model.Tutoria;

import javax.sql.DataSource;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TutoriaRepositoryMySQL implements SaveTutoriaPort, GetTutoriaPort, UpdateTutoriaPort, DeleteTutoriaPort {

    private final DataSource dataSource;

    public TutoriaRepositoryMySQL(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public Tutoria save(Tutoria tutoria) {
        String sql = "INSERT INTO tutorias (fecha, fecha_programada, hora_inicio, hora_fin, docente, estudiante, universidad, carrera, asignatura, tematica, compromisos, es_grupal_o_individual, lugar) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, Date.valueOf(tutoria.getFecha()));
            ps.setDate(2, Date.valueOf(tutoria.getFechaProgramada()));
            ps.setTime(3, Time.valueOf(tutoria.getHoraInicio()));
            ps.setTime(4, Time.valueOf(tutoria.getHoraFin()));
            ps.setString(5, tutoria.getDocente());
            ps.setString(6, tutoria.getEstudiante());
            ps.setString(7, tutoria.getUniversidad());
            ps.setString(8, tutoria.getCarrera());
            ps.setString(9, tutoria.getAsignatura());
            ps.setString(10, tutoria.getTematica());
            ps.setString(11, tutoria.getCompromisos());
            ps.setBoolean(12, tutoria.getEsGrupalOIndividual());
            ps.setString(13, tutoria.getLugar());

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    tutoria.setId(rs.getLong(1));
                }
            }
            return tutoria;
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar la tutoria", e);
        }
    }

    @Override
    public Optional<Tutoria> getById(Long id) {
        String sql = "SELECT * FROM tutorias WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToTutoria(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar tutoria por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Tutoria> getAll() {
        List<Tutorias> lista = new ArrayList<>();
        String sql = "SELECT * FROM tutorias";
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(mapResultSetToTutoria(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar las tutorias", e);
        }
        return lista;
    }

    @Override
    public Tutoria update(Long id, Tutoria tutoria) {
        String sql = "UPDATE tutorias SET fecha=?, fecha_programada=?, hora_inicio=?, hora_fin=?, docente=?, estudiante=?, universidad=?, carrera=?, asignatura=?, tematica=?, compromisos=?, es_grupal_o_individual=?, lugar=? WHERE id=?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(tutoria.getFecha()));
            ps.setDate(2, Date.valueOf(tutoria.getFechaProgramada()));
            ps.setTime(3, Time.valueOf(tutoria.getHoraInicio()));
            ps.setTime(4, Time.valueOf(tutoria.getHoraFin()));
            ps.setString(5, tutoria.getDocente());
            ps.setString(6, tutoria.getEstudiante());
            ps.setString(7, tutoria.getUniversidad());
            ps.setString(8, tutoria.getCarrera());
            ps.setString(9, tutoria.getAsignatura());
            ps.setString(10, tutoria.getTematica());
            ps.setString(11, tutoria.getCompromisos());
            ps.setBoolean(12, tutoria.getEsGrupalOIndividual());
            ps.setString(13, tutoria.getLugar());
            ps.setLong(14, id);

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new TutoriaNotFoundException("No se encontro la tutoria para actualizar con ID: " + id);
            }
            tutoria.setId(id);
            return tutoria;
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar la tutoria", e);
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM tutorias WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new TutoriaNotFoundException("No se encontro la tutoria para eliminar con ID: " + id);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar la tutoria", e);
        }
    }

    private Tutoria mapResultSetToTutoria(ResultSet rs) throws SQLException {
        return new Tutoria(
                rs.getLong("id"),
                rs.getDate("fecha").toLocalDate(),
                rs.getDate("fecha_programada").toLocalDate(),
                rs.getTime("hora_inicio").toLocalTime(),
                rs.getTime("hora_fin").toLocalTime(),
                rs.getString("docente"),
                rs.getString("estudiante"),
                rs.getString("universidad"),
                rs.getString("carrera"),
                rs.getString("asignatura"),
                rs.getString("tematica"),
                rs.getString("compromisos"),
                rs.getBoolean("es_grupal_o_individual"),
                rs.getString("lugar")
        );
    }
}