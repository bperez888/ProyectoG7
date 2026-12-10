package com.barberia.repository;

import com.barberia.domain.Cita;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Integer> {

    public List<Cita> findAllByOrderByFechaDescHoraInicioDesc();

    public List<Cita> findByClienteIdUsuarioOrderByFechaDescHoraInicioDesc(Integer idUsuario);

    public List<Cita> findByClienteIdUsuarioAndFechaGreaterThanEqualOrderByFechaAscHoraInicioAsc(Integer idUsuario, LocalDate fecha);

    public List<Cita> findByClienteIdUsuarioAndFechaLessThanOrderByFechaDescHoraInicioDesc(Integer idUsuario, LocalDate fecha);

    public List<Cita> findByBarberoIdBarberoAndFechaAndEstadoCitaNombreNot(Integer idBarbero, LocalDate fecha, String estado);

    public List<Cita> findByFechaGreaterThanEqualAndEstadoCitaNombreInOrderByFechaAscHoraInicioAsc(LocalDate fecha, List<String> estados);

    public List<Cita> findByFechaOrderByHoraInicioAsc(LocalDate fecha);

}
