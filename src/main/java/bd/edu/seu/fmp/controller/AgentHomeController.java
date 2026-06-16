package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import bd.edu.seu.fmp.totalBalanceTransfer.TotalBalance;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AgentHomeController {
    private  final PasswordEncoder passwordEncoder;
    private  final TransectionService transectionService;
    private final TotalBalance totalBalance;
    private  final RegistrationService registrationService;

    public AgentHomeController(PasswordEncoder passwordEncoder, TransectionService transectionService, TotalBalance totalBalance, RegistrationService registrationService) {
        this.passwordEncoder = passwordEncoder;
        this.transectionService = transectionService;
        this.totalBalance = totalBalance;
        this.registrationService = registrationService;
    }


    @GetMapping("/agent-home")
    public String agentHomePage() {

        return "agentHomePage";
    }


    @PostMapping("/agent/checkA")
    public String checkA( Model model) {
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String userNUmber=authentication.getName();

        double Balance=100000;
        List<Transection> transferList=transectionService.transfer(userNUmber, TransectionType.TRANSFER);
       List<Transection> costList=transectionService.cost(userNUmber);


        double amountT=0;
        for(Transection trans:transferList){
            amountT+=trans.getAmount();
        }

        double costAmount=0;
       for(Transection trans:costList){
         costAmount+=trans.getAmount();
        }


        Balance=((Balance+amountT)-costAmount);

       totalBalance.setAccountBalance(Balance);

        System.out.println("cost"+costAmount);
        System.out.println("amountA"+amountT);
        model.addAttribute("agentBalance",Balance);
        return "agentHomePage";
    }
}
