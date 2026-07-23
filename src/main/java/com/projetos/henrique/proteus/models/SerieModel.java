package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.util.UUID;

import com.projetos.henrique.proteus.enumerations.CategoriaEnum;
import com.projetos.henrique.proteus.enumerations.GeneroEnum;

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
@Table(name = "serie")
public class SerieModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_serie")
	private UUID idSerie;
	
	@Column(name = "nome_serie", nullable = false, unique = true)
	private String nomeSerie;
	
	@Column(name = "descricao_serie", columnDefinition = "TEXT")
	private String descricao;
	
	@Column(name = "categoria_serie")
	private CategoriaEnum categoria;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_editora")
	private EditoraModel editora;
	
	@Column(name = "genero_serie")
	private GeneroEnum genero;
	
	@Column(name = "pais_serie")
	private String pais;
	
	@Column(name = "formato_serie")
	private String formato;
	
	@Column(name = "status_serie")
	private boolean status;

	public UUID getIdSerie() {
		return idSerie;
	}

	public void setIdSerie(UUID idSerie) {
		this.idSerie = idSerie;
	}

	public String getNomeSerie() {
		return nomeSerie;
	}

	public void setNomeSerie(String nomeSerie) {
		this.nomeSerie = nomeSerie;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public EditoraModel getEditora() {
		return editora;
	}

	public void setEditora(EditoraModel editora) {
		this.editora = editora;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getFormato() {
		return formato;
	}

	public void setFormato(String formato) {
		this.formato = formato;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public CategoriaEnum getCategoria() {
		return categoria;
	}

	public void setCategoria(CategoriaEnum categoria) {
		this.categoria = categoria;
	}

	public GeneroEnum getGenero() {
		return genero;
	}

	public void setGenero(GeneroEnum genero) {
		this.genero = genero;
	}
	
}
