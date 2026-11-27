package com.baozistore.controller;

import com.baozistore.model.Cliente;
import com.baozistore.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
	private final ClienteRepository clienteRepository;
	
	public ClienteController(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	// Cadastra um novo cliente
	@PostMapping
	public ResponseEntity<Cliente> criar(@RequestBody Cliente cliente) {
		cliente.setId(null);
		Cliente clienteSalvo = clienteRepository.save(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(clienteSalvo);
	}
	
	// Lista todos os clientes cadastrados
	@GetMapping
	public ResponseEntity<List<Cliente>> listarTodos() {
		List<Cliente> clientes = clienteRepository.findAll();
		return ResponseEntity.ok(clientes);
	}
	
	// Busca um cliente pelo seu ID
	@GetMapping("/{id}")
	public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
		return clienteRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	// Atualiza os dados de um cliente já cadastrado
	@PutMapping("/{id}")
	public ResponseEntity<Cliente> atualizar(@PathVariable Long id, @RequestBody Cliente clienteAtualizado) {
		return clienteRepository.findById(id)
				.map(cliente -> {
					cliente.setNome(clienteAtualizado.getNome());
					cliente.setClienteDesde(clienteAtualizado.getClienteDesde());
					
					return ResponseEntity.ok(clienteRepository.save(cliente));
				})
				.orElse(ResponseEntity.notFound().build());
	}
	
	// Exclui um cliente pelo seu ID
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir (@PathVariable Long id) {
		if (!clienteRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		
		clienteRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

}
