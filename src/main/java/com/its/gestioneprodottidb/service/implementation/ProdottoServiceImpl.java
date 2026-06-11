package com.its.gestioneprodottidb.service.implementation;

import com.its.gestioneprodottidb.entity.Prodotto;
import com.its.gestioneprodottidb.repository.ProdottoRepository;
import com.its.gestioneprodottidb.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProdottoServiceImpl implements ProdottoService {

    @Autowired
    private ProdottoRepository repository;

    @Override
    public Object getAll() {
        if (repository.findAll().isEmpty()){
            return "Lista prodotti vuota.";
        }

        return repository.findAll();
    }

    @Override
    public String create(Object prodotto) {
        if (prodotto instanceof Prodotto realProdotto) {
            if (realProdotto.getNome() != null && realProdotto.getPrezzo() != null && realProdotto.getPrezzo() > 0) {
                repository.save(realProdotto);
                return "Prodotto aggiunto con successo!";
            }
        }
        return "Errore! Controlla i dati inseriti.";
    }

    @Override
    public Object findById(Long id) {
        if (validId(id) && existingId(id)){
            return repository.findById(id);
        }
        return "Errore! Id invalido o inesistente.";
    }

    @Override
    public String deleteById(Long id) {
        if (validId(id) && existingId(id)){
            repository.deleteById(id);
            return "Prodotto eliminato.";
        }

        return "Errore! Prodotto non trovato.";
    }

    private Boolean validId(Long id){
        return id > 0 ? true : false;
    }

    private Boolean existingId(Long id){
        return repository.existsById(id);
    }
}
