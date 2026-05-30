package com.tiendacelularessamsunglab4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tiendacelularessamsunglab4.models.Telefono;

public interface TelefonoRepository extends JpaRepository<Telefono, Integer> {
	
}
