package org.pi.projetointegradorfinal.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/view")
public class LoginController {

    private final Logger logger = LoggerFactory.getLogger(LoginController.class);

    @GetMapping("/login")
    public String loginPage(Model model, String error, String logout) {
        if (error != null) {
            model.addAttribute("mensagemErro", "Usuário ou senha inválidos!");
        }
        if (logout != null) {
            model.addAttribute("mensagemLogout", "Logout realizado com sucesso!");
        }

        logger.debug("Renderizando página de login");
        return "login";
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        logger.debug("Renderizando página inicial");
        model.addAttribute("mensagem", "Bem-vindo ao painel!");
        return "home";
    }

    @GetMapping({"/", "/index"})
    public String indexPage() {
        return "index";
    }
}
