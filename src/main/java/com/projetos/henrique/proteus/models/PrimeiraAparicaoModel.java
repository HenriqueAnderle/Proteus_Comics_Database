package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "primeira_aparicao")
public class PrimeiraAparicaoModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_primeira_aparicao")
	private UUID idPrimeiraAparicao;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_edicao")
	private IssueModel primeiraAparicao;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_edicao_br")
	private EncardenacaoModel primeiraAparicaoBr;
	
	@Column(name = "data_primeira_aparicao")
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

	public EncardenacaoModel getPrimeiraAparicaoBr() {
		return primeiraAparicaoBr;
	}

	public void setPrimeiraAparicaoBr(EncardenacaoModel primeiraAparicaoBr) {
		this.primeiraAparicaoBr = primeiraAparicaoBr;
	}

	public LocalDate getDataPrimeiraAparicao() {
		return dataPrimeiraAparicao;
	}

	public void setDataPrimeiraAparicao(LocalDate dataPrimeiraAparicao) {
		this.dataPrimeiraAparicao = dataPrimeiraAparicao;
	}

}
