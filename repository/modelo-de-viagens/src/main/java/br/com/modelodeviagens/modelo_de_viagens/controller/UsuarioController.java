package br.com.modelodeviagens.modelo_de_viagens.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import br.com.modelodeviagens.modelo_de_viagens.DAO.IUsuario;
import br.com.modelodeviagens.modelo_de_viagens.model.Usuario;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})@RequestMapping("/usuarios")
public class UsuarioController {
	
	@Autowired
	private IUsuario dao;
	
	@GetMapping // Vai responder em GET http://localhost:8080/usuarios
	public List<Usuario> listaUsuarios() {
		return (List<Usuario>) dao.findAll();
	}
	
	@PostMapping // Vai responder em POST http://localhost:8080/usuarios
	public Usuario criarUsuario(@RequestBody Usuario usuario) {
		Usuario usuarioNovo = dao.save(usuario);
		return usuarioNovo;
	}
	
	@DeleteMapping("/{id}")
	public void deletarUsuario(@PathVariable Integer id) {
		dao.deleteById(id);
	}
	
	@PutMapping
	public Usuario editarUsuario(@RequestBody Usuario usuario) {
		Usuario usuarioNovo = dao.save(usuario);
		return usuarioNovo;
	}
	@PostMapping("/login")
	public ResponseEntity<Usuario> validarLogin(@RequestBody Usuario usuario) {
	    System.out.println("NOME DIGITADO: [" + usuario.getNome() + "]");
	    System.out.println("SENHA DIGITADA: [" + usuario.getSenha() + "]");
	    
	    Usuario usuarioEncontrado = dao.findByNomeAndSenha(usuario.getNome(), usuario.getSenha());
	    
	    if (usuarioEncontrado != null) {
	        return ResponseEntity.ok(usuarioEncontrado);
	    } else {
	        System.out.println(">>> Usuário não encontrado no banco de dados!");
	        return ResponseEntity.status(401).build();
	    }
	}
}