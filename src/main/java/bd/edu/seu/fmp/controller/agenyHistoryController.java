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
public class agenyHistoryController {
    private final PasswordEncoder passwordEncoder;
    private final TransectionService transectionService;
    private final RegistrationService registrationService;

    public agenyHistoryController(PasswordEncoder passwordEncoder, TransectionService transectionService, RegistrationService registrationService) {
        this.passwordEncoder = passwordEncoder;
        this.transectionService = transectionService;
        this.registrationService = registrationService;
    }


    @GetMapping("/agentHistory")
    public String history(Model model) {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String userNumber=authentication.getName();
        List<Transection> agentHisotory=transectionService.agentHistory(userNumber, TransectionType.TRANSFER,userNumber);
        model.addAttribute("history", agentHisotory);


        return "agentHistory";
    }
}
