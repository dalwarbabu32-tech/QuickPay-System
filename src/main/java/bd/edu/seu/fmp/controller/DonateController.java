package bd.edu.seu.fmp.controller;

import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DonateController {
    @GetMapping("/user-donate")
    public String donate() {
        return "donate";
    }

    @PostMapping("/enter/donate")
    public String enterDonate(@RequestParam String number,
                              @RequestParam double amount,
                              @RequestParam String password, Model model) {


        return "redirect:/user-home";

    }
}
