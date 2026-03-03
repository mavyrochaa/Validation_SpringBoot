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

import com.projetoaprendendovalidation.entity.Medicamento;
import com.projetoaprendendovalidation.service.MedicamentoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/medicamento")
@Validated
public class MedicamentoController {

	 @Autowired
	    private MedicamentoService service;

	    @PostMapping
	    public ResponseEntity<Medicamento> salvar(@Valid @RequestBody Medicamento medicamento) {
	        return ResponseEntity.ok(service.salvar(medicamento));
	    }

	    @GetMapping
	    public ResponseEntity<List<Medicamento>> listarTodos() {
	        return ResponseEntity.ok(service.listarTodos());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
	        Optional<Medicamento> medicamento = service.buscarPorId(id);

	        if (medicamento.isPresent()) {
	            return ResponseEntity.ok(medicamento.get());
	        }

	        return ResponseEntity.notFound().build();
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<?> atualizar(@PathVariable Long id,
	                                       @Valid @RequestBody Medicamento medicamento) {

	        Medicamento atualizado = service.atualizar(id, medicamento);

	        if (atualizado != null) {
	            return ResponseEntity.ok(atualizado);
	        }

	        return ResponseEntity.notFound().build();
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> deletar(@PathVariable Long id) {
	        service.deletar(id);
	        return ResponseEntity.ok().build();
	    }
}
