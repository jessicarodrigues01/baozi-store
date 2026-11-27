package com.baozistore.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "produtos")

public class Produto {
	
	// Identificador único do produto
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	// Nome do produto
	@Column(nullable = false)
	private String nome;
	
	// Preço do produto
	@Column(nullable = false)
	private BigDecimal preco;
	
	// Disponibilidade do produto em estoque
	@Column(nullable = false)
	private Boolean estoque;
	

	public Produto() {
		
	}
	
	// Getters e setters

	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public BigDecimal getPreco() {
		return preco;
	}
	
	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}
	
	public Boolean getEstoque() {
		return estoque;
	}
	
	public void setEstoque(Boolean estoque) {
		this.estoque = estoque;
	}

}



