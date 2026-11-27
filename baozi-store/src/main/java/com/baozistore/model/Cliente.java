package com.baozistore.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name= "clientes")

public class Cliente {
	
	// Identificador único do cliente
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	// Nome do cliente 
	@Column(nullable = false)
	private String nome;
	
	// Data de cadastro do cliente
	@Column(nullable = false)
	private LocalDate clienteDesde;
	
	
	public Cliente() {
		
	}
	
	// getters e setters
	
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
	
	public LocalDate getClienteDesde() {
		return clienteDesde;
	}
	
	public void setClienteDesde(LocalDate clienteDesde) {
		this.clienteDesde = clienteDesde;
	}

}
