package bd.edu.seu.fmp.service;

import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.repository.TransectionRepository;
import jakarta.persistence.metamodel.ListAttribute;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransectionService {
    private  final TransectionRepository transectionRepository;

    public TransectionService(TransectionRepository transectionRepository) {
        this.transectionRepository = transectionRepository;
    }


    public Transection save(Transection transection){
        return transectionRepository.save(transection);
    }

    public List<Transection> getAll(){
        return transectionRepository.findAll();
    }
     //dashnoard
    public List<Transection> getCashout(TransectionType transectionType){
        List<Transection> list=transectionRepository.findByTType(transectionType);
        return list;
    }
    public List<Transection> get(String number) {
        List<Transection> list= transectionRepository.findByNumber(number);
       return list;
    }


  //cashIn amount
    public List<Transection> cashInAmount(String number, TransectionType type) {
        List<Transection> list= transectionRepository.findByNumberAndTType(number,type);
        return list;
    }

    //cost history
    public List<Transection> userHistoryOrCost(String number){
        List<Transection> list= transectionRepository.findByUserNumberTransection(number);
        return list;
    }
    //allHistory
    public List<Transection> userHistory(String number,TransectionType type,String userNumber){
        List<Transection> list=transectionRepository.findByNumberAndTTypeOrUserNumberTransection(number,type,userNumber);
        return list;
    }
    //for paybill
    public List<Transection> paybill(String number, TransectionType type) {
        List<Transection> list= transectionRepository.findByNumberAndTType(number,type);
        return list;
    }
    //for payment
    public List<Transection> payment(String number, TransectionType type) {
       List<Transection> list= transectionRepository.findByNumberAndTType(number,type);
       return list;
    }

    //For agent transection
    public List<Transection> agentHistory(String number,TransectionType type,String aNumber) {
        List<Transection> list=transectionRepository.findByNumberAndTTypeOrAgentNumberTransection(number,type,aNumber);
        return list;
    }
    //for transfer
    public List<Transection> transfer(String number, TransectionType type) {
        List<Transection> list=transectionRepository.findByNumberAndTType(number,type);
        return list;
    }
    //for cost
    public List<Transection> cost(String number){
        List<Transection> list=transectionRepository.findByAgentNumberTransection(number);
        return list;
    }

}
