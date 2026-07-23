package com.projetos.henrique.proteus.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetos.henrique.proteus.models.EditoraModel;
import com.projetos.henrique.proteus.models.SerieModel;

public interface SerieRepository extends JpaRepository<SerieModel, UUID> {

	List<SerieModel> findAllSerieModelByEditora(EditoraModel editora);
	
}
