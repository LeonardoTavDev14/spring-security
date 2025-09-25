package br.com.login_seguro.login_seguro.controller;

import br.com.login_seguro.login_seguro.model.User;
import br.com.login_seguro.login_seguro.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import br.com.login_seguro.login_seguro.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    // instância da userService
    private UserService userService;

    @Autowired
    // instância da userRepository
    private UserRepository userRepository;

    // rota para a página inicial, carregando o nome do usuário logado
    @GetMapping("/")
    public String home(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByEmail(userDetails.getUsername());

        model.addAttribute("userName", user.getName());
        return "index";
    }

    // rota para o login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // rota para o mostrar o formulário de cadastro para o usuário
    @GetMapping("/cadastro")
    public String showUser(Model model) {
        model.addAttribute("user", new User());
        return "cadastro";
    }

    // rota para cadastrar usuário no banco de dados
    @PostMapping("/cadastro")
    public String createUser(@ModelAttribute("user") User user) {
        userService.saveUser(user);
        return "redirect:/login?success";
    }
}
