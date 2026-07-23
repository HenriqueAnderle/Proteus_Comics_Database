package com.projetos.henrique.proteus.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import com.projetos.henrique.proteus.models.EditoraModel;
import com.projetos.henrique.proteus.models.EncardenacaoModel;
import com.projetos.henrique.proteus.models.EntidadeModel;
import com.projetos.henrique.proteus.models.IssueModel;

@NoRepositoryBean
public interface EntidadeRepository<T extends EntidadeModel> extends JpaRepository<T, UUID> {

	T findEntidadeModelByNome(String nome);
	
	T findEntidadeModelByNomeOriginal(String nomeOriginal);
	
	List<T> findAllEntidadeModelByLicenciador(EditoraModel licenciador);
	
	List<T> findAllEntidadeModelByPrimeiraAparicaoModelPrimeiraAparicao(IssueModel issue);
	
	List<T> findAllEntidadeModelByPrimeiraAparicaoModelPrimeiraAparicaoBr(EncardenacaoModel encardenacao);
	
}
