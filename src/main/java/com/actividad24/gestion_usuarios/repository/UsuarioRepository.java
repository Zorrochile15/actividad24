package com.actividad24.gestion_usuarios.repository;

import com.actividad24.gestion_usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Al heredar de JpaRepository, Spring maneja toda la base de datos automáticamente.
    // Esto aísla la lógica de datos y mejora la mantenibilidad.
}