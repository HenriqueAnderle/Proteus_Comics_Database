package com.projetos.henrique.proteus.enumerations;

public enum TipoArtistaEnum {

	ROTEIRISTA("Roteirista"),
	ARGUMENTISTA("Argumentista"),
	ARTISTA("Artista"),
	ARTE_FINALISTA("Arte Finalista"),
	COLORISTA("Colorista"),
	LETRISTA("Letrista"),
	EDITOR("Editor"),
	EDITOR_ORGINAL("Editor Original"),
	EDITOR_CHEFE("Editor Chefe"),
	TRADUTOR("Tradutor");

	private String descricao;
	
	TipoArtistaEnum(String descricao) {
	
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return descricao;
	}
	
}
