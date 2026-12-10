package com.barberia.repository;

import com.barberia.domain.Barbero;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BarberoRepository extends JpaRepository<Barbero, Integer> {

    public List<Barbero> findByActivoTrue();

    public List<Barbero> findByActivoTrueAndServiciosIdServicioOrderByNombreAsc(Integer idServicio);

}