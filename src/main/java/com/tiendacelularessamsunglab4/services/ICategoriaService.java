package com.tiendacelularessamsunglab4.services;

import java.util.List;
import com.tiendacelularessamsunglab4.models.Categoria;

public interface ICategoriaService {
	/**
	 * Retorna todas las categorías registradas.
	 */
	List<Categoria> buscarTodas();

	/**
	 * Crea o actualiza una categoría.
	 */
	void guardar(Categoria categoria);

	/**
	 * Busca una categoría por su ID.
	 */
	Categoria buscarPorId(Integer id);

	/**
	 * Elimina una categoría por su ID.
	 */
	void eliminar(Integer id);

}
