package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "editora")
public class EditoraModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_editora")
	private UUID idEditora;
	
	@Column(name = "nome_editora", nullable = false, unique = true)
	private String nomeEditora;
	
	@Column(name = "descricao_editora")
	private String descricao;

	public UUID getIdEditora() {
		return idEditora;
	}

	public void setIdEditora(UUID idEditora) {
		this.idEditora = idEditora;
	}

	public String getNomeEditora() {
		return nomeEditora;
	}

	public void setNomeEditora(String nomeEditora) {
		this.nomeEditora = nomeEditora;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	
	
}
