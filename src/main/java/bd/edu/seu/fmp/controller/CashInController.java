package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import bd.edu.seu.fmp.totalBalanceTransfer.TotalBalance;
import org.springframework.security.access.prepost.PreAuthorize;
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
public class CashInController {
    private final PasswordEncoder passwordEncoder;
  private final TransectionService transectionService;
  private  final TotalBalance totalBalance;
  private final RegistrationService registrationService;

    public CashInController(PasswordEncoder passwordEncoder, TransectionService transectionService, TotalBalance totalBalance, RegistrationService registrationService) {
        this.passwordEncoder = passwordEncoder;
        this.transectionService = transectionService;
        this.totalBalance = totalBalance;
        this.registrationService = registrationService;
    }




    @GetMapping("agent-cash-in")
    public String agent(){
        return "cashin";
    }


    @PostMapping("/agent/enterCashIn")
    public String ecasIn(@RequestParam String number,
                        @RequestParam double amount,@RequestParam String password, Model model) {
 Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
   String username = authentication.getName();

        Registration registration=registrationService.get(username);

        if(registration==null || !passwordEncoder.matches(password,registration.getPassword())){
            boolean cashInA=true;
            model.addAttribute("cashInA",cashInA);
            return "cashin";
        }

        double tBalance=totalBalance.getAccountBalance();
        if(tBalance<amount || amount<=0){
            boolean cashInB=true;
            model.addAttribute("cashInB",cashInB);
            return "cashin";
        }



        Transection tran = new Transection();
        tran.setNumber(number);
        tran.setAmount(amount);
        tran.setDate(Date.from(Instant.now()));
        tran.settType(TransectionType.CASHIN);
        tran.setAgentNumberTransection(username);


          transectionService.save(tran);

        System.out.println("from number ="+username);
        System.out.println("save cashin end done");
        return "redirect:/agent-home";
    }
}
