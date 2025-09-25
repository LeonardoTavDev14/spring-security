package br.com.login_seguro.login_seguro.service;

import br.com.login_seguro.login_seguro.model.Role;
import br.com.login_seguro.login_seguro.model.User;
import br.com.login_seguro.login_seguro.repository.RoleRepository;
import br.com.login_seguro.login_seguro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashSet;
import java.util.stream.Collectors;

@Service
public class UserService implements UserDetailsService {

    // instância da userRepository
    @Autowired
    private UserRepository userRepository;

    // instância da roleRepository
    @Autowired
    private RoleRepository roleRepository;

    // instância do passwordEncoder (bcrypt)
    @Autowired
    private PasswordEncoder passwordEncoder;

    // validando informações do usuário
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username);

        if (user == null) {
            throw new UsernameNotFoundException("E-mail ou senha incorretos!");
        }

        return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), user.getRoles().stream().map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toSet()));
    }

    // salvando informações do usuário no banco de dados e cadastrando role caso não tenha
    public void saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Role userRole = roleRepository.findByName("USER");

        if (userRole == null) {
            userRole = new Role("USER");
            roleRepository.save(userRole);
        }
        user.setRoles(new HashSet<>(Collections.singletonList(userRole)));

        userRepository.save(user);
    }
}
