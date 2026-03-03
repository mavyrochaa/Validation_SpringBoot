package com.projetoaprendendovalidation.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.projetoaprendendovalidation.entity.Drogaria;
import com.projetoaprendendovalidation.service.DrogariaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/drogaria")
@Validated
public class DrogariaController {

	 @Autowired
	    private DrogariaService service;

	    @PostMapping
	    public ResponseEntity<Drogaria> salvar(@Valid @RequestBody Drogaria drogaria) {
	        return ResponseEntity.ok(service.salvar(drogaria));
	    }

	    @GetMapping
	    public ResponseEntity<List<Drogaria>> listarTodos() {
	        return ResponseEntity.ok(service.listarTodos());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
	        Optional<Drogaria> drogaria = service.buscarPorId(id);

	        if (drogaria.isPresent()) {
	            return ResponseEntity.ok(drogaria.get());
	        }

	        return ResponseEntity.notFound().build();
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<?> atualizar(@PathVariable Long id, @Valid @RequestBody Drogaria drogaria) {
	        Drogaria atualizada = service.atualizar(id, drogaria);

	        if (atualizada != null) {
	            return ResponseEntity.ok(atualizada);
	        }

	        return ResponseEntity.notFound().build();
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> deletar(@PathVariable Long id) {
	        service.deletar(id);
	        return ResponseEntity.ok().build();
	    }
}
