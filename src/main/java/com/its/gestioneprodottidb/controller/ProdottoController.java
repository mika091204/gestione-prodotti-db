package com.its.gestioneprodottidb.controller;

import com.its.gestioneprodottidb.entity.Prodotto;
import com.its.gestioneprodottidb.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/prodotti")
class ProdottoController {

    @Autowired
    private ProdottoService service;

    @GetMapping("/get-all")
    public Object getAll() {
        return service.getAll();
    }

    @PostMapping("/create")
    public String create(@RequestBody Prodotto prodotto){
        return service.create(prodotto);
    }

    @GetMapping("/get-by-id/{id}")
    public Object findById(@PathVariable Long id){
        return service.findById(id);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public String deleteById(@PathVariable Long id){
        return service.deleteById(id);
    }
}
