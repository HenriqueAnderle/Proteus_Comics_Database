package com.projetos.henrique.proteus.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetos.henrique.proteus.models.ArtistaEdicaoModel;
import com.projetos.henrique.proteus.models.EdicaoModel;

public interface ArtistaEdicaoRepository extends JpaRepository<ArtistaEdicaoModel, UUID> {

	ArtistaEdicaoModel findAllAritstaEdicaoModelByEdicao(EdicaoModel edicao);
	
}
