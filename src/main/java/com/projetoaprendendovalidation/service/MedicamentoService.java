package com.projetoaprendendovalidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoaprendendovalidation.entity.Medicamento;
import com.projetoaprendendovalidation.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

	 @Autowired
	    private MedicamentoRepository repository;

	    public Medicamento salvar(Medicamento medicamento) {
	        return repository.save(medicamento);
	    }

	    public List<Medicamento> listarTodos() {
	        return repository.findAll();
	    }

	    public Optional<Medicamento> buscarPorId(Long id) {
	        return repository.findById(id);
	    }

	    public void deletar(Long id) {
	        repository.deleteById(id);
	    }

	    public Medicamento atualizar(Long id, Medicamento novoMedicamento) {
	        Optional<Medicamento> medicamento = repository.findById(id);

	        if (medicamento.isPresent()) {
	            Medicamento m = medicamento.get();
	            m.setNome(novoMedicamento.getNome());
	            m.setBula(novoMedicamento.getBula());
	            m.setDataValidade(novoMedicamento.getDataValidade());
	            return repository.save(m);
	        }

	        return null;
	    }
}
