package com.projetos.henrique.proteus.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import com.projetos.henrique.proteus.models.EdicaoModel;
import com.projetos.henrique.proteus.models.SerieModel;

@NoRepositoryBean
public interface EdicaoRepository<T extends EdicaoModel> extends JpaRepository<T, UUID> {
		
	List<T> findAllEdicaoModelBySerie(SerieModel serie);
	
}
