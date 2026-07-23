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
@Table(name = "encardenacao")
public class EncardenacaoModel extends EdicaoModel implements Serializable {

	private static final long serialVersionUID = 1L;

	@ManyToMany
	@JoinTable(
            name = "encardenacao_issues",
            joinColumns = @JoinColumn(name = "id_encardenacao"),
            inverseJoinColumns = @JoinColumn(name = "id_issue"))
	private Set<IssueModel> issues = new HashSet<>();
	
	@Column(name = "preco_capa_encardenacao")
	private double precoCapa;

	public Set<IssueModel> getIssues() {
		return issues;
	}

	public void setIssues(Set<IssueModel> issues) {
		this.issues = issues;
	}

	public double getPrecoCapa() {
		return precoCapa;
	}

	public void setPrecoCapa(double precoCapa) {
		this.precoCapa = precoCapa;
	}
	
}
