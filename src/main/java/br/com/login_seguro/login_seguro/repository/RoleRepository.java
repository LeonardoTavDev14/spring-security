package br.com.login_seguro.login_seguro.repository;

import br.com.login_seguro.login_seguro.model.Role;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RoleRepository extends MongoRepository<Role, String> {
    Role findByName(String name);
}
