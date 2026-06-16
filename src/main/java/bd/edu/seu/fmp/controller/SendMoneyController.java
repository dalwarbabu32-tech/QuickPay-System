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
public class SendMoneyController {
    private final PasswordEncoder passwordEncoder;
    private  final RegistrationService registrationService;
    private final TransectionService transectionService;
    private final TotalBalance totalBalance;
    public SendMoneyController(PasswordEncoder passwordEncoder, RegistrationService registrationService, TransectionService transectionService, TotalBalance totalBalance) {
        this.passwordEncoder = passwordEncoder;
        this.registrationService = registrationService;
        this.transectionService = transectionService;

        this.totalBalance = totalBalance;
    }


    @GetMapping("/user-sendMoney")
        public String sendMoney() {

        return "sendMoney";
        }

        @PostMapping("user/sendMoney")
    public String sendMoney(@RequestParam String number,
                            @RequestParam double amount,
                            @RequestParam String password,
                            Model model){

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userNumber=authentication.getName();

            Registration registration=registrationService.get(userNumber);

         if(registration==null || !passwordEncoder.matches(password,registration.getPassword())){
             boolean sendA=true;
             model.addAttribute("sendA",sendA);
             return "sendMoney";
         }

         double tBalance=totalBalance.getAccountBalance();
         if(tBalance<amount || amount<=0){
             boolean sendB=true;
             model.addAttribute("sendB",sendB);
         }

            Transection transection=new Transection();
            transection.setNumber(number);
            transection.setAmount(amount);
            transection.setDate(Date.from(Instant.now()));
            transection.settType(TransectionType.SENDMINEY);
            transection.setUserNumberTransection(userNumber);

            transectionService.save(transection);


            return "redirect:/user-home";

    }


}
