package br.com.login_seguro.login_seguro.repository;

import br.com.login_seguro.login_seguro.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, String>{
    User findByEmail(String email);
}
