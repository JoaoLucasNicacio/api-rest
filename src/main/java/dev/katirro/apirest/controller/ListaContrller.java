package dev.katirro.apirest.controller;

import dev.katirro.apirest.entity.ListaEntity;
import dev.katirro.apirest.service.ListaService;
import jakarta.persistence.Table;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Table(name = "lista")
@RequestMapping("/api/listas")
public class ListaContrller {
    //INJETAR O SERVICE
    @Autowired
    private ListaService listaService;

    //CRUD

    //LISTAR TODA LISTA
    @GetMapping
    public List<ListaEntity> findAll() {
        return listaService.findAll();
    }

    //SALVAR ITEM NA LISTA
    @PostMapping
    public ListaEntity save(@RequestBody ListaEntity lista) {
        return listaService.save(lista);
    }

    //REMOVER ITEM DA LISTA
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        listaService.delete(id);
    }
}
