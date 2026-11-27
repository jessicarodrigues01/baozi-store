package com.baozistore.dto;

public class PedidoRequest {
	
	private Long clienteId; // ID do cliente associado ao pedido
	private Long produtoId; // ID do produto associado ao pedido
	private Integer quantidade; // Qtd do produto solicitada
	
	public PedidoRequest() {	
	}
	
	// Getters e setters
	public Long getClienteId() {
		return clienteId;
	}
	
	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
	
	public Long getProdutoId() {
		return produtoId;
	}
	
	public void setProdutoId(Long produtoId) {
		this.produtoId = produtoId;
	}
	
	public Integer getQuantidade() {
		return quantidade;
	}
	
	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

}
