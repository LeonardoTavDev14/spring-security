package br.com.login_seguro.login_seguro.repository;

import br.com.login_seguro.login_seguro.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String>{
    // metodo para a utilização do banco de dados - para pesquisar se usuário existe por meio do e-mail
    User findByEmail(String email);
}
