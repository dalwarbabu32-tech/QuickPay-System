package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.AccountType;
import bd.edu.seu.fmp.dto.LoginDto;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class LoginController {
private final NumberSrvice numberSrvice;
 private final RegistrationService registrationService;
 private final TransectionService transectionService;

    public LoginController(NumberSrvice numberSrvice, RegistrationService registrationService, TransectionService transectionService) {
        this.numberSrvice = numberSrvice;
        this.registrationService = registrationService;
        this.transectionService = transectionService;
    }


    @GetMapping("/login")
    public String login(Model model) {

        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        if(authentication != null && authentication.isAuthenticated()
        && !(authentication instanceof AnonymousAuthenticationToken)) {

            return "redirect:/dashboard";

        }else {
            model.addAttribute("dto", new LoginDto());
            return "login";
        }

    }


    @PostMapping("/login")
    public String loginPost(@ModelAttribute LoginDto dto ,Model model) {

        model.addAttribute("dto", new LoginDto());

        System.out.println("dto number "+dto.getNumber());
        System.out.println("shohag you will !");

        return "redirect:/dashboard";
    }



}