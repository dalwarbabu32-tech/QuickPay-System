package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.dto.TransectionDto;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import bd.edu.seu.fmp.totalBalanceTransfer.TotalBalance;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import java.util.List;
import java.util.Optional;


@Controller
public class HomePageController {
    private final TotalBalance totalBalance;
   private  final RegistrationService registrationService;
    private  final TransectionService transectionService;
   private final NumberSrvice numberSrvice;
    public HomePageController(TotalBalance totalBalance, RegistrationService registrationService, TransectionService transectionService, NumberSrvice numberSrvice) {
        this.totalBalance = totalBalance;
        this.registrationService = registrationService;
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("user-home")
    public String homepage( Model model){

        return "userHomePage";
    }


  @PostMapping("/user/check")
    public String check(@ModelAttribute TransectionDto dto,
                        Model model){
      Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
      String userNumber = authentication.getName();



      List<Transection> costORHistory=transectionService.userHistoryOrCost(userNumber);
      List<Transection> list=transectionService.cashInAmount(userNumber,TransectionType.CASHIN);
//      List<Transection> paybillList=transectionService.paybill(userNumber,TransectionType.PAYBILL);
       List<Transection> payment=transectionService.payment(userNumber,TransectionType.PAYMENT);
      List<Transection> addMoney=transectionService.payment(userNumber,TransectionType.ADDMONEY);
      List<Transection> paybillMoney=transectionService.payment(userNumber,TransectionType.PAYBILL);
      //List<Transection> cost=transectionService.userHistory(balanceNUmber);

      double amount=0;
      for(Transection t:list){
          amount+=t.getAmount();
      }

      double cost=0;
      for(Transection t:costORHistory){
          cost+=t.getAmount();
      }

      double paymentAmount=0;
      for(Transection t:payment){
          paymentAmount+=t.getAmount();
      }

      double addMoneyAmount=0;
      for(Transection t:addMoney){
          addMoneyAmount+=t.getAmount();
      }

     double paybillMoneyAmount=0;
      for(Transection t:paybillMoney){
          paybillMoneyAmount+=t.getAmount();
      }

      double Balance=((((amount-cost)+paymentAmount)+addMoneyAmount)+paybillMoneyAmount);

     // totalBalance.setAccountBalance(Balance);
      model.addAttribute("amountB",Balance);
     // model.addAttribute("userName",userNumber);



      System.out.println("balance"+Balance);


        return "userHomePage";
  }


}
