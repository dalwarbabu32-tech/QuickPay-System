package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class dashboardController {
    private final TransectionService transectionService;
    private  final RegistrationService registrationService;
    public dashboardController(TransectionService transectionService, RegistrationService registrationService) {
        this.transectionService = transectionService;
        this.registrationService = registrationService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<Transection> list=transectionService.getAll();
        List<Transection> cashoutTransection=transectionService.getCashout(TransectionType.CASHOUT);
        List<Transection> cashIn=transectionService.getCashout(TransectionType.CASHIN);

        //account number
        List<Registration> listAccount=registrationService.getAll();

         int transection=0;
        double amount=0;
        for(Transection t:list){
            amount+=t.getAmount();
            transection++;
        }
        double cashoutAmount=0;
        for(Transection t:cashoutTransection){
            cashoutAmount+=t.getAmount();
        }

        int numberOfAccount=0;
        for (Registration r : listAccount) {
            numberOfAccount++;
        }
        double cashInAmount=0;
        for (Transection r : cashIn) {
            cashInAmount+=r.getAmount();
        }
        double cashoutTotal=cashoutAmount+cashoutAmount*0.014;
        double profit=cashoutTotal*0.014;
        model.addAttribute("adminAmount",amount);
        model.addAttribute("transectionDone",transection);
        model.addAttribute("cashoutTotal",cashoutTotal);
        model.addAttribute("profitAmount",profit);
        model.addAttribute("transections",list);
       model.addAttribute("numberOfAccount",numberOfAccount);
       model.addAttribute("cashInAmount",cashInAmount);

        return "dashboard";
    }
}
