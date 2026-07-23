package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;

import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "grupo")
public class GrupoModel extends EntidadeModel implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@ManyToMany(mappedBy = "grupos", fetch = FetchType.LAZY)
	private Set<PersonagemModel> membros = new HashSet<>();

	public Set<PersonagemModel> getMembros() {
		return membros;
	}

	public void setMembros(Set<PersonagemModel> membros) {
		this.membros = membros;
	}

}
