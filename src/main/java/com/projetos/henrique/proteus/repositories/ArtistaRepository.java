package com.projetos.henrique.proteus.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetos.henrique.proteus.models.ArtistaModel;

public interface ArtistaRepository extends JpaRepository<ArtistaModel, UUID> {

	ArtistaModel findArtistaByNome(String nome);
	
}
