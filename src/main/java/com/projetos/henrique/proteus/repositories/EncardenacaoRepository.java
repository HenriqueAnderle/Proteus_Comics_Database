package com.projetos.henrique.proteus.repositories;

import java.util.List;

import com.projetos.henrique.proteus.models.EncardenacaoModel;
import com.projetos.henrique.proteus.models.IssueModel;
import com.projetos.henrique.proteus.models.PersonagemModel;

public interface EncardenacaoRepository extends EdicaoRepository<EncardenacaoModel>{

	List<EncardenacaoModel> findAllEncardenacaoModelByIssues(IssueModel issues);
	
	List<EncardenacaoModel> findDistinctByIssuesPersonagens(PersonagemModel personagens);
	
}
