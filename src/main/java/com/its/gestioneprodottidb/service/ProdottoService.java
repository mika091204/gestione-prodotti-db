package com.its.gestioneprodottidb.service;

import com.its.gestioneprodottidb.entity.Prodotto;

import java.util.List;

public interface ProdottoService {
    Object getAll();
    String create(Object prodotto);
    Object findById(Long id);
    String deleteById(Long id);
}
