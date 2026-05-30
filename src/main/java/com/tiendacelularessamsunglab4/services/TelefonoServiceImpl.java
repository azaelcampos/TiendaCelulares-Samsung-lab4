package com.tiendacelularessamsunglab4.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tiendacelularessamsunglab4.models.Telefono;
import com.tiendacelularessamsunglab4.repository.TelefonoRepository;

@Service
public class TelefonoServiceImpl implements ITelefonoService {

    @Autowired
    private TelefonoRepository telefonoRepository;

    @Override
    public List<Telefono> buscarTodos() {
        return telefonoRepository.findAll();
    }

    @Override
    public void guardar(Telefono telefono) {
        telefonoRepository.save(telefono);
    }

    @Override
    public Telefono buscarPorId(Integer id) {
        return telefonoRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        telefonoRepository.deleteById(id);
    }

}