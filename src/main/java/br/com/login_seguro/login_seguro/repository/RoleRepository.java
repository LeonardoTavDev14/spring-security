package br.com.login_seguro.login_seguro.repository;

import br.com.login_seguro.login_seguro.model.Role;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoleRepository extends MongoRepository<Role, String> {
    // metodo para a utilização do banco de dados - para pesquisar se a role já existe pelo nome
    Role findByName(String name);
}
