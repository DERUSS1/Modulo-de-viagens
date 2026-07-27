package br.com.modelodeviagens.modelo_de_viagens.DAO;

import org.springframework.data.repository.CrudRepository;

import br.com.modelodeviagens.modelo_de_viagens.model.Usuario;

public interface IUsuario extends CrudRepository<Usuario, Integer> {

	Usuario findByNomeAndSenha(String nome, String senha);

}
