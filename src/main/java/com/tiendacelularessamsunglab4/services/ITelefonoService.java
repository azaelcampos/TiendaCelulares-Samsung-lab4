package com.tiendacelularessamsunglab4.services;

import java.util.List;
import com.tiendacelularessamsunglab4.models.Telefono;

public interface ITelefonoService {
    
    List<Telefono> buscarTodos();
    
    void guardar(Telefono telefono);
    
    Telefono buscarPorId(Integer id);
    
    void eliminar(Integer id);
}