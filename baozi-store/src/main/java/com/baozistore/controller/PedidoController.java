package com.baozistore.controller;

import com.baozistore.dto.PedidoRequest;
import com.baozistore.model.Cliente;
import com.baozistore.model.Pedido;
import com.baozistore.model.Produto;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ProdutoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
	private final PedidoRepository pedidoRepository;
	private final ClienteRepository clienteRepository;
	private final ProdutoRepository produtoRepository;
	
	public PedidoController(
			PedidoRepository pedidoRepository,
			ClienteRepository clienteRepository,
			ProdutoRepository produtoRepository) {
		
		this.pedidoRepository = pedidoRepository;
		this.clienteRepository = clienteRepository;
		this.produtoRepository = produtoRepository;
	}
	
	// Cria um novo pedido, verificando os dados e se cliente e produto existem
	@PostMapping
	public ResponseEntity<?> criar(@RequestBody PedidoRequest dados) {
		if (dados.getClienteId() == null
				||dados.getProdutoId() == null
				||dados.getQuantidade() == null
				||dados.getQuantidade() <=0) {
			
			return ResponseEntity.badRequest()
					.body("Por favor, informe cliente, produto e quantidade válida.");
		}
		 // Busca cliente pelo ID informado
		Cliente cliente = clienteRepository
				.findById(dados.getClienteId())
				.orElse(null);
		
		if (cliente == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("Cliente não encontrado.");
		}
		
		// Busca produto pelo ID informado
		Produto produto = produtoRepository
				.findById(dados.getProdutoId())
				.orElse(null);
		
		if (produto == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("Produto não encontrado.");
		}
		
		// Cria o pedido associando cliente, produto e qtd informados
		Pedido pedido = new Pedido();
		pedido.setCliente(cliente);
		pedido.setProduto(produto);
		pedido.setQuantidade(dados.getQuantidade());
		
		Pedido salvo = pedidoRepository.save(pedido);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
	}
	
	// Lista todos os pedidos cadastrados
	@GetMapping
	public ResponseEntity<List<Pedido>> listarTodos() {
		List<Pedido> pedidos = pedidoRepository.findAll();
		return ResponseEntity.ok(pedidos);
	}
	
	// Busca um pedido pelo seu ID
	@GetMapping("/{id}")
	public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
		return pedidoRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	// Atualiza os dados de um pedido cadastrado
	@PutMapping("/{id}")
	public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody PedidoRequest dados) {
		if (dados.getClienteId() == null
				||dados.getProdutoId() == null
				||dados.getQuantidade() == null
				||dados.getQuantidade() <=0) {
			
			return ResponseEntity.badRequest()
					.body("Por favor, informe cliente, produto e quantidade válida.");
		}
		
		Pedido pedido = pedidoRepository.findById(id).orElse(null);
		
		if(pedido == null) {
			return ResponseEntity.notFound().build();
		}
		
		// Busca cliente pelo ID informado
		Cliente cliente = clienteRepository
				.findById(dados.getClienteId())
				.orElse(null);
		
		if(cliente == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("Cliente não encontrado.");
		}
		
		// Busca produto pelo ID informado
		Produto produto = produtoRepository
				.findById(dados.getProdutoId())
				.orElse(null);
		
		if(produto == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body("Produto não encontrado.");
		}
		
		// Atualiza o cliente, o produto e a qtd do pedido
		pedido.setCliente(cliente);
		pedido.setProduto(produto);
		pedido.setQuantidade(dados.getQuantidade());
		
		Pedido atualizado = pedidoRepository.save(pedido);
		
		return ResponseEntity.ok(atualizado);
	}
	
	// Exclui um pedido pelo seu ID
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		
		if(!pedidoRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		
		pedidoRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

}
