package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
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
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "entidade")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class EntidadeModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id_entidade")
	private UUID idEntidade;
	
	@Column(name = "nome_entidade", nullable = false)
	private String nome;
	
	@Column(name = "nome_original_entidade")
	private String nomeOriginal;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_licenciador")
	private EditoraModel licenciador;
	
	@Column(name = "pais_entidade")
	private String pais;
	
	@ManyToMany
	@JoinTable(
            name = "criadores",
            joinColumns = @JoinColumn(name = "id_entidade"),
            inverseJoinColumns = @JoinColumn(name = "id_artista"))
	private Set<ArtistaModel> artistas = new HashSet<>();
	
	@Lob
	@Column(name = "descricao_entidade")
	private String descricao;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_primeira_aparicao")
	private PrimeiraAparicaoModel primeiraAparicaoModel;

	public UUID getIdEntidade() {
		return idEntidade;
	}

	public void setIdEntidade(UUID idEntidade) {
		this.idEntidade = idEntidade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNomeOriginal() {
		return nomeOriginal;
	}

	public void setNomeOriginal(String nomeOriginal) {
		this.nomeOriginal = nomeOriginal;
	}

	public EditoraModel getLicenciador() {
		return licenciador;
	}

	public void setLicenciador(EditoraModel licenciador) {
		this.licenciador = licenciador;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public Set<ArtistaModel> getArtistas() {
		return artistas;
	}

	public void setArtistas(Set<ArtistaModel> artistas) {
		this.artistas = artistas;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public PrimeiraAparicaoModel getPrimeiraAparicaoModel() {
		return primeiraAparicaoModel;
	}

	public void setPrimeiraAparicaoModel(PrimeiraAparicaoModel primeiraAparicaoModel) {
		this.primeiraAparicaoModel = primeiraAparicaoModel;
	}
	
}
