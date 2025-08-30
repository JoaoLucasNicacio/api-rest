package dev.katirro.apirest.service;

import dev.katirro.apirest.entity.ListaEntity;
import dev.katirro.apirest.repository.ListaRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListaService {

    //INJETAR O REPOSITORIO
    @Autowired
    private ListaRepo listaRepo;

    //LISTAR TODA LISTA
    public List<ListaEntity> findAll() {
        return listaRepo.findAll();
    }

    //SALVAR ITEM NA LISTA
    @Transactional
    public ListaEntity save(ListaEntity lista) {
        return listaRepo.save(lista);
    }

    //REMOVER ITEM DA LISTA
    @Transactional
    public void delete(Long id) {
        if (!listaRepo.existsById(id)) {
            throw new RuntimeException("Item da lista não encontrado" + id);
        }
        listaRepo.deleteById(id);
    }


}
