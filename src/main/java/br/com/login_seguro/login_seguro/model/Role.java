package br.com.login_seguro.login_seguro.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "roles")
public class Role {
    // atributos da entidade Role (permissões)
    @Id
    private String id;
    private String name;

    // inicializador vazio
    public Role() {};

    // construtores
    public Role(String name) {
        this.name = name;
    }

    // getters e setters dos atributos
    public String getId() { return id;}
    public void setId(String id) { this.id = id;}

    public String getName() {return name;};
    public void setName(String name) { this.name = name;}
}
