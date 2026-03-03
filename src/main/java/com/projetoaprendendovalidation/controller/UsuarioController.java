package com.projetoaprendendovalidation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoaprendendovalidation.entity.Usuario;
import com.projetoaprendendovalidation.service.usuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuario")
@Validated
public class UsuarioController {
	
	 private final usuarioService UsuarioService;

	    public UsuarioController(usuarioService UsuarioService) {
	        this.UsuarioService = UsuarioService;
	    }

	    @GetMapping("/")
	    public ResponseEntity<List<Usuario>> buscarTodos() {
	        return ResponseEntity.ok(UsuarioService.buscarTodos());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id) {

	        Usuario usuario = UsuarioService.buscarPorId(id);

	        if (usuario != null)
	            return ResponseEntity.ok(usuario);

	        return ResponseEntity.notFound().build();
	    }

	    @PostMapping("/")
	    public ResponseEntity<Usuario> salvar(@Valid @RequestBody Usuario usuario) {

	        return ResponseEntity
	                .status(HttpStatus.CREATED)
	                .body(UsuarioService.salvar(usuario));
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<Usuario> atualizar(
	            @PathVariable Long id,
	            @Valid @RequestBody Usuario usuario) {

	        Usuario atualizado = UsuarioService.atualizar(id, usuario);

	        if (atualizado != null)
	            return ResponseEntity.ok(atualizado);

	        return ResponseEntity.notFound().build();
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deletar(@PathVariable Long id) {

	        if (UsuarioService.deletar(id))
	            return ResponseEntity.noContent().build();

	        return ResponseEntity.notFound().build();
	    }
}
