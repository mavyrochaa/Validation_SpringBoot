package com.projetoaprendendovalidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoaprendendovalidation.entity.Usuario;
import com.projetoaprendendovalidation.repository.usuarioRepository;

@Service
public class usuarioService {
	
	private final usuarioRepository UsuarioRepository;

    public usuarioService(usuarioRepository UsuarioRepository) {
        this.UsuarioRepository = UsuarioRepository;
    }

    public List<Usuario> buscarTodos() {
        return UsuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        Optional<Usuario> usuario = UsuarioRepository.findById(id);
        return usuario.orElse(null);
    }

    public Usuario salvar(Usuario usuario) {
        return UsuarioRepository.save(usuario);
    }

    public Usuario atualizar(Long id, Usuario usuario) {
        Optional<Usuario> existe = UsuarioRepository.findById(id);

        if (existe.isPresent()) {
            usuario.setId(id);
            return UsuarioRepository.save(usuario);
        }
        return null;
    }

    public Boolean deletar(Long id) {
        Optional<Usuario> existe = UsuarioRepository.findById(id);

        if (existe.isPresent()) {
            UsuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
