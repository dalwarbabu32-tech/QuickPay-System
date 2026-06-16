package bd.edu.seu.fmp.repository;

import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransectionRepository extends JpaRepository<Transection, Integer> {
   List<Transection> findByNumberOrUserNumberTransection(String number, String userNumber);
   //dashboard
    List<Transection> findByTType(TransectionType transectionType);
    List<Transection> findByNumber(String number);

    List<Transection> findByNumberAndTType(String number, TransectionType type);//cashin/transefr/addmoney/paybill using number and type

    List<Transection> findByUserNumberTransection(String number);//cost find

    List<Transection> findByNumberAndTTypeOrUserNumberTransection(String number,TransectionType type,String userNumber);


    //agent history
    List<Transection> findByNumberAndTTypeOrAgentNumberTransection(String number,TransectionType type,String aNumber);
    //cost
    List<Transection> findByAgentNumberTransection(String number);






}
