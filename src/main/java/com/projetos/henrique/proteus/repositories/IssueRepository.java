package com.projetos.henrique.proteus.repositories;

import java.util.List;

import com.projetos.henrique.proteus.models.IssueModel;
import com.projetos.henrique.proteus.models.PersonagemModel;

public interface IssueRepository extends EdicaoRepository<IssueModel> {

	List<IssueModel> findAllIssueModelByPersonagens(PersonagemModel personagens);
	
}
