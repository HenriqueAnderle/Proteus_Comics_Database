package com.projetos.henrique.proteus.models;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "issue")
public class IssueModel extends EdicaoModel implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@ManyToMany
	@JoinTable(
            name = "issue_personagem",
            joinColumns = @JoinColumn(name = "id_issue"),
            inverseJoinColumns = @JoinColumn(name = "id_personagem"))
	private Set<PersonagemModel> personagens = new HashSet<>();

	public Set<PersonagemModel> getPersonagens() {
		return personagens;
	}

	public void setPersonagens(Set<PersonagemModel> personagens) {
		this.personagens = personagens;
	}
	
}
