package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Registration;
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

import java.time.Instant;
import java.util.Date;

@Controller
public class TransferController {
    private  final PasswordEncoder passwordEncoder;
    private final RegistrationService registrationService;
    private  final TotalBalance totalBalance;
    private final TransectionService transectionService;

    public TransferController(PasswordEncoder passwordEncoder, RegistrationService registrationService, TotalBalance totalBalance, TransectionService transectionService) {
        this.passwordEncoder = passwordEncoder;
        this.registrationService = registrationService;
        this.totalBalance = totalBalance;
        this.transectionService = transectionService;
    }


    @GetMapping("agent-transfer")
    public String transfer(Model model) {

        return "transfer";
    }

    @PostMapping("/agent/enterTransfer")
    public String enterTransfer(@RequestParam String number,
                                @RequestParam double amount,
                                @RequestParam String password,
                                Model model) {

        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String userNumber=authentication.getName();

        Registration registration=registrationService.get(userNumber);

        if(registration==null) {
            boolean transferA=true;
            model.addAttribute("transferA",transferA);
            return "transfer";
        }

        double tBalance=totalBalance.getAccountBalance();
        if(tBalance<amount || amount<=0) {
            boolean transferB=true;
            model.addAttribute("transferB",transferB);
            return "transfer";
        }

        Transection trans = new Transection();

        trans.setNumber(number);
        trans.setAmount(amount);
        trans.setDate(Date.from(Instant.now()));
        trans.settType(TransectionType.TRANSFER);
        trans.setAgentNumberTransection(userNumber);


        transectionService.save(trans);


        return "redirect:/agent-home";

    }
}
