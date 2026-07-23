package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.util.UUID;

import com.projetos.henrique.proteus.enumerations.TipoArtistaEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "artista_edicao")
public class ArtistaEdicaoModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_artista_edicao")
	private UUID idArtistaEdicao;
	
	@ManyToOne
	@JoinColumn(name = "id_artista")
	private ArtistaModel artista;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "tipo_artista_edicao")
	private TipoArtistaEnum tipoArtista;
	
	@ManyToOne
	@JoinColumn(name = "id_edicao")
	private EdicaoModel edicao;

	public UUID getIdArtistaEdicao() {
		return idArtistaEdicao;
	}

	public void setIdArtistaEdicao(UUID idArtistaEdicao) {
		this.idArtistaEdicao = idArtistaEdicao;
	}

	public ArtistaModel getArtista() {
		return artista;
	}

	public void setArtista(ArtistaModel artista) {
		this.artista = artista;
	}

	public TipoArtistaEnum getTipoArtista() {
		return tipoArtista;
	}

	public void setTipoArtista(TipoArtistaEnum tipoArtista) {
		this.tipoArtista = tipoArtista;
	}

	public EdicaoModel getEdicao() {
		return edicao;
	}

	public void setEdicao(EdicaoModel edicao) {
		this.edicao = edicao;
	}
	
}
