package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class AdminController {

  private final  TransectionService transectionService;


    public AdminController(TransectionService transectionService) {
        this.transectionService = transectionService;
    }

    public List<Transection> allTransections(){
        return transectionService.getAll();
    }
}
