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
@Table(name = "artista")
public class ArtistaModel implements Serializable{

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_artista")
	private UUID idArtista;
	
	@Column(name = "nome_artista", nullable = false, unique = true)
	private String nome;
	
	@Column(name = "descricao_artista", columnDefinition = "TEXT")
	private String descricao;
	
	@Column(name = "pais_artista")
	private String paisDeOrigem;
	
	@Column(name = "data_nascimento_artista", nullable = false)
	private LocalDate dataNascimento;
	
	@Column(name = "data_obito_artista", nullable = false)
	private LocalDate dataObito;

	public UUID getIdArtista() {
		return idArtista;
	}

	public void setIdArtista(UUID idArtista) {
		this.idArtista = idArtista;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getPaisDeOrigem() {
		return paisDeOrigem;
	}

	public void setPaisDeOrigem(String paisDeOrigem) {
		this.paisDeOrigem = paisDeOrigem;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public LocalDate getDataObito() {
		return dataObito;
	}

	public void setDataObito(LocalDate dataObito) {
		this.dataObito = dataObito;
	}
	
	
	
}
