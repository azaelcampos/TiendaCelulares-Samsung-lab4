package com.tiendacelularessamsunglab4.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tiendacelularessamsunglab4.models.Categoria;
import com.tiendacelularessamsunglab4.repository.CategoriaRepository;

@Service
public class CategoriaServiceImpl implements ICategoriaService {

	@Autowired
	private CategoriaRepository categoriaRepository;

	@Override
	public List<Categoria> buscarTodas() {
		return categoriaRepository.findAll();
	}

	@Override
	public void guardar(Categoria categoria) {
		categoriaRepository.save(categoria);
	}

	@Override
	public Categoria buscarPorId(Integer id) {
		return categoriaRepository.findById(id).orElse(null);
	}

	@Override
	public void eliminar(Integer id) {
		categoriaRepository.deleteById(id);
	}

}
