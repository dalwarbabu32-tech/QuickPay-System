package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.List;

@Controller
public class UserHistoryController {
    private final PasswordEncoder passwordEncoder;
  private final TransectionService transectionService;
    private final RegistrationService registrationService;

    public UserHistoryController(PasswordEncoder passwordEncoder, TransectionService transectionService, RegistrationService registrationService) {
        this.passwordEncoder = passwordEncoder;
        this.transectionService = transectionService;
        this.registrationService = registrationService;
    }


    @GetMapping("/user-history")
    public String UserHistoryController( Model model) {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String userNumber= authentication.getName();
        List<Transection> hist=transectionService.userHistory(userNumber, TransectionType.CASHIN,userNumber);

        model.addAttribute("history", hist);

        return "history";
    }
}
