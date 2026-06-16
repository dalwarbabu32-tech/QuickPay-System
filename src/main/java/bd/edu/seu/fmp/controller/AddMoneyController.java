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
public class AddMoneyController {

    private final PasswordEncoder passwordEncoder;
    private  final TransectionService transectionService;
   private final RegistrationService registrationService;
   private final TotalBalance totalBalance;

    public AddMoneyController(PasswordEncoder passwordEncoder, TransectionService transectionService, RegistrationService registrationService, TotalBalance totalBalance) {
        this.passwordEncoder = passwordEncoder;
        this.transectionService = transectionService;
        this.registrationService = registrationService;
        this.totalBalance = totalBalance;
    }

    @GetMapping("/user-addMoney")
    public String addMoney() {
        return "addMoney";
    }

    @PostMapping("/user/enterAddMoney")
    public String enterAddMoney(@RequestParam String number,
                                @RequestParam double amount,
                                @RequestParam String password,
                                Model model) {

        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String userNumber=authentication.getName();


        Registration registration=registrationService.get(userNumber);

        if(registration==null || !passwordEncoder.matches(password,registration.getPassword())) {
            boolean addMoneyA=true;
            model.addAttribute("addMoneyA",addMoneyA);
            return "addMoney";

        }


        double tBalance=totalBalance.getAccountBalance();

        if (tBalance<amount || amount<=0) {
            boolean addMoneyB=true;
            model.addAttribute("addMoneyB",addMoneyB);
            return "addMoney";
        }

        Transection transection=new Transection();
        transection.setNumber(number);
        transection.setAmount(amount);
        transection.setDate(Date.from(Instant.now()));
        transection.settType(TransectionType.ADDMONEY);
        transection.setUserNumberTransection(userNumber);

        transectionService.save(transection);



        return "redirect:/user-home";
    }
}
