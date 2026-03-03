package com.projetoaprendendovalidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoaprendendovalidation.entity.Usuario;

public interface usuarioRepository  extends JpaRepository<Usuario, Long>{

}
