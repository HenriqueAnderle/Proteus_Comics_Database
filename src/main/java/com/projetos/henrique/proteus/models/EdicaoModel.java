package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "edicao")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class EdicaoModel implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_edicao")
	private UUID idEdicao;
	
	@Column(name = "numero_edicao", nullable = false)
	private int numero;
	
	@Column(name = "titulo_edicao", nullable = true, length = 200)
	private String titulo;
	
	@Column(name = "numero_paginas_edicao", nullable = true)
	private int numeroPaginas;
	
	@Column(name = "publicacao_edicao", nullable = false)
	private LocalDate publicao;	
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_serie")
	private SerieModel serieModel;
	
	@OneToMany(mappedBy = "edicao", fetch = FetchType.LAZY)
	private List<ArtistaEdicaoModel> artistasEdicao = new ArrayList<>();	
	
	public UUID getIdEdicao() {
		return idEdicao;
	}

	public void setIdEdicao(UUID idEdicao) {
		this.idEdicao = idEdicao;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getNumeroPaginas() {
		return numeroPaginas;
	}

	public void setNumeroPaginas(int numeroPaginas) {
		this.numeroPaginas = numeroPaginas;
	}

	public LocalDate getPublicao() {
		return publicao;
	}

	public void setPublicao(LocalDate publicao) {
		this.publicao = publicao;
	}

	public SerieModel getSerie() {
		return serieModel;
	}

	public void setSerie(SerieModel serieModel) {
		this.serieModel = serieModel;
	}

	public List<ArtistaEdicaoModel> getArtistasEdicao() {
		return artistasEdicao;
	}

	public void setArtistasEdicao(List<ArtistaEdicaoModel> artistasEdicao) {
		this.artistasEdicao = artistasEdicao;
	}
	
}
