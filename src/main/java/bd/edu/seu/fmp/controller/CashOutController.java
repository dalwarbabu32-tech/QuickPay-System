package bd.edu.seu.fmp.controller;


import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.dto.LoginDto;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import bd.edu.seu.fmp.totalBalanceTransfer.TotalBalance;
import jakarta.transaction.Transaction;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Controller
public class CashOutController {
  private final TotalBalance totalBalance;
    private final PasswordEncoder passwordEncoder;
    private final TransectionService transectionService;
    private final RegistrationService registrationService;

    public CashOutController(TotalBalance totalBalance, PasswordEncoder passwordEncoder, TransectionService transectionService, RegistrationService registrationService) {
        this.totalBalance = totalBalance;
        this.passwordEncoder = passwordEncoder;
        this.transectionService = transectionService;
        this.registrationService = registrationService;
    }


    @GetMapping("/user-cashout")
    public String cashout() {


        return "cashout";
    }



    @PostMapping("/user/cashout")
    public String cashout(@RequestParam String number,
                        @RequestParam double amount,
                        @RequestParam String password,Model model) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        Registration registration = registrationService.get(userName);

        double tBalance=totalBalance.getAccountBalance();

        if (registration == null || !passwordEncoder.matches(password, registration.getPassword())) {
          boolean a=true;
          model.addAttribute("a",a);

            return "cashout";

        }

        if (tBalance< amount || amount<=0) {
            boolean b=true;
            model.addAttribute("b",b);
            System.out.println("total balance: "+totalBalance);
            return "cashout";

        }
//        if(amount<100){
//            boolean c=true;
//            model.addAttribute("c",c);
//            return "cashout";
//        }
           double orginalamount=amount-(amount*0.014);
            Transection transection = new Transection();
            transection.setNumber(number);
            transection.setAmount(orginalamount);
            transection.setDate(Date.from(Instant.now()));
            transection.settType(TransectionType.CASHOUT);
            transection.setUserNumberTransection(userName);

            transectionService.save(transection);

            return "redirect:/user-home";

        }




  }


