package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "personagem")
public class PersonagemModel extends EntidadeModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "nome_real_personagem")
	private String nomeReal;
	
	@ManyToMany
	@JoinTable(
            name = "aka",
            joinColumns = @JoinColumn(name = "id_personagem"),
            inverseJoinColumns = @JoinColumn(name = "id_aka"))
	private Set<PersonagemModel> outrasIdentidades = new HashSet<>();
	
	@ManyToMany
	@JoinTable(
            name = "grupo_personagem",
            joinColumns = @JoinColumn(name = "id_personagem"),
            inverseJoinColumns = @JoinColumn(name = "id_grupo"))
	private Set<GrupoModel> grupos = new HashSet<>();

	public String getNomeReal() {
		return nomeReal;
	}

	public void setNomeReal(String nomeReal) {
		this.nomeReal = nomeReal;
	}

	public Set<PersonagemModel> getOutrasIdentidades() {
		return outrasIdentidades;
	}

	public void setOutrasIdentidades(Set<PersonagemModel> outrasIdentidades) {
		this.outrasIdentidades = outrasIdentidades;
	}

	public Set<GrupoModel> getGrupos() {
		return grupos;
	}

	public void setGrupos(Set<GrupoModel> grupos) {
		this.grupos = grupos;
	}
	
}
