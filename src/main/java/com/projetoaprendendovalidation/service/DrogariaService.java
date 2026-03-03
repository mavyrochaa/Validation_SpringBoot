package com.projetoaprendendovalidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetoaprendendovalidation.entity.Drogaria;
import com.projetoaprendendovalidation.repository.DrogariaRepository;

@Service
public class DrogariaService {

	@Autowired
    private DrogariaRepository repository;

    public Drogaria salvar(Drogaria drogaria) {
        return repository.save(drogaria);
    }

    public List<Drogaria> listarTodos() {
        return repository.findAll();
    }

    public Optional<Drogaria> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public Drogaria atualizar(Long id, Drogaria novaDrogaria) {
        Optional<Drogaria> drogaria = repository.findById(id);

        if (drogaria.isPresent()) {
            Drogaria d = drogaria.get();
            d.setNome(novaDrogaria.getNome());
            d.setCnpj(novaDrogaria.getCnpj());
            return repository.save(d);
        }

        return null;
    }
}
