package com.baozistore.controller;

import com.baozistore.model.Produto;
import com.baozistore.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
	private final ProdutoRepository produtoRepository;
	
	public ProdutoController(ProdutoRepository produtoRepository) {
		this.produtoRepository = produtoRepository;
	}
	
	// Cadastra um novo produto
	@PostMapping
	public ResponseEntity<Produto> criar(@RequestBody Produto produto) {
		produto.setId(null);
		Produto produtoSalvo = produtoRepository.save(produto);
		return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);		
	}
	
	// Lista todos os produtos cadastrados
	@GetMapping
	public ResponseEntity<List<Produto>> listarTodos() {
		List<Produto> produtos = produtoRepository.findAll();
		return ResponseEntity.ok(produtos);
	}
	
	// Busca um produto cadastrado pelo seu ID
	@GetMapping("/{id}")
	public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
		return produtoRepository.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}
	
	// Atualiza os dados de um produto já cadastrado
	@PutMapping("/{id}")
	public ResponseEntity<Produto> atualizar(@PathVariable Long id, @RequestBody Produto produtoAtualizado) {
		return produtoRepository.findById(id)
				.map(produto -> {
					produto.setNome(produtoAtualizado.getNome());
					produto.setPreco(produtoAtualizado.getPreco());
					produto.setEstoque(produtoAtualizado.getEstoque());
					return ResponseEntity.ok(produtoRepository.save(produto));
				})
				.orElse(ResponseEntity.notFound().build());
	}
	
	// Exclui um produto cadastrado pelo seu ID
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		if(!produtoRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}
		produtoRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
			

}
