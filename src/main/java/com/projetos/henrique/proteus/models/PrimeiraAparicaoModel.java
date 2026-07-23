package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "primeira_aparicao")
public class PrimeiraAparicaoModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_primeira_aparicao")
	private UUID idPrimeiraAparicao;
	
	@Column()
	private IssueModel primeiraAparicao;
	
	private IssueModel primeiraAparicaoBr;
	
	private LocalDate dataPrimeiraAparicao;

	public UUID getIdPrimeiraAparicao() {
		return idPrimeiraAparicao;
	}

	public void setIdPrimeiraAparicao(UUID idPrimeiraAparicao) {
		this.idPrimeiraAparicao = idPrimeiraAparicao;
	}

	public IssueModel getPrimeiraAparicao() {
		return primeiraAparicao;
	}

	public void setPrimeiraAparicao(IssueModel primeiraAparicao) {
		this.primeiraAparicao = primeiraAparicao;
	}

	public IssueModel getPrimeiraAparicaoBr() {
		return primeiraAparicaoBr;
	}

	public void setPrimeiraAparicaoBr(IssueModel primeiraAparicaoBr) {
		this.primeiraAparicaoBr = primeiraAparicaoBr;
	}

	public LocalDate getDataPrimeiraAparicao() {
		return dataPrimeiraAparicao;
	}

	public void setDataPrimeiraAparicao(LocalDate dataPrimeiraAparicao) {
		this.dataPrimeiraAparicao = dataPrimeiraAparicao;
	}
	
	

}
