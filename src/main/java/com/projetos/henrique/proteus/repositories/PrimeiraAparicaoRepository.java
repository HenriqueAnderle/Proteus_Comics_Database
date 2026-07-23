package com.projetos.henrique.proteus.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetos.henrique.proteus.models.PrimeiraAparicaoModel;

public interface PrimeiraAparicaoRepository extends JpaRepository<PrimeiraAparicaoModel, UUID> {
	
}
