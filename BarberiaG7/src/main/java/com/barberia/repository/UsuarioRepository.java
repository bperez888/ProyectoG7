package com.barberia.repository;

import com.barberia.domain.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    public Optional<Usuario> findByCorreo(String correo);

    public Optional<Usuario> findByCorreoAndActivoTrue(String correo);

    public Optional<Usuario> findByCorreoAndContrasenaAndActivoFalse(String correo, String contrasena);

    public List<Usuario> findByRolNombreOrderByApellidosAscNombreAsc(String nombreRol);

}
